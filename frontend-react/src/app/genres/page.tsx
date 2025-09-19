"use client";

import { FC, useEffect, useRef, useState } from "react";
import Link from "next/link";
import { HiOutlinePlusCircle } from "react-icons/hi";
import {
  FaChevronLeft,
  FaChevronRight,
  FaSearch,
  FaTrash,
  FaTag,
} from "react-icons/fa";
import WrapperComponent from "@/wrapper/wrapper";
import { customAxiosClient } from "@/services/axios.service";
import ReactPaginate from "react-paginate";
import { getCookie } from "cookies-next";
import ResponseModel from "@/models/response/response.model";
import { MeiliResponseMovieModel } from "@/models/meili/meili.model";
import { GenreOneModel } from "@/models/entities/genre/genre.model";

const GenresPage: FC = () => {
  const [genres, setGenres] = useState<GenreOneModel[]>([]);
  const [query, setQuery] = useState("");
  const [page, setPage] = useState(1);
  const [pageCount, setPageCount] = useState(0);
  const [loading, setLoading] = useState(true);
  const searchInputRef = useRef<HTMLInputElement>(null);

  // paramètres de pagination
  const limit = 10;

  const fetchGenres = async () => {
    try {
      setLoading(true);

      const token = getCookie("JTS");

      const res = await customAxiosClient
        .post<ResponseModel<MeiliResponseMovieModel<any>>>(
          "/api/genres/search",
          {
            query,
            limit,
            offset: (page - 1) * limit,
          },
          {
            headers: { Authorization: `Bearer ${token}` },
          }
        )
        .then((res) => res.data);

      if (res.code === 200) {
        setGenres(res.data.hits);
        setPageCount(Math.ceil(res.data.total / limit));
      } else {
        setGenres([]);
        setPageCount(0);
      }
    } catch (err) {
      console.error("Erreur API genres", err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchGenres();
  }, [page]);

  const handlePageChange = (selectedItem: { selected: number }) => {
    setPage(selectedItem.selected + 1);
  };

  if (loading) {
    return (
      <WrapperComponent>
        <p className="text-center p-6">Chargement des genres...</p>
      </WrapperComponent>
    );
  }

  return (
    <WrapperComponent>
      <div className="p-6 space-y-8">
        {/* Header */}
        <div className="flex justify-between items-center">
          <h1 className="text-3xl font-bold flex items-center gap-2">
            <FaTag className="text-primary" /> Genres
          </h1>
          <Link href="/genres/add" className="btn btn-primary gap-2">
            <HiOutlinePlusCircle /> Ajouter un genre
          </Link>
        </div>

        {/* Search */}
        <div className="form-control">
          <input
            type="text"
            placeholder="Rechercher un genre..."
            className="input input-bordered w-full max-w-md"
            value={query}
            ref={searchInputRef}
            onChange={(e) => {
              setPage(1);
              setQuery(e.target.value);
            }}
          />
          <button
            className="btn btn-primary"
            onClick={() => {
              setPage(1);
              fetchGenres();
            }}
          >
            <FaSearch />
            Rechercher
          </button>
        </div>

        {/* Genres Grid */}
        {genres.length === 0 ? (
          <p className="text-center text-gray-500">Aucun genre trouvé.</p>
        ) : (
          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
            {genres.map((genre) => (
              <div
                key={genre.id}
                className="card shadow-md bg-base-100 p-4 flex flex-col justify-between"
              >
                <div>
                  <h2 className="text-lg font-semibold">{genre.name}</h2>
                </div>
                <div className="card-actions justify-end mt-4">
                  <Link
                    href={`/genres/${genre.id}`}
                    className="btn btn-sm btn-outline"
                  >
                    Détails
                  </Link>
                  <button className="btn btn-sm btn-error">
                    <FaTrash />
                  </button>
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

export default GenresPage;
