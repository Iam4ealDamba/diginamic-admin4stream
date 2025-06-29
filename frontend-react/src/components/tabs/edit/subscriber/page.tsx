"use client";

import { executeToast } from "@/components/toast/toast.component";
import { SubscriberOneModel } from "@/models/entities/subscriber/subscriber.model";
import { MovieOneModel } from "@/models/movie/movie.model";
import axios from "axios";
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
  email: string;
  role: string;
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
    watch: watchSubscriber,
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
    setValueSubscriber("email", data.email);
    setValueSubscriber("role", data.role);

    // Set form values for password
    setValuePassword("oldPassword", "");
    setValuePassword("newPassword", "");
    setValuePassword("confirmPassword", "");
  };

  const onSubmitSubscriber: SubmitHandler<SubscriberFormDataType> = async (
    data
  ) => {
    // // Update subscriber
    // const updatedSubscriber = new SubscriberUpdateModel(
    //   data.username,
    //   data.firstname,
    //   data.lastname,
    //   data.email,
    //   data.role
    // );
    // const res = await axios
    //   .put(
    //     `/api/subscribers/update?id=${subscriber.id}`,
    //     updatedSubscriber.get()
    //   )
    //   .then((res) => res.data);
    // if (res.code === 200) {
    //   executeToast("Membre modifié", "success");
    //   window.location.reload();
    // } else {
    //   executeToast(res.data.message, "error");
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
        <h4 className="font-semibold underline">Modifier un abonné</h4>
        <form
          className="flex flex-col gap-y-4"
          onSubmit={handleSubmitSubscriber(onSubmitSubscriber)}
        >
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
export default SubscriberTabsEditComponent;
