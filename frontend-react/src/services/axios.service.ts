import ResponseModel from "@/models/response/response.model";
import axios from "axios";
import { apiRoutes } from "@/models/routes/routes.model";

export const customAxiosClient = axios.create({
  baseURL: process.env.NEXT_PUBLIC_ORIGIN_PATH,
  headers: {
    "Content-Type": "application/json",
  },
  withCredentials: true,
});

export const customAxios = axios.create({
  baseURL: process.env.NEXT_PUBLIC_SERVER_PATH,
  headers: {
    "Content-Type": "application/json",
  },
  withCredentials: true,
});

// Request Interceptor
customAxiosClient.interceptors.request.use(async (request) => {
  const token = request.headers["Authorization"];

  if (token && token !== "") {
    await axios
      .get(process.env.NEXT_PUBLIC_SERVER_PATH + apiRoutes.auth.refresh, {
        headers: { Authorization: token },
      })
      .then((res) => {
        if (res.data.code === 200) {
          request.headers["Authorization"] = `${res.data.data.token}`;
        } else request.headers["Authorization"] = "";
      })
      .catch((e) => {
        console.error(e);
        request.headers["Authorization"] = "";
      });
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
  (error) => {
    if (axios.isCancel(error)) {
      console.warn("Request was canceled:", error.message);
    }
    return Promise.reject(error);
  }
);
