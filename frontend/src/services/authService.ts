import api from './api'

export interface LoginRequest {
  username: string
  password: string
}

export interface RegisterRequest {
  username: string
  email: string
  password: string
  role?: string
}

export interface AuthResponse {
  token: string
  type: string
  id: number
  username: string
  email: string
  role: string
}

export const authService = {
  login: async (credentials: LoginRequest) => {
    const response = await api.post('/auth/login', credentials)
    return response.data.data
  },
  
  register: async (userData: RegisterRequest) => {
    const response = await api.post('/auth/register', userData)
    return response.data.data
  },
  
  logout: () => {
    localStorage.removeItem('token')
    localStorage.removeItem('user')
  },
}

