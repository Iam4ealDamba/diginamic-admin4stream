"use client";

import { executeToast } from "@/components/toast/toast.component";
import { SeasonOneModel } from "@/models/entities/show/show.model";
import { customAxiosClient } from "@/services/axios.service";
import axios from "axios";
import { getCookie } from "cookies-next";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import { useForm } from "react-hook-form";
import { FaCheckCircle } from "react-icons/fa";

// ||||||||||||||||||||||||||||| ManageEpisodeCreatePage Component ||||||||||||||||||||||||||||||||||||

interface IManageEpisodeCreatePageProps {
  season: SeasonOneModel;
  defaultEpisodeNumber: number;
}
interface IManageEpisodeCreatePageFormValues {
  title: string;
  description: string;
  number: string;
  duration: number;
  year: number;
  rating: number;
  image: string;
}

const ManageEpisodeCreatePage: FC<IManageEpisodeCreatePageProps> = ({
  season,
  defaultEpisodeNumber,
}) => {
  // ||||||| Hooks |||||||
  const { register, handleSubmit, reset, watch } =
    useForm<IManageEpisodeCreatePageFormValues>();

  // ||||||| Functions |||||||
  const onSubmitEpisode = async (data: IManageEpisodeCreatePageFormValues) => {
    const newEpisode = { ...data, season: season };

    let response = await customAxiosClient
      .post(`/api/episodes/create`, newEpisode, {
        headers: { Authorization: `Bearer ${getCookie("JTS")}` },
      })
      .then((response) => response.data);

    if (response.code === 200) {
      executeToast(response.message, "success");
      reset();
      location.reload();
    } else {
      executeToast(response.message, "error");
    }
  };

  // Return
  return (
    <section
      aria-label="episode-create-container"
      className="flex flex-col gap-y-4"
    >
      <div aria-label="episode-create-container-header">
        <div aria-label="episode-create-container-header-left">
          <h3 className="text-lg font-semibold">Créer un episode</h3>
        </div>
      </div>
      <div aria-label="episode-create-container-content">
        <form
          className="flex flex-col gap-y-4"
          onSubmit={handleSubmit(onSubmitEpisode)}
        >
          <div aria-label="title" className="form-group">
            <label htmlFor="title">
              Titre de l'episode <b className="text-tw-error">*</b>
            </label>
            <input type="text" {...register("title", { required: true })} />
          </div>
          <div aria-label="number" className="form-group">
            <label htmlFor="number">
              Numéro de l'episode <b className="text-tw-error">*</b>
            </label>
            <input
              type="text"
              {...register("number", { required: true })}
              defaultValue={defaultEpisodeNumber}
            />
          </div>
          <div aria-label="description" className="form-group">
            <label htmlFor="description">Description de l'episode</label>
            <textarea
              {...register("description")}
              rows={4}
              cols={50}
              defaultValue={""}
            ></textarea>
          </div>
          <div aria-label="duration" className="form-group">
            <label htmlFor="duration">Duree de l'episode</label>
            <input type="text" {...register("duration")} />
          </div>
          <div aria-label="year" className="form-group">
            <label htmlFor="year">Annee de l'episode</label>
            <input type="text" {...register("year")} />
          </div>
          <div aria-label="rating" className="form-group">
            <label htmlFor="rating">Note de l'episode</label>
            <input type="text" {...register("rating")} />
          </div>
          <div aria-label="image" className="form-group">
            <label htmlFor="image">Image de l'episode</label>
            <input type="text" {...register("image")} />
          </div>
          <div aria-label="edit-button" className="flex justify-end mt-8">
            <button
              className="btn text-tw-text-light bg-tw-success"
              type="submit"
            >
              <FaCheckCircle className="text-2xl" />
              Créer l'episode
            </button>
          </div>
        </form>
      </div>
    </section>
  );
};
export default ManageEpisodeCreatePage;
