"use client";

import { executeToast } from "@/components/toast/toast.component";
import { customAxiosClient } from "@/services/axios.service";
import WrapperComponent from "@/wrapper/wrapper";
import axios from "axios";
import { getCookie } from "cookies-next";
import Link from "next/link";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import { SubmitHandler, useForm } from "react-hook-form";
import { FaCheckCircle, FaChevronLeft, FaTags } from "react-icons/fa";

// ||||||||||||||||||||||||||||| GenreAddPage Component ||||||||||||||||||||||||||||||||||||

interface IGenreAddPageProps {}
interface IGenreForm {
  name: string;
}
const GenreAddPage: FC<IGenreAddPageProps> = ({}) => {
  // ||||||| Variables |||||||
  const title = "Ajouter un genre";

  // ||||||| Hooks ||||||||
  const { register, handleSubmit } = useForm<IGenreForm>();

  // ||||||| Functions ||||||||
  const onSubmitGenre: SubmitHandler<IGenreForm> = async (data) => {
    // Add genre
    const res = await customAxiosClient
      .post(`/api/genres/create`, data, {
        headers: { Authorization: `Bearer ${getCookie("JTS")}` },
      })
      .then((res) => res.data);
    if (res.code === 200) {
      executeToast("Genre ajouté", "success");
      location.href = "/genres";
    } else {
      executeToast(res.data.message, "error");
    }
  };

  // ||||||| Effect ||||||||

  // Return
  return (
    <WrapperComponent>
      <section
        aria-label="movie-details-page"
        className="flex flex-col gap-y-8"
      >
        <section
          aria-label="movie-details-page"
          className="flex flex-col gap-y-8"
        >
          <section
            aria-label="title"
            className="flex items-end justify-between"
          >
            <div aria-label="left" className="flex flex-col gap-y-4">
              <div aria-label="go-back" className="flex">
                <Link href="/genres" className="flex items-center gap-x-2">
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
                  <FaTags className="text-2xl" />
                </div>
                <h1>{title}</h1>
              </div>
            </div>
          </section>
        </section>
        <section className="flex flex-col gap-y-10">
          <form
            className="flex flex-col gap-y-4"
            onSubmit={handleSubmit(onSubmitGenre)}
          >
            <div aria-label="name" className="form-group">
              <label htmlFor="name">
                Nom du genre <b className="text-tw-error">*</b>
              </label>
              <input
                type="text"
                {...register("name", {
                  required: true,
                  maxLength: 50,
                  minLength: 3,
                })}
              />
            </div>
            <div aria-label="edit-button" className="flex justify-end mt-8">
              <button
                className="btn text-tw-text-light bg-tw-success"
                type="submit"
              >
                <FaCheckCircle className="text-2xl" />
                Ajouter le genre
              </button>
            </div>
          </form>
        </section>
      </section>
    </WrapperComponent>
  );
};
export default GenreAddPage;
