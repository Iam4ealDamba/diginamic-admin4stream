"use client";

import RegularModalComponent from "@/components/modals/regular-modal/page";
import TableDefaultComponent from "@/components/tables/default/page";
import { MeiliResponseShowsModel } from "@/models/meili/meili.model";
import { ShowOneModel } from "@/models/entities/show/show.model";
import ResponseModel from "@/models/response/response.model";
import WrapperComponent from "@/wrapper/wrapper";
import axios from "axios";
import Link from "next/link";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useRef, useState } from "react";
import { FaAddressCard, FaFilm, FaTrash, FaTv } from "react-icons/fa";
import { HiOutlinePlusCircle } from "react-icons/hi";
import RatingComponent from "@/components/rating/page";
import TableLoaderComponent from "@/components/loader/table-loader/page";
import { customAxiosClient } from "@/services/axios.service";
import { getCookie } from "cookies-next";

// ||||||||||||||||||||||||||||| ShowsPage Component ||||||||||||||||||||||||||||||||||||

interface IShowsPageProps {}

const ShowsPage: FC<IShowsPageProps> = ({}) => {
  // Variables
  const title = "Tout les séries TV";

  // ||||||| States |||||||
  const [shows, setShows] = useState<ShowOneModel[]>();
  const [selectedShows, setSelectedShows] = useState<number[]>([]);
  const [query, setQuery] = useState<string>("");
  const [roleToFilter, setRoleToFilter] = useState<string>("");
  const [limit, setLimit] = useState<number>(10);
  const [currentPage, setCurrentPage] = useState<number>(1);
  const [pageCount, setPageCount] = useState<number>(0);
  const [isFetching, setIsFetching] = useState<boolean>(true);
  const [showModal, setShowModal] = useState<boolean>(false);

  const selectAllRef = useRef<HTMLInputElement>(null);

  // ||||||| Functions |||||||
  const fetchShows = async () => {
    let results = await customAxiosClient
      .post(
        "/api/shows/search",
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
      .then((res) => res.data as ResponseModel<MeiliResponseShowsModel<any>>);

    if (results.code === 200) {
      setShows(results.data.hits);
      setPageCount(Math.ceil(results.data.total / limit));
    } else {
      setShows([]);
      setPageCount(0);
    }

    setIsFetching(false);
  };
  const deleteShows = async () => {
    if (selectedShows.length > 0) {
      for (let item in selectedShows) {
        await customAxiosClient
          .delete(`/api/shows/delete?id=${selectedShows[item]}`, {
            headers: { Authorization: `Bearer ${getCookie("JTS")}` },
          })
          .then((res) => res.data);
      }
      setSelectedShows([]);
      location.reload();
    }
  };
  const selectAll = () => {
    if (selectedShows.length === shows?.length) {
      setSelectedShows([]);
    } else {
      setSelectedShows(shows?.map((show) => show.id) || []);
    }
  };
  const handlePageChange = (event: { selected: number }) => {
    setCurrentPage(event.selected + 1);
    setIsFetching(true);
    setSelectedShows([]);

    if (selectAllRef.current) {
      selectAllRef.current.checked = false;
    }
  };

  // ||||||| UseEffects |||||||
  useEffect(() => {
    fetchShows();
  }, [isFetching]);

  // Return
  return (
    <WrapperComponent>
      <section aria-label="shows-page" className="flex flex-col gap-y-8">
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
                <FaTv className="text-2xl" />
              </div>
              <h1>{title}</h1>
            </div>
          </div>
          <div aria-label="right" className="space-x-4">
            <button
              className="btn text-tw-text-light bg-tw-error"
              hidden={!selectedShows.length}
              onClick={() => setShowModal(true)}
            >
              <FaTrash className="text-2xl" />
              Tout supprimer
            </button>
            <Link className="btn text-tw-text-light" href="/shows/add">
              <HiOutlinePlusCircle className="text-2xl" />
              Ajouter une série TV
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
                  <th>Title</th>
                  <th>Description</th>
                  <th>Année Sortie</th>
                  <th>Durée en minutes</th>
                  <th>Notes</th>
                </tr>
              </thead>
              <tbody>
                {shows?.map((shows) => (
                  <tr key={shows.id}>
                    <td>
                      <input
                        type="checkbox"
                        value={shows.id}
                        checked={selectedShows.includes(shows.id)}
                        onChange={(e) => {
                          if (e.target.checked) {
                            setSelectedShows((prev) => [...prev, shows.id]);
                          } else {
                            setSelectedShows((prev) =>
                              prev.filter((id) => id !== shows.id)
                            );
                          }
                        }}
                      />
                    </td>
                    <td>{shows.id}</td>
                    <td>
                      <Link
                        href={`/shows/${shows.id}`}
                        className="max-w-[300px] truncate cursor-pointer font-semibold underline hover:text-tw-primary"
                        title={shows.title}
                      >
                        {shows.title}
                      </Link>
                    </td>
                    <td>
                      <p className="max-w-[300px] truncate">
                        {shows.description}
                      </p>
                    </td>
                    <td>
                      <p className="max-w-[300px] truncate">{shows.year}</p>
                    </td>
                    <td>
                      <p className="max-w-[300px] truncate">
                        {shows.duration + " minutes"}
                      </p>
                    </td>
                    <td>
                      <RatingComponent rating={Number(shows.rating)} />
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
                onClick={() => deleteShows()}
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
export default ShowsPage;
