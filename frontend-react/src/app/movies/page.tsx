"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useRef } from "react";
import { useState } from "react";

import { FaChevronLeft, FaChevronRight, FaFilm, FaTrash } from "react-icons/fa";
import WrapperComponent from "@/wrapper/wrapper";
import { MovieOneModel } from "@/models/movie/movie.model";
import Link from "next/link";
import { HiOutlinePlusCircle } from "react-icons/hi";
import ReactPaginate from "react-paginate";
import { customAxios } from "@/services/axios.service";
import ResponseModel from "@/models/response/response.model";
import { MeiliResponseModel } from "@/models/meili/meili.model";
import RegularModalComponent from "@/components/modals/regular-modal/page";
import axios from "axios";

// ||||||||||||||||||||||||||||| MoviesPage Component ||||||||||||||||||||||||||||||||||||

interface IMoviesPageProps {}

const MoviesPage: FC<IMoviesPageProps> = ({}) => {
  // ||||||| Variables |||||||
  const title = "Films";

  // ||||||| States |||||||
  const [movies, setMovies] = useState<MovieOneModel[]>();
  const [selectedMovies, setSelectedMovies] = useState<number[]>([]);
  const [query, setQuery] = useState<string>("");
  const [genreToFilter, setGenreToFilter] = useState<string>("");
  const [limit, setLimit] = useState<number>(10);
  const [currentPage, setCurrentPage] = useState<number>(1);
  const [pageCount, setPageCount] = useState<number>(0);
  const [isFetching, setIsFetching] = useState<boolean>(true);
  const [showModal, setShowModal] = useState<boolean>(false);

  const selectAllRef = useRef<HTMLInputElement>(null);

  // ||||||| Functions |||||||
  const fetchMovies = async () => {
    let results = await customAxios
      .post("/movies/search", {
        query: query,
        genreToFilter: genreToFilter,
        limit: limit,
        offset: (currentPage - 1) * limit,
      })
      .then((res) => res.data as ResponseModel<MeiliResponseModel<any>>);

    if (results.code === 200) {
      setMovies(results.data.hits);
      setPageCount(Math.ceil(results.data.total / limit));
    } else {
      setMovies([]);
      setPageCount(0);
    }

    setIsFetching(false);
  };
  const deleteMovies = async () => {
    if (selectedMovies.length > 0) {
      for (let item in selectedMovies) {
        await axios
          .delete(`/api/movies/delete?id=${selectedMovies[item]}`)
          .then((res) => res.data);
      }
      setSelectedMovies([]);
      location.reload();
    }
  };
  const selectAll = () => {
    if (selectedMovies.length === movies?.length) {
      setSelectedMovies([]);
    } else {
      setSelectedMovies(movies?.map((movie) => movie.id) || []);
    }
  };
  const handlePageChange = (event: { selected: number }) => {
    setCurrentPage(event.selected + 1);
    setIsFetching(true);
    setSelectedMovies([]);

    if (selectAllRef.current) {
      selectAllRef.current.checked = false;
    }
  };
  const handleGoTo = (id: number) => {
    window.location.href = `/movies/${id}`;
  };

  // ||||||| UseEffects |||||||
  useEffect(() => {
    fetchMovies();
  }, [isFetching]);

  // Return
  return (
    <WrapperComponent>
      <RegularModalComponent showModal={showModal}>
        <section className="h-full flex flex-col gap-y-4">
          <div
            aria-label="modal-title"
            className="flex items-center justify-between pb-2 border-b-2 border-b-black/20"
          >
            <h3 className="text-xl font-semibold">Supprimer films</h3>
            <FaTrash className="text-2xl" />
          </div>
          <div aria-label="modal-content" className="flex-1 flex flex-col">
            <p className="flex-1 text-sm">
              Êtes-vous sûr de vouloir supprimer ces films ?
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
                onClick={() => deleteMovies()}
              >
                Supprimer
              </button>
            </div>
          </div>
        </section>
      </RegularModalComponent>
      <section aria-label="movies-page" className="flex flex-col gap-y-8">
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
                <FaFilm className="text-2xl" />
              </div>
              <h1>{title}</h1>
            </div>
          </div>
          <div aria-label="right" className="space-x-4">
            <button
              className="btn text-tw-text-light bg-tw-error"
              hidden={!selectedMovies.length}
              onClick={() => setShowModal(true)}
            >
              <FaTrash className="text-2xl" />
              Tout supprimer
            </button>
            <Link className="btn text-tw-text-light" href="/movies/add">
              <HiOutlinePlusCircle className="text-2xl" />
              Ajouter un film
            </Link>
          </div>
        </section>
        <section className="flex flex-col gap-4">
          <div className="overflow-x-auto">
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
                  <th>Poster</th>
                  <th>Title</th>
                  <th>Description</th>
                  <th>Rating</th>
                </tr>
              </thead>
              <tbody>
                {movies?.map((movie) => (
                  <tr key={movie.id}>
                    <td>
                      <input
                        type="checkbox"
                        value={movie.id}
                        checked={selectedMovies.includes(movie.id)}
                        onChange={(e) => {
                          if (e.target.checked) {
                            setSelectedMovies((prev) => [...prev, movie.id]);
                          } else {
                            setSelectedMovies((prev) =>
                              prev.filter((id) => id !== movie.id)
                            );
                          }
                        }}
                      />
                    </td>
                    <td>{movie.id}</td>
                    <td>
                      <img
                        src={movie.image}
                        alt={movie.title}
                        className="w-12"
                      />
                    </td>
                    <td>
                      <Link
                        href={`/movies/${movie.id}`}
                        className="cursor-pointer font-semibold underline hover:text-tw-primary"
                      >
                        {movie.title}
                      </Link>
                    </td>
                    <td>{movie.description}</td>
                    <td>{movie.rating}</td>
                  </tr>
                ))}
              </tbody>
            </table>
            <ReactPaginate
              breakLabel="..."
              nextLabel={
                <FaChevronRight className="cursor-pointer h-6 w-6 p-1 rounded-full bg-tw-secondary text-tw-text-light" />
              }
              previousLabel={
                <FaChevronLeft className="cursor-pointer h-6 w-6 p-1 rounded-full bg-tw-secondary text-tw-text-light" />
              }
              onPageChange={(event) => handlePageChange(event)}
              marginPagesDisplayed={1}
              pageRangeDisplayed={3}
              pageCount={pageCount}
              containerClassName="pagniation-ref"
              pageClassName="pagniation-ref-tab"
              activeClassName="pagniation-ref-tab-active"
            />
          </div>
        </section>
      </section>
    </WrapperComponent>
  );
};
export default MoviesPage;
