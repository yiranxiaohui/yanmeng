//用于组件之间的通信，实现了简单的事件总线功能
import { ref } from 'vue';

const eventBus = ref(new Map());

// 发射事件
export const emitEvent = (event: string, data: any) => {
    const handlers = eventBus.value.get(event) || [];
    handlers.forEach((handler: (data: any) => void) => handler(data));
};

// 监听事件
export const onEvent = (event: string, handler: (data: any) => void) => {
    if (!eventBus.value.has(event)) {
        eventBus.value.set(event, []);
    }
    eventBus.value.get(event).push(handler);
};