import {createAPI} from '@/utils/request'

export const list = data => createAPI('https://mock.itxinfei.com/mock/29/table/list', 'get', data)
