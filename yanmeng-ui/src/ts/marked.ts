// import { Marked, marked } from "marked"

export const mark = (value: string) => {
    // const marked = new Marked(
    //     markedHighlight({
    //         langPrefix: 'hljs language-',
    //         highlight(code, lang) {
    //           // const language = hljs.getLanguage(lang) ? lang : 'markdown'
    //           // return hljs.highlight(code, { language }).value
    //         // langPrefix: 'hljs language-plaintext',
    //         // highlight(code, lang, info) {
    //         //   // const language = hljs.getLanguage(lang) ? lang : 'plaintext';
    //         //   // const preCode = hljs.highlight(code, { language }).value;
    //           hljs.registerLanguage("markdown", markdown);
    //           const preCode = hljs.highlight(code, { language:'markdown' }).value;
    //         //   return '<pre><code class="language-markdown">'+preCode+'</code></pre>'
    //           return preCode;
    //         // }F
    //         }
    //     })
    // );
    // const marked = new Marked();
    // return marked.parse(value);
    return value;
    // value = value.replace(/[\\\\]{1,2}n/g, '');
    // return marked(value)
}