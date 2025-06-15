"use client";

import { MovieOneModel } from "@/models/movie/movie.model";
import axios from "axios";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, use, useEffect, useRef, useState } from "react";
import { useForm, SubmitHandler } from "react-hook-form";
import { FaCheckCircle, FaRegStar, FaStar } from "react-icons/fa";

// ||||||||||||||||||||||||||||| TabsDetailsComponent Component ||||||||||||||||||||||||||||||||||||

interface ITabsEditComponentProps {
  movie: MovieOneModel;
}

type FormDataType = {
  title: string;
  description: string;
  image: string;
  year: number;
  duration: number;
  rating: number;
};

const TabsEditComponent: FC<ITabsEditComponentProps> = ({ movie }) => {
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

  // ||||||| Functions |||||||
  /**
   * Initialize form
   */
  const initializeForm = () => {
    // Set form values
    setValue("title", movie.title);
    setValue("description", movie.description);
    setValue("image", movie.image);
    setValue("year", movie.year);
    setValue("duration", movie.duration);
    setValue("rating", movie.rating);

    // Set genres from movie
    setGenresFromMovie(movie.relatedGenres);

    // Set genres from DB
    fetchGenres();
  };
  /**
   * Fetch genres from DB
   */
  const fetchGenres = async () => {
    const response = await axios.get("/api/genres/all").then((res) => res.data);
    if (response.code === 200) {
      setAllGenresList(response.data);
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
    if (movie.id) {
      const genresToUpdate = allGenresList.filter((genre) =>
        genresFromMovie.includes(genre.name)
      );
      const response = await axios
        .put(`/api/movies/update?id=${movie.id}`, {
          title: data.title,
          description: data.description,
          image: data.image,
          year: data.year,
          duration: data.duration,
          rating: data.rating,
          relatedGenres: genresToUpdate,
        })
        .then((res) => res.data);
      if (response.code === 200) {
        window.location.reload();
      } else {
        console.log(response.data.message);
      }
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

  // ||||||| Return |||||||
  return (
    <section aria-label="edit-tab">
      <form className="flex flex-col gap-y-4" onSubmit={handleSubmit(onSubmit)}>
        <div aria-label="title" className="form-group">
          <label htmlFor="title">Title</label>
          <input type="text" {...register("title")} />
        </div>
        <div aria-label="description" className="form-group">
          <label htmlFor="description">Description</label>
          <textarea
            id="description"
            cols={30}
            rows={5}
            value={movie.description}
            {...register("description")}
          >
            {movie.description}
          </textarea>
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
          <label htmlFor="year">Year</label>
          <input
            type="number"
            {...register("year")}
            min="1900"
            max={new Date().getFullYear()}
          />
        </div>
        <div aria-label="duration" className="form-group">
          <label htmlFor="duration">Duration</label>
          <input type="number" {...register("duration")} min="0" />
        </div>
        <div aria-label="rating" className="form-group">
          <label htmlFor="rating">Rating</label>
          <input
            type="number"
            {...register("rating")}
            min="0"
            max="10"
            step="0.1"
          />
        </div>
        <section aria-label="edit-button" className="flex justify-end mt-8">
          <button
            className="btn text-tw-text-light bg-tw-success"
            type="submit"
          >
            <FaCheckCircle className="text-2xl" />
            Editer le film
          </button>
        </section>
      </form>
    </section>
  );
};
export default TabsEditComponent;
