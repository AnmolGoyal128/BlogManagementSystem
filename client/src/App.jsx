import { useCallback, useEffect, useMemo, useState } from 'react'
import { Activity, ArrowDownRight, ArrowUpRight, BookOpen, ChevronDown, CircleHelp, Command, FileText, Folder, Hash, LayoutDashboard, Menu, MoreHorizontal, Plus, Search, Settings2, Sparkles, Tag, X, RefreshCw, Trash2, Check, AlertCircle, PenLine } from 'lucide-react'

const API = { posts: '/api/v1/posts', categories: '/api/v1/categories', tags: '/api/v1/tags' }

async function request(path, options = {}) {
  const response = await fetch(path, { headers: { 'Content-Type': 'application/json', ...options.headers }, ...options })
  if (!response.ok) {
    let message = `Request failed (${response.status})`
    try { const body = await response.json(); message = body.message || body.detail || body.error || message } catch { /* use status text */ }
    throw new Error(message)
  }
  if (response.status === 204) return null
  return response.json()
}

function App() {
  const [page, setPage] = useState('Overview')
  const [categories, setCategories] = useState([])
  const [tags, setTags] = useState([])
  const [posts, setPosts] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [query, setQuery] = useState('')
  const [modal, setModal] = useState('')
  const [draft, setDraft] = useState('')
  const [busy, setBusy] = useState(false)
  const [toast, setToast] = useState('')
  const [mobileNav, setMobileNav] = useState(false)
  const [editingPost, setEditingPost] = useState(null)
  const [postDraft, setPostDraft] = useState(null)

  const load = useCallback(async () => {
    setLoading(true); setError('')
    try {
      const [categoryData, tagData, postData] = await Promise.all([request(API.categories), request(API.tags), request(API.posts)])
      setCategories(Array.isArray(categoryData) ? categoryData : [])
      setTags(Array.isArray(tagData) ? tagData : [])
      setPosts(Array.isArray(postData) ? postData : [])
    } catch (e) { setError(`${e.message}. Check that the Spring Boot API is running on port 8080.`) }
    finally { setLoading(false) }
  }, [])

  useEffect(() => { load() }, [load])
  useEffect(() => { if (!toast) return; const timer = setTimeout(() => setToast(''), 3200); return () => clearTimeout(timer) }, [toast])

  const filteredCategories = useMemo(() => categories.filter(x => x.name?.toLowerCase().includes(query.toLowerCase())), [categories, query])
  const filteredTags = useMemo(() => tags.filter(x => x.name?.toLowerCase().includes(query.toLowerCase())), [tags, query])

  async function createItem() {
    const value = draft.trim()
    if (!value) return
    setBusy(true)
    try {
      if (modal === 'category') {
        await request(API.categories, { method: 'POST', body: JSON.stringify({ name: value }) })
        setToast('Category created')
      } else {
        const result = await request(API.tags, { method: 'POST', body: JSON.stringify({ name: [value] }) })
        if (!result?.length) throw new Error('The API did not return a created tag')
        setToast('Tag created')
      }
      setDraft(''); setModal(''); await load()
    } catch (e) { setToast(e.message) }
    finally { setBusy(false) }
  }

  async function removeItem(type, item) {
    if (!window.confirm(`Delete “${item.name}”?`)) return
    try {
      await request(`${API[type]}/${item.id}`, { method: 'DELETE' })
      setToast(`${type === 'categories' ? 'Category' : 'Tag'} deleted`); await load()
    } catch (e) { setToast(e.message) }
  }

  function editPost(post) {
    setEditingPost(post)
    setPostDraft({
      title: post.title || '',
      content: post.content || '',
      status: post.postStatus || post.status || 'Draft',
      categoryId: post.category?.id || '',
      tagIds: (post.tags || []).map(tag => tag.id),
      userId: '',
    })
  }

  function startNewPost() {
    setEditingPost(null)
    setPostDraft({
      title: '',
      content: '',
      status: 'Draft',
      categoryId: '',
      tagIds: [],
      userId: posts.find(post => post.author?.id)?.author.id || '',
    })
  }

  async function savePost() {
    if (!postDraft) return
    setBusy(true)
    try {
      const { userId, ...postData } = postDraft
      const post = editingPost
        ? await request(`${API.posts}/${editingPost.id}`, {
          method: 'PUT',
          body: JSON.stringify({ postId: editingPost.id, ...postData }),
        })
        : await request(`${API.posts}?userId=${encodeURIComponent(userId)}`, {
          method: 'POST',
          body: JSON.stringify(postData),
        })
      if (editingPost) setPosts(current => current.map(item => item.id === post.id ? post : item))
      else setPosts(current => [post, ...current])
      setToast(editingPost ? 'Post updated' : 'Post created')
      setEditingPost(null)
      setPostDraft(null)
      await load()
    } catch (e) { setToast(e.message) }
    finally { setBusy(false) }
  }

  const navItems = [
    { name: 'Overview', icon: LayoutDashboard },
    { name: 'Posts', icon: FileText },
    { name: 'Categories', icon: Folder },
    { name: 'Tags', icon: Hash },
  ]
  const isCollection = page === 'Categories' || page === 'Tags'
  const collectionType = page === 'Categories' ? 'categories' : 'tags'
  const collectionItems = page === 'Categories' ? filteredCategories : filteredTags

  return <div className="app-shell">
    <aside className={`sidebar ${mobileNav ? 'sidebar-open' : ''}`}>
      <a className="brand" href="#home" onClick={e => { e.preventDefault(); setPage('Overview') }}><span className="brand-mark"><BookOpen size={18}/></span><span>fieldnotes<span className="brand-dot">.</span></span></a>
      <div className="workspace"><div className="workspace-avatar">F</div><div className="workspace-copy"><strong>My workspace</strong><span>Personal studio</span></div><ChevronDown size={15} className="muted"/></div>
      <div className="nav-caption">WORKSPACE</div>
      <nav>{navItems.map(({ name, icon: Icon, badge }) => <button key={name} className={`nav-item ${page === name ? 'active' : ''}`} onClick={() => { setPage(name); setMobileNav(false) }}><Icon size={17}/><span>{name}</span>{badge && <small>{badge}</small>}</button>)}</nav>
      <div className="side-rule"/><div className="nav-caption">PREFERENCES</div>
      <button className="nav-item" onClick={() => setToast('Settings are coming soon')}><Settings2 size={17}/><span>Settings</span></button>
      <div className="side-bottom"><div className="tip-card"><div className="tip-icon"><Sparkles size={16}/></div><strong>A little writing goes a long way.</strong><p>Your ideas deserve a place to grow.</p></div><div className="profile"><div className="profile-avatar">Y</div><div className="profile-copy"><strong>Your workspace</strong><span>Blog editor</span></div><MoreHorizontal size={18} className="muted"/></div></div>
    </aside>

    <main className="main-area">
      <header className="topbar"><button className="mobile-menu icon-button" onClick={() => setMobileNav(!mobileNav)} aria-label="Toggle menu"><Menu size={19}/></button><div className="breadcrumbs"><span>Workspace</span><span className="crumb-slash">/</span><strong>{page}</strong></div><div className="top-actions"><label className="global-search"><Search size={16}/><input value={query} onChange={e => setQuery(e.target.value)} placeholder="Search anything..."/><kbd><Command size={11}/> K</kbd></label><button className="icon-button help-button" onClick={() => setToast('Use Categories and Tags to manage your blog taxonomy.')} aria-label="Help"><CircleHelp size={18}/></button><div className="top-avatar">Y</div></div></header>

      <div className="page-content">
        {error && <div className="error-banner"><AlertCircle size={17}/><span>{error}</span><button onClick={load}><RefreshCw size={15}/> Retry</button></div>}
        {isCollection ? <>
          <section className="page-heading collection-heading"><div><div className="eyebrow">CONTENT ORGANIZATION</div><h1>{page}</h1><p>Keep your stories organized and easy to discover.</p></div><button className="primary-button" onClick={() => { setModal(page === 'Categories' ? 'category' : 'tag'); setDraft('') }}><Plus size={17}/> New {page === 'Categories' ? 'category' : 'tag'}</button></section>
          <section className="collection-stats"><div className="stat-cell"><span>Total {page.toLowerCase()}</span><strong>{loading ? '—' : collectionType === 'categories' ? categories.length : tags.length}</strong></div><div className="stat-cell"><span>Connected API</span><strong className="online"><i/> Live</strong></div><div className="stat-cell"><span>Filtered results</span><strong>{loading ? '—' : collectionItems.length}</strong></div><div className="stat-decoration"><div className="decor-circle"><Tag size={23}/></div></div></section>
          <section className="panel collection-panel"><div className="panel-heading"><div><h2>All {page.toLowerCase()}</h2><p>Manage the labels used across your content.</p></div><div className="table-tools"><span className="count-pill">{collectionItems.length} items</span><button className="icon-button" onClick={load} aria-label="Refresh"><RefreshCw size={16}/></button></div></div>
            <div className="collection-table"><div className="table-head"><span>NAME</span><span>POSTS</span><span>IDENTIFIER</span><span/></div>
              {loading ? <div className="table-empty">Loading {page.toLowerCase()}…</div> : collectionItems.length ? collectionItems.map(item => <div className="table-row" key={item.id}><div className="item-name"><span className={`item-icon ${collectionType}`}><Tag size={15}/></span><strong>{item.name}</strong></div><span className="post-count">{item.postCount ?? 0} posts</span><code className="item-id">{item.id}</code><button className="row-action" onClick={() => removeItem(collectionType, item)} title="Delete"><Trash2 size={16}/></button></div>) : <div className="table-empty"><div className="empty-icon"><Tag size={20}/></div><strong>{query ? 'No matches found' : `No ${page.toLowerCase()} yet`}</strong><span>{query ? 'Try a different search.' : `Create your first ${page === 'Tags' ? 'tag' : 'category'} to get started.`}</span>{!query && <button className="text-button" onClick={() => { setModal(page === 'Categories' ? 'category' : 'tag'); setDraft('') }}><Plus size={15}/> Add {page === 'Categories' ? 'category' : 'tag'}</button>}</div>}
            </div>
          </section>
          <div className="footnote"><Activity size={14}/> Changes are saved directly to your Spring Boot API.</div>
        </> : page === 'Posts' ? <PostsPage posts={posts} loading={loading} query={query} onRefresh={load} onEdit={editPost} onCreate={startNewPost}/> : <>
          <section className="welcome-row"><div><div className="eyebrow">THURSDAY, DECEMBER 4</div><h1>A good day to <span>write.</span></h1><p>Here’s what’s happening in your corner of the internet.</p></div><button className="primary-button" onClick={() => setPage('Posts')}><PenLine size={16}/> Manage posts</button></section>
          <section className="welcome-banner"><div className="welcome-banner-copy"><div className="banner-kicker"><Sparkles size={14}/> YOUR WRITING SPACE</div><h2>Every great story starts<br/>with a first sentence.</h2><p>Build your ideas into something worth sharing.</p><button className="banner-link" onClick={() => setPage('Categories')}>Organize your topics <ArrowUpRight size={15}/></button></div><div className="banner-art" aria-hidden="true"><div className="art-sun"/><div className="art-page"><div className="art-page-top"><span/><span/><span/></div><div className="art-lines"><i/><i/><i/><i/></div><div className="art-sticker"><PenLine size={19}/></div></div><div className="art-leaf leaf-one"/><div className="art-leaf leaf-two"/><div className="art-dot dot-one"/><div className="art-dot dot-two"/></div></section>
          <section className="stats-grid"><StatCard label="Total posts" value={loading ? '—' : posts.length} sub="Across your workspace" icon={FileText} tone="lavender" trend={false}/><StatCard label="Published" value={loading ? '—' : posts.filter(post => (post.postStatus || post.status) === 'Published').length} sub="Live stories" icon={ArrowUpRight} tone="mint"/><StatCard label="Drafts" value={loading ? '—' : posts.filter(post => (post.postStatus || post.status) === 'Draft').length} sub="Work in progress" icon={PenLine} tone="peach"/><StatCard label="Categories" value={loading ? '—' : categories.length} sub="In your workspace" icon={Folder} tone="blue"/></section>
          <section className="dashboard-grid"><div className="panel recent-panel"><div className="panel-heading"><div><h2>Recent posts</h2><p>Your latest writing, all in one place.</p></div><button className="subtle-button" onClick={() => setPage('Posts')}>View all <ArrowUpRight size={14}/></button></div>{posts.length ? <div className="recent-post-list">{posts.slice(0, 3).map(post => <button className="recent-post" key={post.id} onClick={() => { setPage('Posts'); editPost(post) }}><span className="recent-post-icon"><FileText size={16}/></span><span className="recent-post-copy"><strong>{post.title}</strong><small>{post.category?.name || 'Uncategorized'} · {post.postStatus || post.status || 'Draft'}</small></span><PenLine size={14}/></button>)}</div> : <div className="posts-empty"><div className="empty-illustration"><FileText size={22}/><span><Plus size={13}/></span></div><strong>{loading ? 'Loading your posts…' : 'No posts yet'}</strong><p>{loading ? 'Your stories will appear here shortly.' : 'Your connected posts will show up here.'}</p><button className="text-button" onClick={() => setPage('Posts')}>View posts <ArrowUpRight size={14}/></button></div>}</div>
            <div className="panel side-panel"><div className="panel-heading"><div><h2>Quick overview</h2><p>Your content building blocks.</p></div><button className="plain-more" aria-label="More"><MoreHorizontal size={19}/></button></div><button className="overview-link" onClick={() => setPage('Categories')}><span className="overview-icon category-icon"><Folder size={16}/></span><span className="overview-copy"><strong>Categories</strong><small>Organize your writing</small></span><b>{loading ? '—' : categories.length}</b><ArrowUpRight size={15} className="overview-arrow"/></button><button className="overview-link" onClick={() => setPage('Tags')}><span className="overview-icon tag-icon"><Hash size={16}/></span><span className="overview-copy"><strong>Tags</strong><small>Add detail to your topics</small></span><b>{loading ? '—' : tags.length}</b><ArrowUpRight size={15} className="overview-arrow"/></button><div className="api-status"><span className={`status-dot ${error ? 'offline' : ''}`}/><span><strong>{error ? 'API unavailable' : 'API connected'}</strong><small>{error ? 'Check your backend connection' : 'Spring Boot · localhost:8080'}</small></span><ArrowDownRight size={15}/></div></div></section>
          <div className="dashboard-foot"><span>Made for ideas that deserve a little room.</span><span>FIELDNOTES STUDIO <span className="brand-dot">·</span> 2026</span></div>
        </>}
      </div>
    </main>
    {mobileNav && <button className="nav-scrim" onClick={() => setMobileNav(false)} aria-label="Close navigation"/>}
    {modal && <div className="modal-backdrop" onMouseDown={e => { if (e.target === e.currentTarget) setModal('') }}><div className="modal"><button className="modal-close icon-button" onClick={() => setModal('')} aria-label="Close"><X size={18}/></button><div className="modal-symbol"><Plus size={20}/></div><div className="eyebrow">CONTENT ORGANIZATION</div><h2>New {modal}</h2><p>{modal === 'category' ? 'Give a group of stories a clear home.' : 'Create a tag to add detail to your topics.'}</p><label className="form-label" htmlFor="item-name">{modal === 'category' ? 'Category' : 'Tag'} name</label><input autoFocus id="item-name" className="form-input" value={draft} onChange={e => setDraft(e.target.value)} onKeyDown={e => e.key === 'Enter' && createItem()} placeholder={modal === 'category' ? 'e.g. Design, Culture' : 'e.g. inspiration'} maxLength={modal === 'category' ? 100 : 30}/><div className="form-hint">{modal === 'category' ? '2–100 characters. Letters, numbers, and spaces.' : '2–30 characters. Letters, numbers, spaces, and hyphens.'}</div><div className="modal-actions"><button className="secondary-button" onClick={() => setModal('')}>Cancel</button><button className="primary-button" onClick={createItem} disabled={!draft.trim() || busy}><Plus size={16}/>{busy ? 'Saving…' : 'Create'}{!busy && <Check size={15}/>}</button></div></div></div>}
    {postDraft && <div className="modal-backdrop" onMouseDown={e => { if (e.target === e.currentTarget) { setEditingPost(null); setPostDraft(null) } }}><div className="modal post-editor-modal"><button className="modal-close icon-button" onClick={() => { setEditingPost(null); setPostDraft(null) }} aria-label="Close"><X size={18}/></button><div className="modal-symbol"><PenLine size={19}/></div><div className="eyebrow">POST MANAGEMENT</div><h2>{editingPost ? 'Edit post' : 'Write a post'}</h2><p>{editingPost ? 'Update your story, organization, and publishing status.' : 'Write a story and choose where and how to publish it.'}</p>{!editingPost && <><label className="form-label" htmlFor="post-user-id">Author user ID</label><input id="post-user-id" className="form-input" value={postDraft.userId} onChange={e => setPostDraft({ ...postDraft, userId: e.target.value })} placeholder="UUID required by the post API"/><div className="form-hint">Your create endpoint requires a userId query parameter.</div></>}<label className="form-label post-field-label" htmlFor="post-title">Title</label><input id="post-title" className="form-input" value={postDraft.title} maxLength={200} onChange={e => setPostDraft({ ...postDraft, title: e.target.value })}/><label className="form-label post-field-label" htmlFor="post-content">Content</label><textarea id="post-content" className="form-input post-content-input" value={postDraft.content} onChange={e => setPostDraft({ ...postDraft, content: e.target.value })}/><div className="post-form-grid"><div><label className="form-label" htmlFor="post-category">Category</label><select id="post-category" className="form-input" value={postDraft.categoryId} onChange={e => setPostDraft({ ...postDraft, categoryId: e.target.value })}><option value="">Select a category</option>{categories.map(category => <option key={category.id} value={category.id}>{category.name}</option>)}</select></div><div><label className="form-label" htmlFor="post-status">Status</label><select id="post-status" className="form-input" value={postDraft.status} onChange={e => setPostDraft({ ...postDraft, status: e.target.value })}><option value="Draft">Draft</option><option value="Published">Published</option></select></div></div><label className="form-label post-field-label" htmlFor="post-tags">Tags</label><select id="post-tags" className="form-input post-tags-select" multiple value={postDraft.tagIds} onChange={e => setPostDraft({ ...postDraft, tagIds: Array.from(e.target.selectedOptions, option => option.value) })}>{tags.map(tag => <option key={tag.id} value={tag.id}>{tag.name}</option>)}</select><div className="form-hint">Hold Ctrl (Windows) or Command (Mac) to select multiple tags.</div><div className="modal-actions"><button className="secondary-button" onClick={() => { setEditingPost(null); setPostDraft(null) }}>Cancel</button><button className="primary-button" onClick={savePost} disabled={busy || !postDraft.title.trim() || !postDraft.content.trim() || !postDraft.categoryId || (!editingPost && !postDraft.userId.trim())}><Check size={15}/>{busy ? 'Saving…' : editingPost ? 'Save changes' : 'Create post'}</button></div></div></div>}
    {toast && <div className="toast"><span className="toast-check"><Check size={14}/></span>{toast}</div>}
  </div>
}

