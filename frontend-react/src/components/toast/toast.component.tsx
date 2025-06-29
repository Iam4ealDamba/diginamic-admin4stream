import { toast } from "react-toastify";

export const executeToast = (
  message: string,
  type: "success" | "error" | "info"
) => {
  toast(message, { type: type });
};
