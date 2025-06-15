import ResponseModel from "@/models/response/response.model";
import axios from "axios";
import { getCookie } from "cookies-next";

export const customAxios = axios.create({
  baseURL: "http://localhost:8090/api",
  headers: {
    "Content-Type": "application/json",
  },
  withCredentials: true,
});

// Request Interceptor
customAxios.interceptors.request.use((request) => {
  const token = getCookie("admin4stream_token");
  if (token) {
    request.headers.Authorization = `Bearer ${token}`;
  }
  return request;
});

// Response Interceptor
customAxios.interceptors.response.use(
  (response) => {
    const responseData = response.data;
    const responseModel = new ResponseModel(
      responseData.code,
      responseData.message,
      responseData.data
    );

    return {
      ...response,
      data: responseModel,
    };
  },
  (error) => Promise.reject(error)
);
