"use client";

import TableLoaderComponent from "@/components/loader/table-loader/page";
import RegularModalComponent from "@/components/modals/regular-modal/page";
import TableDefaultComponent from "@/components/tables/default/page";
import { executeToast } from "@/components/toast/toast.component";
import { GenreOneModel } from "@/models/entities/genre/genre.model";
import ResponseModel from "@/models/response/response.model";
import { customAxiosClient } from "@/services/axios.service";
import WrapperComponent from "@/wrapper/wrapper";
import axios from "axios";
import { getCookie } from "cookies-next";
import Link from "next/link";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useRef, useState } from "react";
import { set } from "react-hook-form";
import { FaTags, FaTrash, FaUsers } from "react-icons/fa";
import { HiOutlinePlusCircle } from "react-icons/hi";

// ||||||||||||||||||||||||||||| GenresPage Component ||||||||||||||||||||||||||||||||||||

interface IGenresPageProps {}

const GenresPage: FC<IGenresPageProps> = ({}) => {
  // ||||||| Variables |||||||
  const title = "Tous les genres";

  // |||||| Hooks |||||||
  const [genres, setGenres] = useState<GenreOneModel[]>([]);
  const [selectedGenres, setSelectedGenres] = useState<number[]>([]);
  const [query, setQuery] = useState<string>("");
  const [limit, setLimit] = useState<number>(10);
  const [currentPage, setCurrentPage] = useState<number>(1);
  const [pageCount, setPageCount] = useState<number>(0);
  const [isFetching, setIsFetching] = useState<boolean>(true);
  const [showModal, setShowModal] = useState<boolean>(false);

  const selectAllRef = useRef<HTMLInputElement>(null);

  // ||||||| Functions ||||||
  const fetchGenres = async () => {
    let results = await customAxiosClient
      .post(
        "/api/genres/search",
        {
          query: query,
          limit: limit,
          offset: (currentPage - 1) * limit,
        },
        {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        }
      )
      .then((res) => res.data);

    if (results.code === 200) {
      setGenres(results.data.hits);
      setPageCount(results.data.nbPages);
    } else {
      setGenres([] as GenreOneModel[]);
      setPageCount(0);
    }

    setIsFetching(false);
  };
  const deleteGenres = async () => {
    console.log(selectedGenres);
    if (selectedGenres.length > 0) {
      for (let id in selectedGenres) {
        let response = await customAxiosClient
          .delete(`/api/genres/delete?id=${selectedGenres[id]}`, {
            headers: { Authorization: `Bearer ${getCookie("JTS")}` },
          })
          .then((res) => res.data);

        if (response.code !== 200) {
          executeToast("error", response.message);
        } else {
          executeToast("success", response.message);
        }
      }
      setSelectedGenres([]);
      location.reload();
    }
  };
  const selectAll = () => {
    if (selectedGenres.length === genres?.length) {
      setSelectedGenres([]);
    } else {
      setSelectedGenres(genres?.map((genre) => genre.id) || []);
    }
  };
  const handlePageChange = (event: { selected: number }) => {
    setCurrentPage(event.selected + 1);
    setIsFetching(true);
    setSelectedGenres([]);

    if (selectAllRef.current) {
      selectAllRef.current.checked = false;
    }
  };

  // ||||||| UseEffects |||||||
  useEffect(() => {
    fetchGenres();
  }, [isFetching]);

  // Return
  return (
    <WrapperComponent>
      <section aria-label="genres-page" className="flex flex-col gap-y-8">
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
                <FaTags className="text-2xl" />
              </div>
              <h1>{title}</h1>
            </div>
          </div>
          <div aria-label="right" className="space-x-4">
            <button
              className="btn text-tw-text-light bg-tw-error"
              hidden={!selectedGenres.length}
              onClick={() => setShowModal(true)}
            >
              <FaTrash className="text-2xl" />
              Tout supprimer
            </button>
            <Link className="btn text-tw-text-light" href="/genres/add">
              <HiOutlinePlusCircle className="text-2xl" />
              Ajouter un genre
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
                  <th>Nom du genre</th>
                </tr>
              </thead>
              <tbody>
                {genres?.map((genre) => (
                  <tr key={genre.id}>
                    <td>
                      <input
                        type="checkbox"
                        value={genre.id}
                        checked={selectedGenres.includes(genre.id)}
                        onChange={(e) => {
                          if (e.target.checked) {
                            setSelectedGenres((prev) => [...prev, genre.id]);
                          } else {
                            setSelectedGenres((prev) =>
                              prev.filter((id) => id !== genre.id)
                            );
                          }
                        }}
                      />
                    </td>
                    <td>{genre.id}</td>
                    <td>
                      <Link
                        href={`/genres/${genre.id}`}
                        className="max-w-[300px] truncate cursor-pointer font-semibold underline hover:text-tw-primary"
                        title={genre.name}
                      >
                        {genre.name}
                      </Link>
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
            <h3 className="text-xl font-semibold">Supprimer genres</h3>
            <FaTrash className="text-2xl" />
          </div>
          <div aria-label="modal-content" className="flex-1 flex flex-col">
            <p className="flex-1 text-sm">
              Êtes-vous sûr de vouloir supprimer ces genres ?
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
                onClick={() => deleteGenres()}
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
export default GenresPage;
