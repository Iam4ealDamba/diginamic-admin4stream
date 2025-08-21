"use client";

import RegularModalComponent from "@/components/modals/regular-modal/page";
import SubscriberTabsDetailsComponent from "@/components/tabs/details/subscriber/page";
import SubscriberTabsEditComponent from "@/components/tabs/edit/subscriber/page";
import { SubscriberOneModel } from "@/models/entities/subscriber/subscriber.model";
import ResponseModel from "@/models/response/response.model";
import { customAxiosClient } from "@/services/axios.service";
import WrapperComponent from "@/wrapper/wrapper";
import axios from "axios";
import { getCookie } from "cookies-next";
import Link from "next/link";
import { useParams } from "next/navigation";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { FaChevronLeft, FaUser, FaTrash, FaAddressBook } from "react-icons/fa";

// ||||||||||||||||||||||||||||| SubscriberDetailsPage Component ||||||||||||||||||||||||||||||||||||

interface ISubscriberDetailsPageProps {}

const SubscriberDetailsPage: FC<ISubscriberDetailsPageProps> = ({}) => {
  // ||||||| Variables |||||||
  const title = "Détails de l'abonné";

  // ||||||| States |||||||
  const params = useParams();
  const [isLoading, setIsLoading] = useState<boolean>(true);
  const [showModal, setShowModal] = useState<boolean>(false);
  const [subscriber, setSubscriber] = useState<SubscriberOneModel>();
  const [tabsContent, setTabsContent] = useState<{
    details: boolean;
    edit: boolean;
  }>({
    details: true,
    edit: false,
  });

  // ||||||| Functions |||||||
  const fetchSubscriber = async () => {
    if (params.id) {
      let results = await customAxiosClient
        .get(`/api/subscribers/one/${params.id}`, {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        })
        .then((res) => res.data as ResponseModel<SubscriberOneModel>);
      if (results.code === 200) {
        setSubscriber(results.data);
      }

      setIsLoading(false);
    }
  };
  const deleteSubscriber = async () => {
    if (params.id) {
      let results = await customAxiosClient
        .delete(`/api/subscribers/delete?id=${params.id}`, {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        })
        .then((res) => res.data);
      if (results.code === 200) {
        window.location.href = "/subscribers";
      } else {
        console.log(results.data.message);
      }
    }
  };
  const changeTab = (tabName: string) => {
    switch (tabName) {
      case "details":
        setTabsContent({
          details: true,
          edit: false,
        });
        break;
      case "edit":
        setTabsContent({
          details: false,
          edit: true,
        });
        break;
    }
  };

  // ||||||| Effects |||||||
  useEffect(() => {
    fetchSubscriber();
  }, []);

  // Return
  return (
    <WrapperComponent>
      {isLoading ? (
        <div>Chargement...</div>
      ) : (
        <>
          <section
            aria-label="subscriber-details-page"
            className="flex flex-col gap-y-8"
          >
            <section
              aria-label="title"
              className="flex items-end justify-between"
            >
              <div aria-label="left" className="flex flex-col gap-y-4">
                <div aria-label="go-back" className="flex">
                  <Link
                    href="/subscribers"
                    className="flex items-center gap-x-2"
                  >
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
                    <FaAddressBook className="text-2xl" />
                  </div>
                  <h1>{title}</h1>
                </div>
              </div>
              <div aria-label="right" className="space-x-4">
                <button
                  className="btn text-tw-text-light bg-tw-error"
                  onClick={() => setShowModal(true)}
                >
                  <FaTrash className="text-2xl" />
                  Supprimer
                </button>
              </div>
            </section>
            <section
              aria-label="tabs"
              className="flex items-center mt-4 gap-x-6 w-full h-12 border-b-2 border-tw-text-dark/30"
            >
              <button
                className={`text-sm font-semibold ${
                  tabsContent.details ? "" : "text-tw-text-dark/50"
                }`}
                onClick={() => changeTab("details")}
              >
                Détails de l'abonné
              </button>
              <button
                className={`text-sm font-semibold ${
                  tabsContent.edit ? "" : "text-tw-text-dark/50"
                }`}
                onClick={() => changeTab("edit")}
              >
                Editer l'abonné
              </button>
            </section>
          </section>
          <section className="mt-6">
            {tabsContent.details ? (
              <SubscriberTabsDetailsComponent
                data={subscriber as SubscriberOneModel}
              />
            ) : (
              <SubscriberTabsEditComponent
                data={subscriber as SubscriberOneModel}
              />
            )}
          </section>
          <RegularModalComponent showModal={showModal}>
            <section className="h-full flex flex-col gap-y-4">
              <div
                aria-label="modal-title"
                className="flex items-center justify-between pb-2 border-b-2 border-b-black/20"
              >
                <h3 className="text-xl font-semibold">Supprimer l'abonné</h3>
                <FaTrash className="text-2xl" />
              </div>
              <div aria-label="modal-content" className="flex-1 flex flex-col">
                <p className="flex-1 text-sm">
                  Êtes-vous sûr de vouloir supprimer cet abonné ?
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
                    onClick={() => deleteSubscriber()}
                  >
                    Supprimer
                  </button>
                </div>
              </div>
            </section>
          </RegularModalComponent>
        </>
      )}
    </WrapperComponent>
  );
};
export default SubscriberDetailsPage;
