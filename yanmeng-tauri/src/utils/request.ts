import { useAuthStore } from "@/store/auth";
import axios from "axios";

const instance = axios.create(getConfig())

instance.interceptors.request.use(
    (request) => {
        const useStore = useAuthStore();
        console.log(request.headers.Authorization);
        console.log(useStore.getToken);
        request.headers.setAuthorization(useStore.getToken);
        return request; 
    },
    (error) => {

    }
)

instance.interceptors.response.use(
    (response) => {
        const { code, msg} = response.data as Result;
        if(code === 200) {
            return response.data;
        }
        return Promise.reject(new Error(msg || "Error"));
    },
    (error) => {
        return Promise.reject(error);
    }
)

function getConfig() {
    let config = {
        baseURL: import.meta.env.VITE_BASE_API,
        timeout: 5000,
        headers: {
            "Content-Type": "application/json;charset=utf-8",
            "Authorization": ""
        }
    }
    return config;
}

export type Result = {
    code: number;
    msg: string;
    data: any;
};

export default instance;