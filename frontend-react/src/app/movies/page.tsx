"use client";

import { FC, useEffect, useRef, useState } from "react";
import Link from "next/link";
import { HiOutlinePlusCircle } from "react-icons/hi";
import {
  FaChevronLeft,
  FaChevronRight,
  FaSearch,
  FaTrash,
} from "react-icons/fa";
import WrapperComponent from "@/wrapper/wrapper";
import { customAxiosClient } from "@/services/axios.service";
import RatingComponent from "@/components/rating/page";
import ReactPaginate from "react-paginate";
import { getCookie } from "cookies-next";
import ResponseModel from "@/models/response/response.model";
import { MeiliResponseMovieModel } from "@/models/meili/meili.model";
import { MovieOneModel } from "@/models/movie/movie.model";
import { set } from "react-hook-form";

const MoviesPage: FC = () => {
  const [movies, setMovies] = useState<MovieOneModel[]>([]);
  const [query, setQuery] = useState("");
  const [genreToFilter, setGenreToFilter] = useState<string>("");
  const [page, setPage] = useState(1);
  const [pageCount, setPageCount] = useState(0);
  const [loading, setLoading] = useState(true);
  const searchInputRef = useRef<HTMLInputElement>(null);

  // paramètres de pagination
  const limit = 10;

  const fetchMovies = async () => {
    try {
      setLoading(true);

      const token = getCookie("JTS");

      const res = await customAxiosClient
        .post<ResponseModel<MeiliResponseMovieModel<any>>>(
          "/api/movies/search",
          {
            query,
            genreToFilter,
            limit,
            offset: (page - 1) * limit,
          },
          {
            headers: { Authorization: `Bearer ${token}` },
          }
        )
        .then((res) => res.data);

      // results.data.hits contient les films (d'après MeiliSearch model)
      if (res.code === 200) {
        setMovies(res.data.hits);
        setPageCount(Math.ceil(res.data.total / limit));
      } else {
        setMovies([]);
        setPageCount(0);
      }
    } catch (err) {
      console.error("Erreur API films", err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchMovies();
  }, [page, genreToFilter]);

  const handlePageChange = (selectedItem: { selected: number }) => {
    setPage(selectedItem.selected + 1); // ReactPaginate est 0-based
  };

  if (loading) {
    return (
      <WrapperComponent>
        <p className="text-center p-6">Chargement des films...</p>
      </WrapperComponent>
    );
  }

  return (
    <WrapperComponent>
      <div className="p-6 space-y-8">
        {/* Header */}
        <div className="flex justify-between items-center">
          <h1 className="text-3xl font-bold">Films</h1>
          <Link href="/movies/add" className="btn btn-primary gap-2">
            <HiOutlinePlusCircle /> Ajouter un film
          </Link>
        </div>

        {/* Search */}
        <div className="form-control">
          <input
            type="text"
            placeholder="Rechercher un film..."
            className="input input-bordered w-full max-w-md"
            value={query}
            ref={searchInputRef}
            onChange={(e) => {
              setPage(1); // reset page quand on change de recherche
              setQuery(e.target.value);
            }}
          />
          <button
            className="btn btn-primary"
            onClick={() => {
              setPage(1); // reset page quand on change de recherche
              fetchMovies();
            }}
          >
            <FaSearch />
            Rechercher
          </button>
        </div>

        {/* Movies Grid */}
        {movies.length === 0 ? (
          <p className="text-center text-gray-500">Aucun film trouvé.</p>
        ) : (
          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
            {movies.map((movie) => (
              <div
                key={movie.id}
                className="card shadow-lg bg-base-100 hover:scale-105 transition-transform"
              >
                <figure>
                  <img
                    src={
                      movie.image ||
                      `https://placehold.co/600x400?text=${movie.title}`
                    }
                    alt={movie.title}
                    className="h-64 w-full object-cover"
                  />
                </figure>
                <div className="card-body p-4">
                  <h2 className="card-title text-sm">{movie.title}</h2>
                  <RatingComponent rating={movie.rating} />
                  <div className="card-actions justify-end">
                    <Link
                      href={`/movies/${movie.id}`}
                      className="btn btn-sm btn-outline"
                    >
                      Détails
                    </Link>
                    <button className="btn btn-sm btn-error">
                      <FaTrash />
                    </button>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}

        {/* Pagination */}
        {pageCount > 1 && (
          <div className="flex justify-center mt-8">
            <ReactPaginate
              breakLabel="..."
              nextLabel={
                <button className="flex py-2 px-2 gap-x-2 items-center rounded-lg bg-tw-secondary text-tw-text-light">
                  <FaChevronRight className="cursor-pointer h-6 w-6 text-tw-text-light" />
                  <p>Suivant</p>
                </button>
              }
              onPageChange={handlePageChange}
              pageRangeDisplayed={3}
              marginPagesDisplayed={2}
              pageCount={pageCount}
              previousLabel={
                <button className="flex py-2 px-2 gap-x-2 items-center rounded-lg bg-tw-secondary text-tw-text-light">
                  <FaChevronLeft className="cursor-pointer h-6 w-6 text-tw-text-light" />
                  <p>Précédent</p>
                </button>
              }
              containerClassName="flex items-center gap-x-4"
              pageClassName="btn text-white"
              activeClassName="btn-active bg-tw-primary text-white"
            />
          </div>
        )}
      </div>
    </WrapperComponent>
  );
};

export default MoviesPage;
