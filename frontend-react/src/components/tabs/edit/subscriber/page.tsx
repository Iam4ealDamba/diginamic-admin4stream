"use client";

import { executeToast } from "@/components/toast/toast.component";
import {
  SubscriberOneModel,
  SubscriberUpdateModel,
} from "@/models/entities/subscriber/subscriber.model";
import { customAxiosClient } from "@/services/axios.service";
import axios from "axios";
import { getCookie } from "cookies-next";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect } from "react";
import { useForm, SubmitHandler } from "react-hook-form";
import { FaCheckCircle } from "react-icons/fa";

// ||||||||||||||||||||||||||||| TabsDetailsComponent Component ||||||||||||||||||||||||||||||||||||

interface ISubscriberTabsEditComponentProps {
  data: SubscriberOneModel;
}

type SubscriberFormDataType = {
  username: string;
  firstname: string;
  lastname: string;
  avatar: string;
  email: string;
};

type PasswordFormDataType = {
  oldPassword: string;
  newPassword: string;
  confirmPassword: string;
};

const SubscriberTabsEditComponent: FC<ISubscriberTabsEditComponentProps> = ({
  data,
}) => {
  // ||||||| Hooks |||||||
  const {
    register: registerSubscriber,
    setValue: setValueSubscriber,
    handleSubmit: handleSubmitSubscriber,
    formState: { errors },
  } = useForm<SubscriberFormDataType>();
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
    // Set form values for subscriber
    setValueSubscriber("username", data.username);
    setValueSubscriber("firstname", data.firstName);
    setValueSubscriber("lastname", data.lastName);
    setValueSubscriber("avatar", data.avatar);
    setValueSubscriber("email", data.email);

    // Set form values for password
    setValuePassword("oldPassword", "");
    setValuePassword("newPassword", "");
    setValuePassword("confirmPassword", "");
  };

  const onSubmitSubscriber: SubmitHandler<SubscriberFormDataType> = async (
    formData
  ) => {
    // Update subscriber
    const updatedSubscriber = new SubscriberUpdateModel(
      formData.username,
      formData.email,
      formData.firstname,
      formData.lastname,
      formData.avatar
    );
    const res = await customAxiosClient
      .put(`/api/subscribers/update?id=${data.id}`, updatedSubscriber.get(), {
        headers: { Authorization: `Bearer ${getCookie("JTS")}` },
      })
      .then((res) => res.data);
    if (res.code === 200) {
      executeToast("Membre modifié", "success");
      window.location.reload();
    } else {
      executeToast(res.data.message, "error");
    }
  };

  const onSubmitPassword: SubmitHandler<PasswordFormDataType> = async (
    formData
  ) => {
    if (formData.newPassword === formData.confirmPassword) {
      const query = {
        oldPassword: formData.oldPassword,
        password: formData.newPassword,
      };
      const res = await customAxiosClient
        .put(`/api/subscribers/update-password?id=${data.id}`, query, {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        })
        .then((res) => res.data);
      if (res.code === 200) {
        executeToast("Mot de passe modifié", "success");
        window.location.reload();
      } else {
        executeToast(res.data.message, "error");
      }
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
        <h4 className="font-semibold underline">Modifier un abonné</h4>
        <form
          className="flex flex-col gap-y-4"
          onSubmit={handleSubmitSubscriber(onSubmitSubscriber)}
        >
          <div aria-label="avatar" className="form-group">
            <label htmlFor="avatar">Avatar</label>
            <input type="text" {...registerSubscriber("avatar")} />
          </div>
          <div aria-label="username" className="form-group">
            <label htmlFor="username">Username</label>
            <input
              type="text"
              {...registerSubscriber("username", { required: true })}
            />
          </div>
          <div aria-label="firstname" className="form-group">
            <label htmlFor="firstname">FirstName</label>
            <input type="text" {...registerSubscriber("firstname")} />
          </div>
          <div aria-label="lastname" className="form-group">
            <label htmlFor="lastname">LastName</label>
            <input type="text" {...registerSubscriber("lastname")} />
          </div>
          <div aria-label="email" className="form-group">
            <label htmlFor="email">Email</label>
            <input
              type="email"
              {...registerSubscriber("email", { required: true })}
            />
          </div>
          <div aria-label="edit-button" className="flex justify-end mt-8">
            <button
              className="btn text-tw-text-light bg-tw-success"
              type="submit"
            >
              <FaCheckCircle className="text-2xl" />
              Editer l'abonné
            </button>
          </div>
        </form>
      </section>
      <div className="divider" />
      <section className="flex flex-col gap-y-10">
        <h4 className="font-semibold underline">Modifier le mot de passe</h4>
        <form
          action=""
          className="flex flex-col gap-y-4"
          onSubmit={handleSubmitPassword(onSubmitPassword)}
        >
          <div aria-label="old-password" className="form-group">
            <label htmlFor="old-password">
              Ancien mot de passe <b className="text-tw-error">*</b>
            </label>
            <input
              type="password"
              {...registerPassword("oldPassword", {
                required: true,
                minLength: 8,
                maxLength: 20,
              })}
            />
          </div>
          <div aria-label="new-password" className="form-group">
            <label htmlFor="new-password">
              Nouveau mot de passe <b className="text-tw-error">*</b>
            </label>
            <input
              type="password"
              {...registerPassword("newPassword", {
                required: true,
                minLength: 8,
                maxLength: 20,
              })}
            />
          </div>
          <div aria-label="confirm-password" className="form-group">
            <label htmlFor="confirm-password">
              Confirmer mot de passe <b className="text-tw-error">*</b>
            </label>
            <input
              type="password"
              {...registerPassword("confirmPassword", {
                required: true,
                minLength: 8,
                maxLength: 20,
              })}
            />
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
export default SubscriberTabsEditComponent;
