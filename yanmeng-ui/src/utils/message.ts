
export const sendMessage = () => {
    // #ifdef APP-PLUS

    plus.push.createMessage("您有一条新的消息！");

    // #endif

}