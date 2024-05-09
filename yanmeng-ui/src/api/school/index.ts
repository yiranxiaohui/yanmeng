import type { Page } from "@/types"
import request from "@/utils/request"
import type { School } from "./type"

export const searchSchoolByKeyword = (keyword: string) => {
    return request({
        url: '/school/search',
        method: 'GET',
        data: {
            'keyword': keyword
        }
    })
}

export const getSchoolList = () => {
    return request({
        url: '/school/list',
        method: 'GET',
    })
}

export const getSchoolPageList = (page : Page<School>) => {
    return request({
        url: '/school/page',
        method: 'GET',
        data: {
            'pageNumber': page.pageNumber,
            'pageSize': page.pageSize
        }
    })
}

export const getGraduateSchoolList = (page : number, size: number, keyword: string) => {
    return request({
        url: '/school/graduate/list',
        method: 'GET',
        data: {
            'page': page,
            'size': size,
            'keyword': keyword
        }
    })
}

export const getSchoolInfo = (id : number) => {
    return request({
        url: '/school/info',
        method: 'GET',
        data: {
            'id': id
        }
    })
}

export const predictedScore = (schoolName: string, specialName: string) => {
    return request({
        url: '/school/predict',
        method: 'GET',
        data: {
            schoolName: schoolName,
            specialName: specialName
        }
    })
}

export const getSchoolBadge = (schoolName: string) => {
    return request({
        url: '/school/badge',
        method: 'GET',
        data: {
            schoolName: schoolName
        }
    })
}

