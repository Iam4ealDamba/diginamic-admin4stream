"use client";

import { useParams } from "next/navigation";
import { FC, useEffect, useState } from "react";
import { getCookie } from "cookies-next";
import Link from "next/link";
import { FaChevronLeft, FaTrash, FaTv, FaSave, FaPen } from "react-icons/fa";
import WrapperComponent from "@/wrapper/wrapper";
import { customAxiosClient } from "@/services/axios.service";
import ResponseModel from "@/models/response/response.model";
import {
  ShowOneModel,
  SeasonOneModel,
  EpisodeOneModel,
} from "@/models/entities/show/show.model";

const ShowDetailsPage: FC = () => {
  const params = useParams();
  const [isLoading, setIsLoading] = useState(true);
  const [show, setShow] = useState<ShowOneModel | null>(null);
  const [activeTab, setActiveTab] = useState<
    "details" | "edit" | "seasons" | "episodes"
  >("details");

  // Sélection courante
  const [selectedSeason, setSelectedSeason] = useState<string>("new");
  const [selectedEpisode, setSelectedEpisode] = useState<string>("");

  const fetchShow = async () => {
    try {
      setIsLoading(true);
      const token = getCookie("JTS");
      const res = await customAxiosClient.get<ResponseModel<ShowOneModel>>(
        `/api/shows/one/${params.id}`,
        {
          headers: { Authorization: `Bearer ${token}` },
        }
      );
      setShow(res.data.data);
    } catch (err) {
      console.error("Erreur chargement série", err);
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    fetchShow();
  }, [params.id]);

  if (isLoading) {
    return (
      <WrapperComponent>
        <p className="text-center p-6">Chargement...</p>
      </WrapperComponent>
    );
  }

  if (!show) {
    return (
      <WrapperComponent>
        <p className="text-center p-6 text-error">Série introuvable</p>
      </WrapperComponent>
    );
  }

  return (
    <WrapperComponent>
      <div className="p-6 space-y-8">
        {/* Header */}
        <div className="flex items-center justify-between">
          <Link href="/shows" className="btn btn-outline gap-2">
            <FaChevronLeft /> Revenir à la liste
          </Link>
          <button className="btn btn-error gap-2">
            <FaTrash /> Supprimer la série
          </button>
        </div>

        {/* Titre */}
        <div className="flex items-center gap-3">
          <FaTv className="text-3xl text-primary" />
          <h1 className="text-2xl font-bold">Détails de la série TV</h1>
        </div>

        {/* Onglets */}
        <div className="tabs mb-0">
          <a
            className={`tab tab-bordered ${
              activeTab === "details" ? "tab-active font-bold" : ""
            }`}
            onClick={() => setActiveTab("details")}
          >
            Détails de la série TV
          </a>
          <a
            className={`tab tab-bordered ${
              activeTab === "edit" ? "tab-active font-bold" : ""
            }`}
            onClick={() => setActiveTab("edit")}
          >
            Éditer la série TV
          </a>
          <a
            className={`tab tab-bordered ${
              activeTab === "seasons" ? "tab-active font-bold" : ""
            }`}
            onClick={() => setActiveTab("seasons")}
          >
            Gérer les saisons
          </a>
          <a
            className={`tab tab-bordered ${
              activeTab === "episodes" ? "tab-active font-bold" : ""
            }`}
            onClick={() => setActiveTab("episodes")}
          >
            Gérer les épisodes
          </a>
        </div>

        <div className="divider mt-0"></div>

        {/* Onglet détails */}
        {activeTab === "details" && (
          <div className="card bg-white shadow-lg rounded-xl p-6">
            <div className="flex flex-col md:flex-row gap-6">
              <img
                src={show.image || "https://placehold.co/200x300"}
                alt={show.title}
                className="w-40 rounded-lg shadow-md object-cover"
              />
              <div className="flex-1 space-y-2">
                <h2 className="text-2xl font-bold">{show.title}</h2>
                <p>
                  <span className="font-semibold">Synopsis :</span>{" "}
                  {show.description}
                </p>
                <p>
                  <span className="font-semibold">Année :</span> {show.year}
                </p>
                <p>
                  <span className="font-semibold">Durée :</span> {show.duration}{" "}
                  min
                </p>
                <p>
                  <span className="font-semibold">Saisons :</span>{" "}
                  {show.seasons?.length || 0}
                </p>
                <p>
                  <span className="font-semibold">Note :</span> ⭐ {show.rating}
                  /10
                </p>
              </div>
            </div>
          </div>
        )}

        {/* Onglet edit */}
        {activeTab === "edit" && (
          <form className="card bg-white shadow-lg rounded-xl p-6 space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div className="form-control">
                <label className="label">Titre</label>
                <input
                  type="text"
                  defaultValue={show.title}
                  className="input input-bordered"
                />
              </div>
              <div className="form-control">
                <label className="label">Année</label>
                <input
                  type="text"
                  defaultValue={show.year}
                  className="input input-bordered"
                />
              </div>
              <div className="form-control md:col-span-2">
                <label className="label">Description</label>
                <textarea
                  defaultValue={show.description}
                  className="textarea textarea-bordered"
                ></textarea>
              </div>
              <div className="form-control">
                <label className="label">Durée (min)</label>
                <input
                  type="number"
                  defaultValue={show.duration}
                  className="input input-bordered"
                />
              </div>
              <div className="form-control">
                <label className="label">Note</label>
                <input
                  type="number"
                  step="0.1"
                  defaultValue={show.rating}
                  className="input input-bordered"
                />
              </div>
              <div className="form-control md:col-span-2">
                <label className="label">Poster (URL)</label>
                <input
                  type="text"
                  defaultValue={show.image}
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

        {/* Onglet saisons */}
        {activeTab === "seasons" && (
          <div className="card bg-white shadow-lg rounded-xl p-6 space-y-4">
            <h2 className="text-lg font-bold">Gestion des saisons</h2>

            <select
              className="select select-bordered w-full max-w-xs"
              value={selectedSeason}
              onChange={(e) => setSelectedSeason(e.target.value)}
            >
              <option value="new">➕ Créer une saison</option>
              {show.seasons?.map((s) => (
                <option key={s.id} value={s.id}>
                  Saison {s.number}
                </option>
              ))}
            </select>

            {selectedSeason === "new" ? (
              <form className="space-y-4">
                <input
                  type="text"
                  placeholder="Titre"
                  className="input input-bordered w-full"
                />
                <input
                  type="number"
                  placeholder="Numéro"
                  className="input input-bordered w-full"
                />
                <textarea
                  placeholder="Description"
                  className="textarea textarea-bordered w-full"
                ></textarea>
                <button className="btn btn-primary">Créer la saison</button>
              </form>
            ) : (
              show.seasons
                ?.filter((s) => s.id === parseInt(selectedSeason))
                .map((s) => (
                  <div key={s.id} className="space-y-2">
                    <form className="space-y-4">
                      <input
                        type="text"
                        placeholder="Titre"
                        className="input input-bordered w-full"
                        value={s.title}
                        onChange={(e) => {
                          s.title = e.target.value;
                        }}
                      />
                      <input
                        type="number"
                        placeholder="Numéro"
                        className="input input-bordered w-full"
                        value={s.number}
                        onChange={(e) => {
                          s.number = parseInt(e.target.value);
                        }}
                      />
                      <textarea
                        placeholder="Description"
                        className="textarea textarea-bordered w-full"
                        value={s.description}
                        onChange={(e) => {
                          s.description = e.target.value;
                        }}
                      ></textarea>
                      <div className="flex justify-end">
                        <button className="btn btn-success">
                          <FaPen /> Éditer
                        </button>
                        <button className="btn btn-error ml-2">
                          <FaTrash /> Supprimer
                        </button>
                      </div>
                    </form>
                  </div>
                ))
            )}
          </div>
        )}

        {/* Onglet épisodes */}
        {activeTab === "episodes" && (
          <div className="card bg-white shadow-lg rounded-xl p-6 space-y-4">
            <h2 className="text-lg font-bold">Gestion des épisodes</h2>

            <select
              className="select select-bordered w-full max-w-xs"
              onChange={(e) => {
                setSelectedSeason(e.target.value);
                setSelectedEpisode("");
              }}
            >
              <option value="">Choisir une saison</option>
              {show.seasons?.map((s) => (
                <option key={s.id} value={s.id}>
                  Saison {s.number}
                </option>
              ))}
            </select>

            {selectedSeason && (
              <select
                className="select select-bordered w-full max-w-xs"
                value={selectedEpisode}
                onChange={(e) => setSelectedEpisode(e.target.value)}
              >
                <option value="new">➕ Créer un épisode</option>
                {show.seasons
                  ?.find((s) => s.id === parseInt(selectedSeason))
                  ?.episodes?.map((ep) => (
                    <option key={ep.id} value={ep.id}>
                      Épisode {ep.number} - {ep.title}
                    </option>
                  ))}
              </select>
            )}

            {selectedEpisode === "new" && (
              <form className="space-y-4">
                <input
                  type="text"
                  placeholder="Titre"
                  className="input input-bordered w-full"
                />
                <input
                  type="number"
                  placeholder="Numéro"
                  className="input input-bordered w-full"
                />
                <textarea
                  placeholder="Description"
                  className="textarea textarea-bordered w-full"
                ></textarea>
                <button className="btn btn-primary">Créer l'épisode</button>
              </form>
            )}

            {selectedEpisode &&
              selectedEpisode !== "new" &&
              show.seasons
                ?.find((s) => s.id === parseInt(selectedSeason))
                ?.episodes?.filter((ep) => ep.id === parseInt(selectedEpisode))
                .map((ep) => (
                  <div key={ep.id} className="space-y-2">
                    <h3 className="font-bold">
                      Épisode {ep.number} - {ep.title}
                    </h3>
                    <p>{ep.description}</p>
                    <button className="btn btn-warning">✏️ Éditer</button>
                    <button className="btn btn-error ml-2">🗑️ Supprimer</button>
                  </div>
                ))}
          </div>
        )}
      </div>
    </WrapperComponent>
  );
};

export default ShowDetailsPage;
