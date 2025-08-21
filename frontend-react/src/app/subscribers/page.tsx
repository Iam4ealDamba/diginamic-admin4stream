"use client";

import RegularModalComponent from "@/components/modals/regular-modal/page";
import TableDefaultComponent from "@/components/tables/default/page";
import { MeiliResponseSubscribersModel } from "@/models/meili/meili.model";
import { SubscriberOneModel } from "@/models/entities/subscriber/subscriber.model";
import ResponseModel from "@/models/response/response.model";
import WrapperComponent from "@/wrapper/wrapper";
import axios from "axios";
import Link from "next/link";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useRef, useState } from "react";
import { FaAddressCard, FaFilm, FaTrash } from "react-icons/fa";
import { HiOutlinePlusCircle } from "react-icons/hi";
import TableLoaderComponent from "@/components/loader/table-loader/page";
import { customAxiosClient } from "@/services/axios.service";
import { getCookie } from "cookies-next";

// ||||||||||||||||||||||||||||| SubscriberPage Component ||||||||||||||||||||||||||||||||||||

interface ISubscriberPageProps {}

const SubscriberPage: FC<ISubscriberPageProps> = ({}) => {
  // Variables
  const title = "Tout les abonnés";

  // ||||||| States |||||||
  const [subscriber, setSubscribers] = useState<SubscriberOneModel[]>();
  const [selectedSubscribers, setSelectedSubscribers] = useState<number[]>([]);
  const [query, setQuery] = useState<string>("");
  const [roleToFilter, setRoleToFilter] = useState<string>("");
  const [limit, setLimit] = useState<number>(10);
  const [currentPage, setCurrentPage] = useState<number>(1);
  const [pageCount, setPageCount] = useState<number>(0);
  const [isFetching, setIsFetching] = useState<boolean>(true);
  const [showModal, setShowModal] = useState<boolean>(false);

  const selectAllRef = useRef<HTMLInputElement>(null);

  // ||||||| Functions |||||||
  const fetchSubscribers = async () => {
    let results = await customAxiosClient
      .post(
        "/api/subscribers/search",
        {
          query: query,
          roleToFilter: roleToFilter,
          limit: limit,
          offset: (currentPage - 1) * limit,
        },
        {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        }
      )
      .then(
        (res) => res.data as ResponseModel<MeiliResponseSubscribersModel<any>>
      );

    if (results.code === 200) {
      setSubscribers(results.data.hits);
      setPageCount(Math.ceil(results.data.total / limit));
    } else {
      setSubscribers([]);
      setPageCount(0);
    }

    setIsFetching(false);
  };
  const deleteSubscribers = async () => {
    if (selectedSubscribers.length > 0) {
      for (let item in selectedSubscribers) {
        await customAxiosClient
          .delete(`/api/subscribers/delete?id=${selectedSubscribers[item]}`, {
            headers: { Authorization: `Bearer ${getCookie("JTS")}` },
          })
          .then((res) => res.data);
      }
      setSelectedSubscribers([]);
      location.reload();
    }
  };
  const selectAll = () => {
    if (selectedSubscribers.length === subscriber?.length) {
      setSelectedSubscribers([]);
    } else {
      setSelectedSubscribers(
        subscriber?.map((subbscriber) => subbscriber.id) || []
      );
    }
  };
  const handlePageChange = (event: { selected: number }) => {
    setCurrentPage(event.selected + 1);
    setIsFetching(true);
    setSelectedSubscribers([]);

    if (selectAllRef.current) {
      selectAllRef.current.checked = false;
    }
  };

  // ||||||| UseEffects |||||||
  useEffect(() => {
    fetchSubscribers();
  }, [isFetching]);

  // Return
  return (
    <WrapperComponent>
      <section aria-label="subscriber-page" className="flex flex-col gap-y-8">
        <section
          aria-label="title"
          className="flex items-center justify-between"
        >
          <div
            aria-label="left"
            className="flex items-center justify-between gap-x-2"
          >
            <div
              aria-label="text"
              className="flex items-center justify-between gap-x-2"
            >
              <div
                aria-label="icon"
                className="flex items-center justify-center h-10 w-10 rounded-full bg-tw-secondary text-tw-text-light"
              >
                <FaAddressCard className="text-2xl" />
              </div>
              <h1>{title}</h1>
            </div>
          </div>
          <div aria-label="right" className="space-x-4">
            <button
              className="btn text-tw-text-light bg-tw-error"
              hidden={!selectedSubscribers.length}
              onClick={() => setShowModal(true)}
            >
              <FaTrash className="text-2xl" />
              Tout supprimer
            </button>
            <Link className="btn text-tw-text-light" href="/subscribers/add">
              <HiOutlinePlusCircle className="text-2xl" />
              Ajouter un abonné
            </Link>
          </div>
        </section>
        <TableDefaultComponent
          pageCount={pageCount}
          handlePageChange={handlePageChange}
        >
          {isFetching ? (
            <TableLoaderComponent></TableLoaderComponent>
          ) : (
            <table className="table table-sm">
              <thead>
                <tr>
                  <th>
                    <input
                      type="checkbox"
                      id=""
                      onClick={selectAll}
                      ref={selectAllRef}
                    />
                  </th>
                  <th>Id</th>
                  <th>Username</th>
                  <th>Prénom</th>
                  <th>Nom</th>
                  <th>Email</th>
                </tr>
              </thead>
              <tbody>
                {subscriber?.map((subscriber) => (
                  <tr key={subscriber.id}>
                    <td>
                      <input
                        type="checkbox"
                        value={subscriber.id}
                        checked={selectedSubscribers.includes(subscriber.id)}
                        onChange={(e) => {
                          if (e.target.checked) {
                            setSelectedSubscribers((prev) => [
                              ...prev,
                              subscriber.id,
                            ]);
                          } else {
                            setSelectedSubscribers((prev) =>
                              prev.filter((id) => id !== subscriber.id)
                            );
                          }
                        }}
                      />
                    </td>
                    <td>{subscriber.id}</td>
                    <td>
                      <Link
                        href={`/subscribers/${subscriber.id}`}
                        className="max-w-[300px] truncate cursor-pointer font-semibold underline hover:text-tw-primary"
                        title={subscriber.username}
                      >
                        {subscriber.username}
                      </Link>
                    </td>
                    <td>
                      <p className="max-w-[300px] truncate">
                        {subscriber.firstName}
                      </p>
                    </td>
                    <td>
                      <p className="max-w-[300px] truncate">
                        {subscriber.lastName}
                      </p>
                    </td>
                    <td>
                      <p className="max-w-[300px] truncate">
                        {subscriber.email}
                      </p>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          )}
        </TableDefaultComponent>
      </section>
      <RegularModalComponent showModal={showModal}>
        <section className="h-full flex flex-col gap-y-4">
          <div
            aria-label="modal-title"
            className="flex items-center justify-between pb-2 border-b-2 border-b-black/20"
          >
            <h3 className="text-xl font-semibold">Supprimer abonées</h3>
            <FaTrash className="text-2xl" />
          </div>
          <div aria-label="modal-content" className="flex-1 flex flex-col">
            <p className="flex-1 text-sm">
              Êtes-vous sûr de vouloir supprimer ces abonées ?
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
                onClick={() => deleteSubscribers()}
              >
                Supprimer
              </button>
            </div>
          </div>
        </section>
      </RegularModalComponent>
    </WrapperComponent>
  );
};
export default SubscriberPage;
