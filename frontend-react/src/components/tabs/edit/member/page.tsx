"use client";

import { MemberOneModel } from "@/models/member/member.model";
import { MovieOneModel } from "@/models/movie/movie.model";
import axios from "axios";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, use, useEffect, useRef, useState } from "react";
import { useForm, SubmitHandler } from "react-hook-form";
import { FaCheckCircle } from "react-icons/fa";

// ||||||||||||||||||||||||||||| TabsDetailsComponent Component ||||||||||||||||||||||||||||||||||||

interface IMemberTabsEditComponentProps {
  member: MemberOneModel;
}

type MemberFormDataType = {
  username: string;
  firstname: string;
  lastname: string;
  email: string;
  role: string;
};

type PasswordFormDataType = {
  oldPassword: string;
  newPassword: string;
  confirmPassword: string;
};

const MemberTabsEditComponent: FC<IMemberTabsEditComponentProps> = ({
  member,
}) => {
  // ||||||| Hooks |||||||
  const {
    register: registerMember,
    setValue: setValueMember,
    handleSubmit: handleSubmitMember,
    watch: watchMember,
    formState: { errors },
  } = useForm<MemberFormDataType>();
  const {
    register: registerPassword,
    setValue: setValuePassword,
    handleSubmit: handleSubmitPassword,
    watch: watchPassword,
    formState: { errors: errorsPassword },
  } = useForm<PasswordFormDataType>();

  // ||||||| Functions |||||||
  /**
   * Initialize form
   */
  const initializeForms = () => {
    // Set form values for member
    setValueMember("username", member.username);
    setValueMember("firstname", member.firstName);
    setValueMember("lastname", member.lastName);
    setValueMember("email", member.email);

    // Set form values for password
    setValuePassword("oldPassword", "");
    setValuePassword("newPassword", "");
    setValuePassword("confirmPassword", "");
  };

  const onSubmit: SubmitHandler<MemberFormDataType> = async (data) => {
    // if (member.id) {
    //   const genresToUpdate = allGenresList.filter((genre) =>
    //     genresFromMovie.includes(genre.name)
    //   );
    //   const response = await axios
    //     .put(`/api/movies/update?id=${member.id}`, {
    //       username: data.username,
    //       firstname: data.firstname,
    //       image: data.image,
    //       year: data.year,
    //       duration: data.duration,
    //       rating: data.rating,
    //       relatedGenres: genresToUpdate,
    //     })
    //     .then((res) => res.data);
    //   if (response.code === 200) {
    //     window.location.reload();
    //   } else {
    //     console.log(response.data.message);
    //   }
    // }
  };

  // ||||||| Effects |||||||
  useEffect(() => {
    initializeForms();
  }, []);

  // ||||||| Return |||||||
  return (
    <section aria-label="edit-tab" className="flex flex-col gap-y-6">
      <section className="flex flex-col gap-y-10">
        <h4 className="font-semibold underline">Modifier un membre</h4>
        <form
          className="flex flex-col gap-y-4"
          // onSubmit={handleSubmit(onSubmit)}
        >
          <div aria-label="username" className="form-group">
            <label htmlFor="username">Username</label>
            <input type="text" {...registerMember("username")} />
          </div>
          <div aria-label="firstname" className="form-group">
            <label htmlFor="firstname">FirstName</label>
            <input type="text" {...registerMember("firstname")} />
          </div>
          <div aria-label="lastname" className="form-group">
            <label htmlFor="lastname">LastName</label>
            <input type="text" {...registerMember("lastname")} />
          </div>
          <div aria-label="email" className="form-group">
            <label htmlFor="email">Email</label>
            <input type="text" {...registerMember("email")} />
          </div>
          <div aria-label="edit-button" className="flex justify-end mt-8">
            <button
              className="btn text-tw-text-light bg-tw-success"
              type="submit"
            >
              <FaCheckCircle className="text-2xl" />
              Editer le membre
            </button>
          </div>
        </form>
      </section>
      <div className="divider" />
      <section className="flex flex-col gap-y-10">
        <h4 className="font-semibold underline">Modifier le mot de passe</h4>
        <form action="" className="flex flex-col gap-y-4">
          <div aria-label="old-password" className="form-group">
            <label htmlFor="old-password">Ancien mot de passe</label>
            <input type="password" {...registerPassword("oldPassword")} />
          </div>
          <div aria-label="new-password" className="form-group">
            <label htmlFor="new-password">Nouveau mot de passe</label>
            <input type="password" {...registerPassword("newPassword")} />
          </div>
          <div aria-label="confirm-password" className="form-group">
            <label htmlFor="confirm-password">Confirmer le mot de passe</label>
            <input type="password" {...registerPassword("confirmPassword")} />
          </div>
          <div aria-label="edit-button" className="flex justify-end mt-8">
            <button
              className="btn text-tw-text-light bg-tw-success"
              type="submit"
            >
              <FaCheckCircle className="text-2xl" />
              Editer le mot de passe
            </button>
          </div>
        </form>
      </section>
    </section>
  );
};
export default MemberTabsEditComponent;
