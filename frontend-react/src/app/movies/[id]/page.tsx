"use client";

import { MovieOneModel } from "@/models/movie/movie.model";
import ResponseModel from "@/models/response/response.model";
import { customAxiosClient } from "@/services/axios.service";
import WrapperComponent from "@/wrapper/wrapper";
import { getCookie } from "cookies-next";
import { useParams } from "next/navigation";
import { FC, useEffect, useState } from "react";
import { FaChevronLeft, FaTrash, FaFilm, FaSave } from "react-icons/fa";
import Link from "next/link";

const MovieDetailsPage: FC = () => {
  const params = useParams();
  const [isLoading, setIsLoading] = useState(true);
  const [movie, setMovie] = useState<MovieOneModel | null>(null);
  const [activeTab, setActiveTab] = useState<"details" | "edit">("details");

  const fetchMovie = async () => {
    try {
      setIsLoading(true);
      const token = getCookie("JTS");
      const res = await customAxiosClient.get<ResponseModel<MovieOneModel>>(
        `/api/movies/one/${params.id}`,
        {
          headers: { Authorization: `Bearer ${token}` },
        }
      );
      setMovie(res.data.data);
    } catch (err) {
      console.error("Erreur chargement film", err);
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    fetchMovie();
  }, [params.id]);

  if (isLoading) {
    return (
      <WrapperComponent>
        <p className="text-center p-6">Chargement...</p>
      </WrapperComponent>
    );
  }

  if (!movie) {
    return (
      <WrapperComponent>
        <p className="text-center p-6 text-error">Film introuvable</p>
      </WrapperComponent>
    );
  }

  return (
    <WrapperComponent>
      <div className="p-6 space-y-8">
        {/* Header */}
        <div className="flex items-center justify-between">
          <Link href="/movies" className="btn btn-outline gap-2">
            <FaChevronLeft /> Revenir à la liste
          </Link>
          <button className="btn btn-error gap-2">
            <FaTrash /> Supprimer
          </button>
        </div>

        {/* Titre */}
        <div className="flex items-center gap-3">
          <FaFilm className="text-3xl text-primary" />
          <h1 className="text-2xl font-bold">Détails du Film</h1>
        </div>

        {/* Onglets */}
        <div className="tabs mb-0">
          <a
            className={`tab tab-bordered ${
              activeTab === "details" ? "tab-active font-bold" : ""
            }`}
            onClick={() => setActiveTab("details")}
          >
            Détails du film
          </a>
          <a
            className={`tab tab-bordered ${
              activeTab === "edit" ? "tab-active font-bold" : ""
            }`}
            onClick={() => setActiveTab("edit")}
          >
            Éditer le film
          </a>
        </div>

        <div className="divider mt-0"></div>

        {/* Tab: Détails */}
        {activeTab === "details" && (
          <div className="card bg-white shadow-lg rounded-xl p-6">
            <div className="flex flex-col md:flex-row gap-6">
              <img
                src={movie.image || "https://placehold.co/200x300"}
                alt={movie.title}
                className="w-40 rounded-lg shadow-md object-cover"
              />
              <div className="flex-1 space-y-3">
                <h2 className="text-2xl font-bold">{movie.title}</h2>
                <p>
                  <span className="font-semibold">Synopsis :</span>{" "}
                  {movie.description}
                </p>
                <p>
                  <span className="font-semibold">Année :</span> {movie.year}
                </p>
                <p>
                  <span className="font-semibold">Durée :</span>{" "}
                  {movie.duration} min
                </p>
                <p>
                  <span className="font-semibold">Note :</span> ⭐{" "}
                  {movie.rating}
                  /5
                </p>
                <div className="flex flex-wrap gap-2">
                  {movie.relatedGenres?.map((g: string) => (
                    <span key={g} className="badge badge-primary">
                      {g}
                    </span>
                  ))}
                </div>
              </div>
            </div>
          </div>
        )}

        {/* Tab: Edit */}
        {activeTab === "edit" && (
          <form className="card bg-white shadow-lg rounded-xl p-6 space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div className="form-control">
                <label className="label">Titre</label>
                <input
                  type="text"
                  defaultValue={movie.title}
                  className="input input-bordered"
                />
              </div>
              <div className="form-control">
                <label className="label">Année</label>
                <input
                  type="text"
                  defaultValue={movie.year}
                  className="input input-bordered"
                />
              </div>
              <div className="form-control md:col-span-2">
                <label className="label">Description</label>
                <textarea
                  defaultValue={movie.description}
                  className="textarea textarea-bordered"
                ></textarea>
              </div>
              <div className="form-control">
                <label className="label">Durée (min)</label>
                <input
                  type="number"
                  defaultValue={movie.duration}
                  className="input input-bordered"
                />
              </div>
              <div className="form-control">
                <label className="label">Note</label>
                <input
                  type="number"
                  step="0.1"
                  defaultValue={movie.rating}
                  className="input input-bordered"
                />
              </div>
              <div className="form-control md:col-span-2">
                <label className="label">Poster (URL)</label>
                <input
                  type="text"
                  defaultValue={movie.image}
                  className="input input-bordered"
                />
              </div>
            </div>
            <div className="flex justify-end">
              <button type="submit" className="btn btn-success">
                <FaSave /> Sauvegarder
              </button>
            </div>
          </form>
        )}
      </div>
    </WrapperComponent>
  );
};

export default MovieDetailsPage;
