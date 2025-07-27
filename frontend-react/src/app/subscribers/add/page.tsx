"use client";

import { executeToast } from "@/components/toast/toast.component";
import {
  SubscriberCreateModel,
  SubscriberOneModel,
} from "@/models/entities/subscriber/subscriber.model";
import { customAxiosClient } from "@/services/axios.service";
import WrapperComponent from "@/wrapper/wrapper";
import axios from "axios";
import { getCookie } from "cookies-next";
import Link from "next/link";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import { SubmitHandler, useForm } from "react-hook-form";
import { FaAddressBook, FaChevronLeft, FaPlusCircle } from "react-icons/fa";

// ||||||||||||||||||||||||||||| SubscriberAddPage Component ||||||||||||||||||||||||||||||||||||

interface ISubscriberAddPageProps {}
interface ISubscriberCreateModel {
  username: string;
  firstname: string;
  lastname: string;
  email: string;
  password: string;
  confirmPassword: string;
}

const SubscriberAddPage: FC<ISubscriberAddPageProps> = ({}) => {
  // Variables
  const title = "Ajouter un abonné";

  // Hooks
  const {
    register,
    handleSubmit,
    formState: { errors },
  } = useForm<ISubscriberCreateModel>();

  // Functions
  const onSubmit: SubmitHandler<ISubscriberCreateModel> = async (data) => {
    if (data.password == data.confirmPassword) {
      let newSub = new SubscriberCreateModel(
        data.username,
        data.firstname,
        data.lastname,
        data.email,
        data.password
      );
      let response = await customAxiosClient
        .post(`/api/subscribers/create`, newSub, {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        })
        .then((res) => res.data);
      if (response.code === 200) {
        executeToast(response.data.message, "success");
        window.location.href = "/subscribers";
      } else {
        executeToast(response.data.message, "error");
      }
    } else {
      executeToast("Les mots de passes ne sont pas identiques", "error");
    }
  };

  // Return
  return (
    <WrapperComponent>
      <section
        aria-label="member-details-page"
        className="flex flex-col gap-y-8"
      >
        <section aria-label="title" className="flex items-end justify-between">
          <div aria-label="left" className="flex flex-col gap-y-4">
            <div aria-label="go-back" className="flex">
              <Link href="/subscribers" className="flex items-center gap-x-2">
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
                <FaAddressBook className="text-2xl" />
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
                Ajouter l'abonné
              </button>
            </section>
          </form>
        </section>
      </section>
    </WrapperComponent>
  );
};
export default SubscriberAddPage;
