export type Question = {
    id: number,
    content: string,
    optionList: Array<Option>
}

export type Option = {
    content: string,
    isCorrect: boolean
}

export type ViewCss = {
    backgroundColor: string,
    color: string,
    borderRadius: string
}

export type Tag = {
    id: string,
    name: string
}

export type Subject = {
    id: string,
    name: string,
    isShow: boolean,
    child: Subject[]
}

// export type 