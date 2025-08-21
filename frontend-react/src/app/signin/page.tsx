"use client";

import { executeToast } from "@/components/toast/toast.component";
import { getCookie, setCookie } from "cookies-next";
import axios from "axios";
import ms from "ms";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { SubmitHandler, useForm } from "react-hook-form";
import { FaEye, FaEyeSlash } from "react-icons/fa";

import validator from "validator";
import GlobalLoadingPage from "../../components/loader/global/page";
import { customAxiosClient } from "@/services/axios.service";

// ||||||||||||||||||||||||||||| SignInPage Component ||||||||||||||||||||||||||||||||||||

interface ISignInPageProps {}

interface ISignInForm {
  username: string;
  password: string;
}

const SignInPage: FC<ISignInPageProps> = ({}) => {
  // ||||||| Hooks |||||||
  const [showPassword, setShowPassword] = useState(false);
  const { register, handleSubmit, reset } = useForm<ISignInForm>();
  const [isLoading, setIsLoading] = useState(true);

  // ||||||| Functions ||||||||
  const initializeForm = () => {
    let isTokenProvided = getCookie("JTS");
    if (isTokenProvided) window.location.href = "/";
    else {
      reset();
      setIsLoading(false);
    }
  };

  const handleSubmitForm: SubmitHandler<ISignInForm> = async (data) => {
    if (
      !validator.isStrongPassword(data.password, {
        minLength: 8,
        minLowercase: 1,
        minUppercase: 1,
        minNumbers: 1,
        minSymbols: 1,
      })
    ) {
      executeToast(
        "Le mot de passe doit contenir au moins 8 caractères, une majuscule, une minuscule, un chiffre et un symbole",
        "error"
      );
      return;
    }

    let response = await customAxiosClient
      .post(
        "/api/auth/signin",
        {
          username: data.username,
          password: data.password,
        },
        {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        }
      )
      .then((res) => res.data);
    if (response.code === 200) {
      setCookie("JTS", response.data.token, {
        expires: new Date(Date.now() + ms("30m")),
      });
      executeToast("Connexion réussie", "success");
      window.location.href = "/";
    } else {
      executeToast(response.message, "error");
    }
  };

  // ||||||| Effect ||||||||
  useEffect(() => initializeForm(), []);

  // Return
  return isLoading ? (
    <GlobalLoadingPage />
  ) : (
    <main className="flex h-full">
      <section className="flex-1 h-full max-tw-media-lg:hidden">
        <img
          src="/login-image.jpg"
          alt=""
          className="w-full h-full object-cover"
        />
      </section>
      <section className="flex flex-col w-full bg-tw-primary max-w-[700px] p-12 max-tw-media-lg:max-w-none">
        <div className="flex justify-end">
          <img src="/logo/logo.svg" alt="" className="w-[200px]" />
        </div>
        <div className="flex-1 flex flex-col justify-center gap-y-6">
          <div className="flex flex-col justify-center w-full">
            <h1 className="text-3xl font-bold !text-center text-white">
              Connectez-vous
            </h1>
            <p className="!text-center mt-2 text-gray-400">
              Connectez-vous et accéder à toutes les fonctionnalités de notre
              plateforme.
            </p>
          </div>
          <div className="flex justify-center">
            <form
              onSubmit={handleSubmit(handleSubmitForm)}
              className="flex flex-col w-full gap-y-6 max-w-[500px]"
            >
              <div className="w-full">
                <input
                  type="text"
                  placeholder="Nom d'utilisateur"
                  className="w-full p-3 bg-white rounded-md"
                  {...register("username", { required: true })}
                />
              </div>
              <div className="w-full relative">
                <input
                  type={showPassword ? "text" : "password"}
                  placeholder="Mot de passe"
                  className="w-full p-3 pr-10 bg-white rounded-md"
                  {...register("password", { required: true })}
                />
                <FaEye
                  onClick={() => setShowPassword(!showPassword)}
                  className={
                    "absolute right-4 top-1/2 -translate-y-1/2 cursor-pointer " +
                    (showPassword ? "hidden" : "block")
                  }
                />
                <FaEyeSlash
                  onClick={() => setShowPassword(!showPassword)}
                  className={
                    "absolute right-4 top-1/2 -translate-y-1/2 cursor-pointer " +
                    (showPassword ? "block" : "hidden")
                  }
                />
              </div>
              <button
                type="submit"
                className="btn mt-8 p-3 bg-tw-secondary text-tw-text-light rounded-md"
              >
                Se connecter
              </button>
            </form>
          </div>
        </div>
      </section>
    </main>
  );
};
export default SignInPage;
