export type Question = {
    id: string,
    content: string,
    optionList: Array<Option>
}

export type Option = {
    id: string,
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
    picture: string,
    name: string,
    isShow: boolean,
    child: Subject[]
}

export type Error = {
    questionId: string,
    optionId: string
}