function StatCard({ label, value, sub, icon: Icon, tone, trend = true }) { return <div className="stat-card"><div className={`stat-icon ${tone}`}><Icon size={17}/></div><div className="stat-label">{label}</div><div className="stat-value">{value}{trend && <span className="stat-trend"><ArrowUpRight size={13}/></span>}</div><div className="stat-sub">{sub}</div></div> }

function PostsPage({ posts, loading, query, onRefresh, onEdit, onCreate }) {
  const visiblePosts = posts.filter(post => `${post.title || ''} ${post.content || ''} ${post.category?.name || ''}`.toLowerCase().includes(query.toLowerCase()))
  return <><section className="page-heading collection-heading"><div><div className="eyebrow">YOUR WRITING SPACE</div><h1>Posts</h1><p>Review and update your stories.</p></div><div className="post-heading-actions"><button className="secondary-button" onClick={onRefresh}><RefreshCw size={15}/> Refresh</button><button className="primary-button" onClick={onCreate}><Plus size={16}/> Write a post</button></div></section><section className="panel posts-panel"><div className="panel-heading"><div><h2>All posts</h2><p>{visiblePosts.length} {visiblePosts.length === 1 ? 'story' : 'stories'} in your workspace</p></div></div><div className="post-list">{loading ? <div className="table-empty">Loading posts…</div> : visiblePosts.length ? visiblePosts.map(post => <article className="post-row" key={post.id}><div className="post-row-main"><div className="post-row-heading"><h3>{post.title || 'Untitled post'}</h3><span className={`post-status ${(post.postStatus || post.status || 'Draft').toLowerCase()}`}>{post.postStatus || post.status || 'Draft'}</span></div><p>{post.content || 'No content'}</p><div className="post-row-meta"><span>{post.category?.name || 'Uncategorized'}</span><span>{(post.tags || []).map(tag => tag.name).filter(Boolean).join(', ') || 'No tags'}</span></div></div><button className="secondary-button post-edit-button" onClick={() => onEdit(post)}><PenLine size={14}/> Edit</button></article>) : <div className="table-empty"><div className="empty-icon"><FileText size={20}/></div><strong>{query ? 'No matching posts' : 'No posts yet'}</strong><span>{query ? 'Try a different search.' : 'Posts from your API will appear here.'}</span>{!query && <button className="primary-button" onClick={onCreate}><Plus size={15}/> Write your first post</button>}</div>}</div></section><div className="footnote"><Activity size={14}/> Changes are saved directly to your Spring Boot API.</div></>
}

export default App
