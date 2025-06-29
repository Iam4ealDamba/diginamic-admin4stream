"use client";

import { executeToast } from "@/components/toast/toast.component";
import {
  MemberOneModel,
  MemberUpdateModel,
} from "@/models/entities/member/member.model";
import { MovieOneModel } from "@/models/movie/movie.model";
import axios from "axios";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect } from "react";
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
    setValueMember("role", member.role);

    // Set form values for password
    setValuePassword("oldPassword", "");
    setValuePassword("newPassword", "");
    setValuePassword("confirmPassword", "");
  };

  const onSubmitMember: SubmitHandler<MemberFormDataType> = async (data) => {
    // Update member
    const updatedMember = new MemberUpdateModel(
      data.username,
      data.firstname,
      data.lastname,
      data.email,
      data.role
    );

    const res = await axios
      .put(`/api/members/update?id=${member.id}`, updatedMember.get())
      .then((res) => res.data);
    if (res.code === 200) {
      executeToast("Membre modifié", "success");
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
        <h4 className="font-semibold underline">Modifier un membre</h4>
        <form
          className="flex flex-col gap-y-4"
          onSubmit={handleSubmitMember(onSubmitMember)}
        >
          <div aria-label="username" className="form-group">
            <label htmlFor="username">Username</label>
            <input
              type="text"
              {...registerMember("username", { required: true })}
            />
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
            <input
              type="email"
              {...registerMember("email", { required: true })}
            />
          </div>
          <div aria-label="role" className="form-group">
            <label htmlFor="role">Role</label>
            <select
              className="py-2 px-4 border-2 rounded-lg border-black/20 bg-white"
              {...registerMember("role", { required: true })}
            >
              <option value="ADMIN">Admin</option>
              <option value="MEMBER">Membre</option>
            </select>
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
