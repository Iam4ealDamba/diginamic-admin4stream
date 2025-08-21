"use client";

import { executeToast } from "@/components/toast/toast.component";
import { ShowOneModel } from "@/models/entities/show/show.model";
import { customAxiosClient } from "@/services/axios.service";
import axios from "axios";
import { getCookie } from "cookies-next";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import { useForm } from "react-hook-form";
import { FaCheckCircle } from "react-icons/fa";

// ||||||||||||||||||||||||||||| ManageSeasonCreatePage Component ||||||||||||||||||||||||||||||||||||

interface IManageSeasonCreatePageProps {
  show: ShowOneModel;
  defaultSeasonNumber: number;
}
interface IManageSeasonCreatePageFormValues {
  title: string;
  description: string;
  number: string;
}

const ManageSeasonCreatePage: FC<IManageSeasonCreatePageProps> = ({
  show,
  defaultSeasonNumber,
}) => {
  // ||||||| Hooks |||||||
  const { register, handleSubmit, reset, watch } =
    useForm<IManageSeasonCreatePageFormValues>();

  // ||||||| Functions |||||||
  const onSubmitMember = async (data: IManageSeasonCreatePageFormValues) => {
    const newSeason = { ...data, show: show };

    let response = await customAxiosClient
      .post(`/api/seasons/create`, newSeason, {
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
            <input
              type="text"
              {...register("number", { required: true })}
              defaultValue={defaultSeasonNumber}
            />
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

          <div aria-label="edit-button" className="flex justify-end mt-8">
            <button
              className="btn text-tw-text-light bg-tw-success"
              type="submit"
            >
              <FaCheckCircle className="text-2xl" />
              Créer la saison
            </button>
          </div>
        </form>
      </div>
    </section>
  );
};
export default ManageSeasonCreatePage;
