"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { SubmitHandler, useForm } from "react-hook-form";
import { FaChevronLeft, FaUser, FaPlusCircle } from "react-icons/fa";
import axios from "axios";
import Link from "next/link";
import validator from "validator";

import { MemberCreateModel } from "@/models/entities/member/member.model";
import WrapperComponent from "@/wrapper/wrapper";
import { executeToast } from "@/components/toast/toast.component";
import { customAxiosClient } from "@/services/axios.service";
import { getCookie } from "cookies-next";

// ||||||||||||||||||||||||||||| MemberAddPage Component ||||||||||||||||||||||||||||||||||||

interface IMemberAddPageProps {}
interface MemberFormDataType {
  username: string;
  firstname: string;
  lastname: string;
  email: string;
  password: string;
  confirmPassword: string;
  role: "MEMBER" | "ADMIN" | "";
}

const MemberAddPage: FC<IMemberAddPageProps> = ({}) => {
  // ||||||| Variables |||||||
  const title = "Ajouter un Membre";

  // ||||||| States |||||||
  const [member, setMember] = useState<MemberCreateModel>();
  const { register, handleSubmit, reset, setValue, watch } =
    useForm<MemberFormDataType>();

  // ||||||| Functions |||||||
  const initForm = () => {
    setValue("username", "");
    setValue("firstname", "");
    setValue("lastname", "");
    setValue("email", "");
    setValue("password", "");
    setValue("confirmPassword", "");
    setValue("role", "");
  };
  const addMember = async (data: MemberFormDataType) => {
    if (!validator.isEmail(data.email)) {
      executeToast("Email non valide", "error");
      return;
    }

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

    const newMember = new MemberCreateModel(
      data.username,
      data.firstname,
      data.lastname,
      data.email,
      data.role,
      data.password
    );
    let results = await customAxiosClient
      .post(`/api/auth/register`, newMember.get(), {
        headers: { Authorization: `Bearer ${getCookie("JTS")}` },
      })
      .then((res) => res.data);
    if (results.code === 200) {
      reset();
      executeToast(results.message, "success");
      window.location.href = "/members";
    } else {
      executeToast(results.message, "error");
    }
  };

  const onSubmit: SubmitHandler<MemberFormDataType> = (data) => {
    const pwd = watch("password");
    const cpwd = watch("confirmPassword");

    if (pwd === cpwd) {
      addMember(data);
      // console.log(data);
    } else {
      executeToast("Les mots de passes ne sont pas identiques", "error");
    }
  };

  // ||||||| Effects |||||||
  useEffect(() => {
    initForm();
  }, []);

  // ||||||| Render |||||||
  return (
    <WrapperComponent>
      <section
        aria-label="member-details-page"
        className="flex flex-col gap-y-8"
      >
        <section aria-label="title" className="flex items-end justify-between">
          <div aria-label="left" className="flex flex-col gap-y-4">
            <div aria-label="go-back" className="flex">
              <Link href="/members" className="flex items-center gap-x-2">
                <FaChevronLeft className="text-2xl" />
                <span className="text-sm font-semibold">
                  Revenir à la liste
                </span>
              </Link>
            </div>
            <div
              aria-label="text"
              className="flex items-center justify-between gap-x-2"
            >
              <div
                aria-label="icon"
                className="flex items-center justify-center h-10 w-10 rounded-full bg-tw-secondary text-tw-text-light"
              >
                <FaUser className="text-2xl" />
              </div>
              <h1>{title}</h1>
            </div>
          </div>
        </section>
      </section>
      <section className="mt-8">
        <section aria-label="edit-tab">
          <form
            className="flex flex-col gap-y-4"
            onSubmit={handleSubmit(onSubmit)}
          >
            <div aria-label="role" className="form-group">
              <label htmlFor="role">Rôle</label>
              <select
                {...register("role", { required: true })}
                defaultValue=""
                className="py-2 px-2 cursor-pointer border-2 rounded-lg border-black/20 bg-white"
              >
                <option value="" disabled>
                  Veuillez definir un rôle
                </option>
                <option value="MEMBER">Membre</option>
                <option value="ADMIN">Admin</option>
              </select>
            </div>
            <div aria-label="title" className="form-group">
              <label htmlFor="title">Username</label>
              <input
                type="text"
                {...register("username", { required: true })}
              />
            </div>
            <div aria-label="firstname" className="form-group">
              <label htmlFor="firstname">FirstName</label>
              <textarea
                id="firstname"
                cols={30}
                rows={5}
                {...register("firstname")}
              ></textarea>
            </div>
            <div aria-label="lastname" className="form-group">
              <label htmlFor="lastname">LastName</label>
              <input type="text" {...register("lastname")} />
            </div>
            <div aria-label="email" className="form-group">
              <label htmlFor="email">Email Address</label>
              <input type="email" {...register("email", { required: true })} />
            </div>
            <div aria-label="password" className="form-group">
              <label htmlFor="password">Password</label>
              <input
                type="password"
                {...register("password", { required: true })}
              />
            </div>
            <div aria-label="confirm-password" className="form-group">
              <label htmlFor="confirm-password">Confirm Password</label>
              <input
                type="password"
                {...register("confirmPassword", { required: true })}
              />
            </div>
            <section aria-label="edit-button" className="flex justify-end mt-8">
              <button
                className="btn text-tw-text-light bg-tw-success"
                type="submit"
              >
                <FaPlusCircle className="text-2xl" />
                Ajouter le membre
              </button>
            </section>
          </form>
        </section>
      </section>
    </WrapperComponent>
  );
};
export default MemberAddPage;
