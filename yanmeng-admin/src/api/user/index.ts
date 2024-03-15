import request from '@/axios'
import { UserInfoType } from './types'

export const getUserListApi = (): Promise<IResponse<UserInfoType[]>> => {
  return request.get({ url: '/api/user/list' })
}

export const updateUserInfoApi = (data: UserInfoType): Promise<IResponse> => {
  return request.put({ url: '/api/user/update', data })
}
