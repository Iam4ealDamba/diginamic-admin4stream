"use client";

import RegularModalComponent from "@/components/modals/regular-modal/page";
import TabsDetailsComponent from "@/components/tabs/details/page";
import ShowTabsDetailsComponent from "@/components/tabs/details/show/page";
import MediaTabsEditComponent from "@/components/tabs/edit/page";
import ManageEpisodesComponent from "@/components/tabs/edit/show/manage-episode/page";
import ManageSeasonsComponent from "@/components/tabs/edit/show/manage-seasons/page";
import { ShowOneModel } from "@/models/entities/show/show.model";
import ResponseModel from "@/models/response/response.model";
import { customAxiosClient } from "@/services/axios.service";
import WrapperComponent from "@/wrapper/wrapper";
import axios from "axios";
import { getCookie } from "cookies-next";
import Link from "next/link";
import { useParams } from "next/navigation";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { FaChevronLeft, FaFilm, FaTrash } from "react-icons/fa";

// ||||||||||||||||||||||||||||| ShowDetailsPage Component ||||||||||||||||||||||||||||||||||||

interface IShowDetailsPageProps {}

const ShowDetailsPage: FC<IShowDetailsPageProps> = ({}) => {
  // ||||||| Variables |||||||
  const title = "Détails de la série TV";

  // ||||||| States |||||||
  const params = useParams();
  const [isLoading, setIsLoading] = useState<boolean>(true);
  const [showModal, setShowModal] = useState<boolean>(false);
  const [show, setShow] = useState<ShowOneModel>();
  const [tabsContent, setTabsContent] = useState<{
    details: boolean;
    edit: boolean;
    manageSeasons: boolean;
    manageEpisodes: boolean;
  }>({
    details: true,
    edit: false,
    manageSeasons: false,
    manageEpisodes: false,
  });

  // ||||||| Functions |||||||
  const fetchShow = async () => {
    if (params.id) {
      let results = await customAxiosClient
        .get(`/api/shows/one/${params.id}`, {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        })
        .then((res) => res.data as ResponseModel<ShowOneModel>);
      if (results.code === 200) {
        setShow(results.data);
      }

      setIsLoading(false);
    }
  };
  const deleteShow = async () => {
    if (params.id) {
      let results = await customAxiosClient
        .delete(`/api/shows/delete?id=${params.id}`, {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        })
        .then((res) => res.data);
      if (results.code === 200) {
        window.location.href = "/shows";
      } else {
        console.log(results.message);
      }
    }
  };
  const changeTab = (tabName: string) => {
    switch (tabName) {
      case "details":
        setTabsContent({
          details: true,
          edit: false,
          manageSeasons: false,
          manageEpisodes: false,
        });
        break;
      case "edit":
        setTabsContent({
          details: false,
          edit: true,
          manageSeasons: false,
          manageEpisodes: false,
        });
        break;
      case "manageSeasons":
        setTabsContent({
          details: false,
          edit: false,
          manageSeasons: true,
          manageEpisodes: false,
        });
        break;
      case "manageEpisodes":
        setTabsContent({
          details: false,
          edit: false,
          manageSeasons: false,
          manageEpisodes: true,
        });
        break;
    }
  };

  // ||||||| Effects |||||||
  useEffect(() => {
    fetchShow();
  }, []);

  // Return
  return (
    <WrapperComponent>
      {isLoading ? (
        <div>Chargement...</div>
      ) : (
        <>
          <RegularModalComponent showModal={showModal}>
            <section className="h-full flex flex-col gap-y-4">
              <div
                aria-label="modal-title"
                className="flex items-center justify-between pb-2 border-b-2 border-b-black/20"
              >
                <h3 className="text-xl font-semibold">Supprimer la série</h3>
                <FaTrash className="text-2xl" />
              </div>
              <div aria-label="modal-content" className="flex-1 flex flex-col">
                <p className="flex-1 text-sm">
                  Êtes-vous sûr de vouloir supprimer cette série ?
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
                    onClick={() => deleteShow()}
                  >
                    Supprimer
                  </button>
                </div>
              </div>
            </section>
          </RegularModalComponent>
          <section
            aria-label="show-details-page"
            className="flex flex-col gap-y-8"
          >
            <section
              aria-label="title"
              className="flex items-end justify-between"
            >
              <div aria-label="left" className="flex flex-col gap-y-4">
                <div aria-label="go-back" className="flex">
                  <Link href="/shows" className="flex items-center gap-x-2">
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
                    <FaFilm className="text-2xl" />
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
                  Supprimer la série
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
                Détails de la série TV
              </button>
              <button
                className={`text-sm font-semibold ${
                  tabsContent.edit ? "" : "text-tw-text-dark/50"
                }`}
                onClick={() => changeTab("edit")}
              >
                Editer la série TV
              </button>
              <button
                className={`text-sm font-semibold ${
                  tabsContent.manageSeasons ? "" : "text-tw-text-dark/50"
                }`}
                onClick={() => changeTab("manageSeasons")}
              >
                Gérer les saisons
              </button>
              <button
                className={`text-sm font-semibold ${
                  tabsContent.manageEpisodes ? "" : "text-tw-text-dark/50"
                }`}
                onClick={() => changeTab("manageEpisodes")}
              >
                Gérer les episodes
              </button>
            </section>
          </section>
          <section className="mt-6">
            {tabsContent.details && (
              <ShowTabsDetailsComponent data={show as ShowOneModel} />
            )}
            {tabsContent.edit && (
              <MediaTabsEditComponent media={show as ShowOneModel} />
            )}
            {tabsContent.manageSeasons && (
              <ManageSeasonsComponent show={show as ShowOneModel} />
            )}
            {tabsContent.manageEpisodes && (
              <ManageEpisodesComponent show={show as ShowOneModel} />
            )}
          </section>
        </>
      )}
    </WrapperComponent>
  );
};
export default ShowDetailsPage;
