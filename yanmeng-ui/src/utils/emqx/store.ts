import type { MqttClient } from "mqtt";
import { ref } from "vue";

const client = ref({} as MqttClient)

export const getClient = () => {
    return client.value;
}

export const setClient = (tClient: MqttClient) => {
    client.value = tClient;
}