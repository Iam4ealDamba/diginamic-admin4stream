"use client";

import { executeToast } from "@/components/toast/toast.component";
import { GenreOneModel } from "@/models/entities/genre/genre.model";
import { MovieOneModel } from "@/models/movie/movie.model";
import { customAxiosClient } from "@/services/axios.service";
import axios from "axios";
import { getCookie } from "cookies-next";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect } from "react";
import { useForm, SubmitHandler } from "react-hook-form";
import { FaCheckCircle } from "react-icons/fa";

// ||||||||||||||||||||||||||||| TabsDetailsComponent Component ||||||||||||||||||||||||||||||||||||

interface IGenreTabsEditComponentProps {
  data: GenreOneModel;
}

type GenreFormDataType = {
  name: string;
};

const GenreTabsEditComponent: FC<IGenreTabsEditComponentProps> = ({ data }) => {
  // ||||||| Hooks |||||||
  const {
    register: registerGenre,
    setValue: setValueGenre,
    handleSubmit: handleSubmitGenre,
    watch: watchGenre,
    formState: { errors },
  } = useForm<GenreFormDataType>();

  // ||||||| Functions |||||||
  /**
   * Initialize form
   */
  const initializeForms = () => {
    // Set form values for genre
    setValueGenre("name", data.name);
  };

  const onSubmitGenre: SubmitHandler<GenreFormDataType> = async (formData) => {
    // Update genre
    const res = await customAxiosClient
      .put(`/api/genres/update?id=${data.id}`, formData, {
        headers: { Authorization: `Bearer ${getCookie("JTS")}` },
      })
      .then((res) => res.data);
    if (res.code === 200) {
      executeToast("Genre modifié", "success");
      window.location.reload();
    } else {
      executeToast(res.data.message, "error");
    }
  };

  // ||||||| Effects |||||||
  useEffect(() => {
    initializeForms();
  }, []);

  // ||||||| Return |||||||
  return (
    <section aria-label="edit-tab" className="flex flex-col gap-y-6">
      <section className="flex flex-col gap-y-10">
        <h4 className="font-semibold underline">Modifier un genre</h4>
        <form
          className="flex flex-col gap-y-4"
          onSubmit={handleSubmitGenre(onSubmitGenre)}
        >
          <div aria-label="name" className="form-group">
            <label htmlFor="name">Id du genre</label>
            <input
              type="text"
              className="input w-full"
              value={data.id}
              readOnly
              disabled
            />
          </div>
          <div aria-label="firstname" className="form-group">
            <label htmlFor="firstname">Nom du genre</label>
            <input
              type="text"
              {...registerGenre("name", {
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
              Editer le genre
            </button>
          </div>
        </form>
      </section>
    </section>
  );
};
export default GenreTabsEditComponent;
