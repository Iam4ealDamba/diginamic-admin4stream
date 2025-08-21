"use client";

import RegularModalComponent from "@/components/modals/regular-modal/page";
import MemberTabsDetailsComponent from "@/components/tabs/details/member/page";
import TabsDetailsComponent from "@/components/tabs/details/page";
import MemberTabsEditComponent from "@/components/tabs/edit/member/page";
import MediaTabsEditComponent from "@/components/tabs/edit/page";
import { MemberOneModel } from "@/models/entities/member/member.model";
import { UserOneModel } from "@/models/entities/user/user.model";
import ResponseModel from "@/models/response/response.model";
import { customAxiosClient } from "@/services/axios.service";
import { useAppDispatch, useAppSelector } from "@/store/store";
import WrapperComponent from "@/wrapper/wrapper";
import axios from "axios";
import { getCookie } from "cookies-next";
import Link from "next/link";
import { useParams } from "next/navigation";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { FaChevronLeft, FaUser, FaTrash } from "react-icons/fa";

// ||||||||||||||||||||||||||||| MemberDetailsPage Component ||||||||||||||||||||||||||||||||||||

interface IMemberDetailsPageProps {}

const MemberDetailsPage: FC<IMemberDetailsPageProps> = ({}) => {
  // ||||||| Variables |||||||
  const title = "Détails du Membre";

  // ||||||| Reducer |||||||
  const currentSlice = useAppSelector((state) => state.current);

  // ||||||| Hooks |||||||
  const params = useParams();
  const [isLoading, setIsLoading] = useState<boolean>(true);
  const [hideDeleteButton, setHideDeleteButton] = useState<boolean>(true);
  const [showModal, setShowModal] = useState<boolean>(false);
  const [member, setMember] = useState<MemberOneModel>();
  const [tabsContent, setTabsContent] = useState<{
    details: boolean;
    edit: boolean;
  }>({
    details: true,
    edit: false,
  });

  // ||||||| Functions |||||||
  const fetchMember = async () => {
    if (params.id) {
      let results = await customAxiosClient
        .get(`/api/members/one/${params.id}`, {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        })
        .then((res) => res.data as ResponseModel<MemberOneModel>);
      if (results.code === 200) {
        setMember(results.data);
      }

      setIsLoading(false);
    }
  };
  const deleteMember = async () => {
    if (params.id) {
      let results = await customAxiosClient
        .delete(`/api/members/delete?id=${params.id}`, {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        })
        .then((res) => res.data);
      if (results.code === 200) {
        window.location.href = "/members";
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
    fetchMember();
  }, []);
  useEffect(() => {
    let memberId: number = parseInt(params.id as string);
    if (currentSlice.user.id) {
      if (currentSlice.user.id !== (memberId as number)) {
        setHideDeleteButton(false);
      }
    }
  }, [currentSlice.user.id]);

  // Return
  return (
    <WrapperComponent>
      {isLoading ? (
        <div>Chargement...</div>
      ) : (
        <>
          <section
            aria-label="member-details-page"
            className="flex flex-col gap-y-8"
          >
            <section
              aria-label="title"
              className="flex items-end justify-between"
            >
              <div aria-label="left" className="flex flex-col gap-y-4">
                <div aria-label="go-back" className="flex">
                  <Link href="/members" className="flex items-center gap-x-2">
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
                    <FaUser className="text-2xl" />
                  </div>
                  <h1>{title}</h1>
                </div>
              </div>
              <div aria-label="right" className="space-x-4">
                <button
                  className="btn text-tw-text-light bg-tw-error"
                  onClick={() => setShowModal(true)}
                  hidden={hideDeleteButton == true}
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
                Détails du membre
              </button>
              <button
                className={`text-sm font-semibold ${
                  tabsContent.edit ? "" : "text-tw-text-dark/50"
                }`}
                onClick={() => changeTab("edit")}
              >
                Editer le membre
              </button>
            </section>
          </section>
          <section className="mt-6">
            {tabsContent.details ? (
              <MemberTabsDetailsComponent data={member as MemberOneModel} />
            ) : (
              <MemberTabsEditComponent member={member as MemberOneModel} />
            )}
          </section>
          <RegularModalComponent showModal={showModal}>
            <section className="h-full flex flex-col gap-y-4">
              <div
                aria-label="modal-title"
                className="flex items-center justify-between pb-2 border-b-2 border-b-black/20"
              >
                <h3 className="text-xl font-semibold">Supprimer membre</h3>
                <FaTrash className="text-2xl" />
              </div>
              <div aria-label="modal-content" className="flex-1 flex flex-col">
                <p className="flex-1 text-sm">
                  Êtes-vous sûr de vouloir supprimer ce membre ?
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
                    onClick={() => deleteMember()}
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
export default MemberDetailsPage;
