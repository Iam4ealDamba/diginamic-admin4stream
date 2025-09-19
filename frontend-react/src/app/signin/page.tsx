"use client";

import { executeToast } from "@/components/toast/toast.component";
import { getCookie, setCookie } from "cookies-next";
import { FC, useEffect, useState } from "react";
import { SubmitHandler, useForm } from "react-hook-form";
import { FaEye, FaEyeSlash } from "react-icons/fa";
import GlobalLoadingPage from "../../components/loader/global/page";
import { customAxiosClient } from "@/services/axios.service";

interface ISignInPageProps {}

interface ISignInForm {
  username: string;
  password: string;
}

const SignInPage: FC<ISignInPageProps> = ({}) => {
  const [showPassword, setShowPassword] = useState(false);
  const { register, handleSubmit, reset } = useForm<ISignInForm>();
  const [isLoading, setIsLoading] = useState(true);

  const onSubmit: SubmitHandler<ISignInForm> = async (data) => {
    try {
      setIsLoading(true);
      const response = await customAxiosClient
        .post("/api/auth/signin", data)
        .then((res) => res.data);

      setCookie("JTS", response.data.token);
      executeToast("Connexion réussie ✅", "success");
      location.href = "/";
    } catch (error: any) {
      executeToast(
        error.response?.data?.message || "Erreur de connexion",
        "error"
      );
    } finally {
      setIsLoading(false);
    }
  };

  const initializeForm = () => {
    let isTokenProvided = getCookie("JTS");
    if (isTokenProvided) window.location.href = "/";
    else {
      reset();
      setIsLoading(false);
    }
  };

  useEffect(() => {
    initializeForm();
  }, []);

  if (isLoading) return <GlobalLoadingPage />;

  return (
    <div className="flex items-center justify-center min-h-screen bg-gradient-to-br from-base-200 to-base-300">
      <div className="card w-96 bg-base-100 shadow-2xl">
        <div className="card-body">
          <h2 className="text-2xl font-bold text-center mb-4">Connexion</h2>
          <form
            onSubmit={handleSubmit(onSubmit)}
            className="flex flex-col gap-4"
          >
            <input
              type="text"
              placeholder="Nom d’utilisateur"
              {...register("username", { required: true })}
              className="input input-bordered w-full"
            />
            <div className="relative">
              <input
                type={showPassword ? "text" : "password"}
                placeholder="Mot de passe"
                {...register("password", { required: true })}
                className="input input-bordered w-full pr-10"
              />
              <span
                className="absolute inset-y-0 right-3 flex items-center cursor-pointer text-gray-500"
                onClick={() => setShowPassword(!showPassword)}
              >
                {showPassword ? <FaEyeSlash /> : <FaEye />}
              </span>
            </div>
            <button type="submit" className="btn btn-primary w-full mt-2">
              Se connecter
            </button>
          </form>
        </div>
      </div>
    </div>
  );
};

export default SignInPage;
