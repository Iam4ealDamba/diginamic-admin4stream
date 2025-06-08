"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect } from "react";
import { useState } from "react";

import { FaChevronLeft, FaChevronRight, FaFilm } from "react-icons/fa";
import WrapperComponent from "@/wrapper/wrapper";
import { MovieOneModel } from "@/models/movie/movie.model";
import Link from "next/link";
import { HiOutlinePlusCircle } from "react-icons/hi";
import ReactPaginate from "react-paginate";

// ||||||||||||||||||||||||||||| MoviesPage Component ||||||||||||||||||||||||||||||||||||

interface IMoviesPageProps {}

const MoviesPage: FC<IMoviesPageProps> = ({}) => {
  // ||||||| Variables |||||||
  const title = "Films";
  let pageCount = 0;
  let itemsPerPage = 10;
  let currentPage = 1;
  let offset = 0;
  let totalPages = 0;

  // ||||||| States |||||||
  const [movies, setMovies] = useState<MovieOneModel[]>([
    new MovieOneModel(1, "Film 1", "", 0, 0, 0, "", "", []),
    new MovieOneModel(2, "Film 2", "", 0, 0, 0, "", "", []),
    new MovieOneModel(3, "Film 3", "", 0, 0, 0, "", "", []),
    new MovieOneModel(4, "Film 4", "", 0, 0, 0, "", "", []),
    new MovieOneModel(5, "Film 5", "", 0, 0, 0, "", "", []),
    new MovieOneModel(6, "Film 6", "", 0, 0, 0, "", "", []),
    new MovieOneModel(7, "Film 7", "", 0, 0, 0, "", "", []),
    new MovieOneModel(8, "Film 8", "", 0, 0, 0, "", "", []),
    new MovieOneModel(9, "Film 9", "", 0, 0, 0, "", "", []),
    new MovieOneModel(10, "Film 10", "", 0, 0, 0, "", "", []),
    new MovieOneModel(11, "Film 11", "", 0, 0, 0, "", "", []),
    new MovieOneModel(12, "Film 12", "", 0, 0, 0, "", "", []),
    new MovieOneModel(13, "Film 13", "", 0, 0, 0, "", "", []),
    new MovieOneModel(14, "Film 14", "", 0, 0, 0, "", "", []),
    new MovieOneModel(15, "Film 15", "", 0, 0, 0, "", "", []),
  ]);
  const [filteredMovies, setFilteredMovies] = useState<MovieOneModel[]>([]);
  const [selectedMovies, setSelectedMovies] = useState<number[]>([]);

  // ||||||| Functions |||||||
  const deleteMovie = () => {};
  const selectAll = () => {};
  const handlePageChange = (event: { selected: number }) => {
    currentPage = event.selected + 1;
    setFilteredMovies(movies.slice(offset, offset + itemsPerPage));
  };
  const fetchMovies = () => {
    let moviesFromDB = movies.slice(offset, offset + itemsPerPage);
    setFilteredMovies(moviesFromDB);
    console.log(moviesFromDB);
    
  };

  // ||||||| UseEffects |||||||
  useEffect(() => {
    pageCount = Math.ceil(movies.length / itemsPerPage);
  }, []);

  useEffect(() => {
    fetchMovies();
  }, []);

  // Return
  return (
    <WrapperComponent>
      <section aria-label="movies page" className="flex flex-col gap-y-8">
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
            <div aria-label="button">
              <button
                className="btn text-tw-text-light bg-tw-error"
                hidden={!selectedMovies.length}
                onClick={deleteMovie}
              >
                Delete All
              </button>
            </div>
          </div>
          <div aria-label="right" className="space-x-4">
            <button className="btn text-tw-text-light">Show published</button>
            <Link className="btn text-tw-text-light" href="/movies/add">
              <HiOutlinePlusCircle className="text-2xl" />
              Add new
            </Link>
          </div>
        </section>
        <section className="flex flex-col gap-4">
          <div className="overflow-x-auto">
            <table className="table table-sm">
              <thead>
                <tr>
                  <th>
                    <input type="checkbox" name="" id="" onClick={selectAll} />
                  </th>
                  <th>Id</th>
                  <th>Poster</th>
                  <th>Title</th>
                  <th>Description</th>
                  <th>Rating</th>
                </tr>
              </thead>
              <tbody>
                {filteredMovies.map((movie) => (
                  <tr key={movie.id}>
                    <td>
                      <input
                        type="checkbox"
                        name=""
                        id=""
                        value={movie.id}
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
                        className="w-10 h-10"
                      />
                    </td>
                    <td>{movie.title}</td>
                    <td>{movie.description}</td>
                    <td>{movie.rating}</td>
                  </tr>
                ))}
              </tbody>
            </table>
            <ReactPaginate
              breakLabel="..."
              nextLabel={<FaChevronRight />}
              previousLabel={<FaChevronLeft />}
              onPageChange={(event) => handlePageChange(event)}
              marginPagesDisplayed={2}
              pageRangeDisplayed={5}
              pageCount={pageCount}
            />
          </div>
        </section>
      </section>
    </WrapperComponent>
  );
};
export default MoviesPage;
