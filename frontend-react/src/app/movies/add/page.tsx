"use client";

import { executeToast } from "@/components/toast/toast.component";
import { customAxiosClient } from "@/services/axios.service";
import WrapperComponent from "@/wrapper/wrapper";
import axios from "axios";
import { getCookie } from "cookies-next";
import Link from "next/link";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";
import { SubmitHandler, useForm } from "react-hook-form";
import { FaChevronLeft, FaFilm, FaPlusCircle } from "react-icons/fa";

// ||||||||||||||||||||||||||||| MovieDetailsPage Component ||||||||||||||||||||||||||||||||||||

interface IMovieAddPageProps {}

interface FormDataType {
  title: string;
  description: string;
  image: string;
  year: number;
  duration: number;
  rating: number;
}

const MovieAddPage: FC<IMovieAddPageProps> = ({}) => {
  const title = "Ajouter un film";

  // ||||||| Hooks |||||||
  const {
    register,
    setValue,
    handleSubmit,
    watch,
    formState: { errors },
  } = useForm<FormDataType>();

  const [allGenresList, setAllGenresList] = useState<
    { id: string; name: string }[]
  >([]);
  const [filteredGenresList, setFilteredGenresList] = useState<
    { id: string; name: string }[]
  >([]);
  const [genresFromMovie, setGenresFromMovie] = useState<string[]>([]);
  const [searchGenreinput, setSearchGenreinput] = useState<string>("");
  const [focusedOnGenres, setFocusedOnGenres] = useState<boolean>(false);

  // ||||||| States |||||||
  const [isLoading, setIsLoading] = useState<boolean>(true);

  // ||||||| Functions |||||||
  /**
   * Initialize form
   */
  const initializeForm = () => {
    // Set form values
    setValue("title", "");
    setValue("description", "");
    setValue("image", "");
    setValue("year", new Date().getFullYear());
    setValue("duration", 0);
    setValue("rating", 0);

    // Set genres from DB
    fetchGenres();
  };
  /**
   * Fetch genres from DB
   */
  const fetchGenres = async () => {
    const response = await customAxiosClient
      .get("/api/genres/all", {
        headers: { Authorization: `Bearer ${getCookie("JTS")}` },
      })
      .then((res) => res.data);
    if (response.code === 200) {
      setAllGenresList(response.data);
      setIsLoading(false);
    } else {
      console.log(response.data.message);
    }
  };
  const searchGenresByTitle = (e: string) => {
    setSearchGenreinput(e);
    if (e.length >= 3) {
      const filtered = allGenresList.filter(
        (genre) =>
          genre.name.toLowerCase().includes(e.toLowerCase()) &&
          !genresFromMovie.includes(genre.name)
      );
      setFilteredGenresList(filtered);
    } else {
      setFilteredGenresList([]);
    }
  };
  const addGenreToForm = (genre: string) => {
    if (genresFromMovie.indexOf(genre) === -1) {
      setGenresFromMovie([...genresFromMovie, genre]);
      setSearchGenreinput("");
    }
  };
  const removeGenreFromForm = (genre: string) => {
    setGenresFromMovie(genresFromMovie.filter((g) => g !== genre));
  };
  const onSubmit: SubmitHandler<FormDataType> = async (data) => {
    const genresToAdd = allGenresList.filter((genre) =>
      genresFromMovie.includes(genre.name)
    );
    const image =
      data.image.length > 0
        ? data.image
        : `https://placehold.co/600x400?text=${data.title
            .replaceAll(" ", "+")
            .replaceAll(":", "+")}`;
    const response = await customAxiosClient
      .post(
        `/api/movies/create`,
        {
          title: data.title,
          description: data.description,
          image: image,
          year: data.year,
          duration: data.duration,
          rating: data.rating,
          relatedGenres: genresToAdd,
        },
        {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        }
      )
      .then((res) => res.data);
    if (response.code === 200) {
      executeToast("Film ajouté", "success");
      window.location.href = "/movies";
    } else {
      executeToast(response.data.message, "error");
    }
  };

  // ||||||| Effects |||||||
  useEffect(() => {
    initializeForm();
  }, []);

  useEffect(() => {
    if (searchGenreinput.length >= 3) {
      setFocusedOnGenres(true);
    } else {
      setFocusedOnGenres(false);
    }
  }, [searchGenreinput.length]);
  // Return
  return (
    <WrapperComponent>
      {isLoading ? (
        <div>Chargement...</div>
      ) : (
        <>
          <section
            aria-label="movie-details-page"
            className="flex flex-col gap-y-8"
          >
            <section
              aria-label="title"
              className="flex items-end justify-between"
            >
              <div aria-label="left" className="flex flex-col gap-y-4">
                <div aria-label="go-back" className="flex">
                  <Link href="/movies" className="flex items-center gap-x-2">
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
            </section>
          </section>
          <section className="mt-8">
            <section aria-label="edit-tab">
              <form
                className="flex flex-col gap-y-4"
                onSubmit={handleSubmit(onSubmit)}
              >
                <div aria-label="title" className="form-group">
                  <label htmlFor="title">Titre du film</label>
                  <input type="text" {...register("title")} />
                </div>
                <div aria-label="description" className="form-group">
                  <label htmlFor="description">Description</label>
                  <textarea
                    id="description"
                    cols={30}
                    rows={5}
                    {...register("description")}
                  ></textarea>
                </div>
                <div aria-label="image" className="form-group">
                  <label htmlFor="image">Poster</label>
                  <input type="text" {...register("image")} />
                </div>
                <div aria-label="genres" className="form-group">
                  <label htmlFor="genres">Genres</label>
                  <section className="custom-select">
                    <input
                      type="text"
                      placeholder="Rechercher un genre"
                      value={searchGenreinput}
                      onChange={(e) => searchGenresByTitle(e.target.value)}
                    />
                    <div
                      aria-label="genre-floating-list-container"
                      className={`genre-floating-list-container`}
                      hidden={
                        !focusedOnGenres ||
                        filteredGenresList.length === 0 ||
                        searchGenreinput.length < 3
                      }
                    >
                      <ul className="genre-floating-list">
                        {filteredGenresList.map((genre) => (
                          <li
                            key={genre.id}
                            onClick={() => addGenreToForm(genre.name)}
                            className="p-2 bg-white hover:cursor-pointer hover:brightness-90"
                          >
                            {genre.name}
                          </li>
                        ))}
                      </ul>
                    </div>
                    <ul className="genres-list">
                      {genresFromMovie.map((genre: string) => (
                        <li
                          key={genre}
                          onClick={() => removeGenreFromForm(genre)}
                          className="genre-tag"
                        >
                          <p>{genre}</p>
                        </li>
                      ))}
                    </ul>
                  </section>
                </div>
                <div aria-label="year" className="form-group">
                  <label htmlFor="year">Année de sortie</label>
                  <input
                    type="number"
                    {...register("year")}
                    min="1900"
                    max={new Date().getFullYear()}
                  />
                </div>
                <div aria-label="duration" className="form-group">
                  <label htmlFor="duration">Durée en minutes</label>
                  <input type="number" {...register("duration")} min="0" />
                </div>
                <div aria-label="rating" className="form-group">
                  <label htmlFor="rating">Note du film</label>
                  <input
                    type="number"
                    {...register("rating")}
                    min="0"
                    max="10"
                    step="0.1"
                  />
                </div>
                <section
                  aria-label="edit-button"
                  className="flex justify-end mt-8"
                >
                  <button
                    className="btn text-tw-text-light bg-tw-success"
                    type="submit"
                  >
                    <FaPlusCircle className="text-2xl" />
                    Ajouter le film
                  </button>
                </section>
              </form>
            </section>
          </section>
        </>
      )}
    </WrapperComponent>
  );
};
export default MovieAddPage;
