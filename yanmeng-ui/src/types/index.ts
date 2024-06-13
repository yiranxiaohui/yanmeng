export type Page<T> = {
    pageNumber: number,
    pageSize: number,
    records: Array<T>,
    totalPage: number,
    totalRow: number
}

export type Css = {
    backgroundColor: string
}