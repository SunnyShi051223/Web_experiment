import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  timeout: 10000,
  headers: { 'Content-Type': 'application/json' }
})

/** 用户登录 */
export function login(username, password) {
  return api.post('/user/login', { username, password })
}

/** 用户注册 */
export function register(username, password, email, birthday, avatar) {
  return api.post('/user/register', { username, password, email, birthday, avatar })
}

/** 上传头像 */
export function uploadAvatar(file) {
  const formData = new FormData()
  formData.append('file', file)
  return api.post('/user/upload', formData, {
    headers: { 'Content-Type': 'multipart/form-data' },
    timeout: 30000
  })
}

/** 修改密码 */
export function updatePassword(username, oldPassword, newPassword) {
  return api.post('/user/updatePwd', { username, oldPassword, newPassword })
}

/** 编辑个人信息 */
export function updateUserProfile(id, email, birthday, avatar) {
  return api.put('/user/update', { id, email, birthday, avatar })
}

/** 获取用户列表（需要传入当前用户ID和角色） */
export function getUserList(page, pageSize, keyword, userId, role) {
  return api.get('/user/list', { params: { page, pageSize, keyword, userId, role } })
}

/** 删除用户 */
export function deleteUser(id) {
  return api.delete('/user/delete', { params: { id } })
}

/** 获取文章列表（需要传入当前用户ID和角色） */
export function getArticleList(page, pageSize, keyword, userId, role) {
  return api.get('/article/list', { params: { page, pageSize, keyword, userId, role } })
}

/** 新增文章 */
export function addArticle(article) {
  return api.post('/article/add', article)
}

/** 更新文章 */
export function updateArticle(article) {
  return api.put('/article/update', article)
}

/** 删除文章 */
export function deleteArticle(id) {
  return api.delete('/article/delete', { params: { id } })
}

export default api
