"use client";

import RegularModalComponent from "@/components/modals/regular-modal/page";
import { executeToast } from "@/components/toast/toast.component";
import {
  SeasonOneModel,
  ShowOneModel,
} from "@/models/entities/show/show.model";
import { customAxiosClient } from "@/services/axios.service";
import axios from "axios";
import { getCookie } from "cookies-next";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { useForm } from "react-hook-form";
import { FaCheckCircle, FaTimesCircle, FaTrash } from "react-icons/fa";
import { FaPenToSquare } from "react-icons/fa6";

// ||||||||||||||||||||||||||||| ManageSeasonEditPage Component ||||||||||||||||||||||||||||||||||||

interface IManageSeasonEditPageProps {
  show: ShowOneModel;
  selectedSeason: SeasonOneModel;
}
interface IManageSeasonEditPageFormValues {
  title: string;
  description: string;
  number: string;
}

const ManageSeasonEditPage: FC<IManageSeasonEditPageProps> = ({
  show,
  selectedSeason,
}) => {
  // ||||||| Hooks |||||||
  const { register, handleSubmit, reset, watch } =
    useForm<IManageSeasonEditPageFormValues>();
  const [showModal, setShowModal] = useState<boolean>(false);

  // ||||||| Functions |||||||
  const initializeForms = () => {
    reset({
      title: selectedSeason.title,
      description: selectedSeason.description,
      number: selectedSeason.number.toString(),
    });
  };

  const handleDeleteSeason = async () => {
    let response = await customAxiosClient
      .delete(`/api/seasons/delete?id=${selectedSeason.id}`, {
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

  const onSubmitMember = async (data: IManageSeasonEditPageFormValues) => {
    let response = await customAxiosClient
      .post(`/api/seasons/update?id=${selectedSeason.id}`, data, {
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

  // ||||||| Effects |||||||
  useEffect(() => {
    initializeForms();
  }, []);

  // Return
  return (
    <>
      <section
        aria-label="season-create-container"
        className="flex flex-col gap-y-4"
      >
        <div aria-label="season-create-container-header">
          <div aria-label="season-create-container-header-left">
            <h3 className="text-lg font-semibold">Créer une saison</h3>
          </div>
        </div>
        <div aria-label="season-create-container-content">
          <form
            className="flex flex-col gap-y-4"
            onSubmit={handleSubmit(onSubmitMember)}
          >
            <div aria-label="title" className="form-group">
              <label htmlFor="title">
                Titre de la saison <b className="text-tw-error">*</b>
              </label>
              <input type="text" {...register("title", { required: true })} />
            </div>
            <div aria-label="number" className="form-group">
              <label htmlFor="number">
                Numéro de la saison <b className="text-tw-error">*</b>
              </label>
              <input type="text" {...register("number", { required: true })} />
            </div>
            <div aria-label="description" className="form-group">
              <label htmlFor="description">Description de la saison</label>
              <textarea
                {...register("description")}
                rows={4}
                cols={50}
                defaultValue={""}
              ></textarea>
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
                Supprimer la saison
              </button>
              <button
                className="btn text-tw-text-light bg-tw-success"
                type="submit"
              >
                <FaPenToSquare className="text-2xl" />
                Modifier la saison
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
            <h3 className="text-xl font-semibold">Supprimer la saison</h3>
            <FaTrash className="text-2xl" />
          </div>
          <div aria-label="modal-content" className="flex-1 flex flex-col">
            <p className="flex-1 text-sm">
              Souhaitez-vous vraiment supprimer cette saison ?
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
                onClick={() => handleDeleteSeason()}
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
export default ManageSeasonEditPage;
