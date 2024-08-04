import { ref } from 'vue';

const eventBus = ref(new Map());

export const emitEvent = (event: string, data: any) => {
    const handlers = eventBus.value.get(event) || [];
    handlers.forEach((handler: (data: any) => void) => handler(data));
};

export const onEvent = (event: string, handler: (data: any) => void) => {
    if (!eventBus.value.has(event)) {
        eventBus.value.set(event, []);
    }
    eventBus.value.get(event).push(handler);
};