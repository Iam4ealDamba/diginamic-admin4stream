"use client";

import RegularModalComponent from "@/components/modals/regular-modal/page";
import { executeToast } from "@/components/toast/toast.component";
import {
  EpisodeOneModel,
  SeasonOneModel,
} from "@/models/entities/show/show.model";
import { customAxiosClient } from "@/services/axios.service";
import axios from "axios";
import { getCookie } from "cookies-next";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { useForm } from "react-hook-form";
import { FaTrash } from "react-icons/fa";
import { FaPenToSquare } from "react-icons/fa6";

// ||||||||||||||||||||||||||||| ManageEpisodeEditPage Component ||||||||||||||||||||||||||||||||||||

interface IManageEpisodeEditPageProps {
  // Props
  season: SeasonOneModel;
  selectedEpisode: EpisodeOneModel;
}
interface IManageEpisodeEditPageFormValues {
  // Props
  title: string;
  description: string;
  number: string;
  duration: number;
  year: number;
  rating: number;
  image: string;
}

const ManageEpisodeEditPage: FC<IManageEpisodeEditPageProps> = ({
  season,
  selectedEpisode,
}) => {
  // ||||||| Hooks |||||||
  const { register, handleSubmit, reset, watch } =
    useForm<IManageEpisodeEditPageFormValues>();
  const [showModal, setShowModal] = useState<boolean>(false);

  // ||||||| Functions |||||||
  const initializeForms = () => {
    reset({
      title: selectedEpisode.title,
      description: selectedEpisode.description,
      number: selectedEpisode.number.toString(),
      duration: selectedEpisode.duration,
      year: selectedEpisode.year,
      rating: selectedEpisode.rating,
      image: selectedEpisode.image,
    });
  };

  const handleDeleteEpisode = async () => {
    const response = await customAxiosClient
      .delete(`/api/episodes/delete?id=${selectedEpisode.id}`, {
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

  const onSubmitEpisode = async (data: IManageEpisodeEditPageFormValues) => {
    const newEpisode = { ...data, season: season };

    let response = await customAxiosClient
      .put(`/api/episodes/update?id=${selectedEpisode.id}`, newEpisode, {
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

  // ||||||| Render |||||||
  useEffect(() => initializeForms(), []);

  // Return
  return (
    <>
      <section
        aria-label="episode-edit-container"
        className="flex flex-col gap-y-4"
      >
        <div aria-label="episode-create-container-header">
          <div aria-label="episode-create-container-header-left">
            <h3 className="text-lg font-semibold">Créer un épisode</h3>
          </div>
        </div>
        <div aria-label="episode-create-container-forms" className="space-y-4">
          <form onSubmit={handleSubmit(onSubmitEpisode)} className="space-y-4">
            <div aria-label="title" className="form-group">
              <label htmlFor="title">
                Titre de l&apos;épisode <b className="text-tw-error">*</b>
              </label>
              <input type="text" {...register("title", { required: true })} />
            </div>
            <div aria-label="description" className="form-group">
              <label htmlFor="description">Description</label>
              <textarea {...register("description")} />
            </div>
            <div aria-label="number" className="form-group">
              <label htmlFor="number">Numéro de l&apos;épisode</label>
              <input type="number" {...register("number")} />
            </div>
            <div aria-label="duration" className="form-group">
              <label htmlFor="duration">Durée de l&apos;épisode</label>
              <input type="number" {...register("duration")} />
            </div>
            <div aria-label="year" className="form-group">
              <label htmlFor="year">Année de l&apos;épisode</label>
              <input type="number" {...register("year")} />
            </div>
            <div aria-label="rating" className="form-group">
              <label htmlFor="rating">Note de l&apos;épisode</label>
              <input type="number" {...register("rating")} />
            </div>
            <div aria-label="image" className="form-group">
              <label htmlFor="image">Image de l&apos;épisode</label>
              <input type="text" {...register("image")} />
            </div>
            <div
              aria-label="edit-button"
              className="flex gap-x-4 justify-end mt-8"
            >
              <button
                className="btn text-tw-text-light bg-tw-error"
                type="button"
                onClick={() => setShowModal(true)}
              >
                <FaTrash className="text-2xl" />
                Supprimer l&apos;épisode
              </button>
              <button
                className="btn text-tw-text-light bg-tw-success"
                type="submit"
              >
                <FaPenToSquare className="text-2xl" />
                Modifier l&apos;épisode
              </button>
            </div>
          </form>
        </div>
      </section>
      <RegularModalComponent showModal={showModal}>
        <section className="h-full flex flex-col gap-y-4">
          <div
            aria-label="modal-title"
            className="flex items-center justify-between pb-2 border-b-2 border-b-black/20"
          >
            <h3 className="text-xl font-semibold">Supprimer l&apos;épisode</h3>
            <FaTrash className="text-2xl" />
          </div>
          <div aria-label="modal-content" className="flex-1 flex flex-col">
            <p className="flex-1 text-sm">
              Souhaitez-vous vraiment supprimer cette épisode ?
            </p>
            <div
              aria-label="actions"
              className="flex items-center justify-end gap-x-4"
            >
              <button
                aria-label="cancel"
                className="btn btn-secondary"
                onClick={() => setShowModal(false)}
              >
                Annuler
              </button>
              <button
                aria-label="confirm"
                className="btn bg-tw-error text-tw-text-light"
                onClick={() => handleDeleteEpisode()}
              >
                Supprimer
              </button>
            </div>
          </div>
        </section>
      </RegularModalComponent>
    </>
  );
};
export default ManageEpisodeEditPage;
