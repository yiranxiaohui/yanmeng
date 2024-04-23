export type School = {
    id: string,
    name: string,
    badgeUrl: string,
    province: string,
    is985: boolean,
    is211: boolean,
    isGood: boolean,
    introduction: string,
    scholarship: string
}

export type Page<T> = {
    pageNumber: number,
    pageSize: number,
    records: Array<T>,
    totalPage: number,
    totalRow: number
}