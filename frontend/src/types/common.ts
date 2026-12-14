export interface ApiResponse<T> {
  data: T
  message?: string
}

export interface ErrorPayload {
  code: string
  message: string
}