"use client";

import { MovieOneModel } from "@/models/movie/movie.model";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import { FaRegStar, FaStar } from "react-icons/fa";

// ||||||||||||||||||||||||||||| TabsDetailsComponent Component ||||||||||||||||||||||||||||||||||||

interface ITabsDetailsComponentProps {
  movie: MovieOneModel;
}

const TabsDetailsComponent: FC<ITabsDetailsComponentProps> = ({ movie }) => {
  // ||||||| Functions |||||||
  const getRating = () => {
    if (movie.rating) {
      const rateBy5 = Math.floor(movie.rating / 2);
      let starsNum = Array.from({ length: rateBy5 });
      let empty = Array.from({ length: 5 - rateBy5 });
      return {
        stars: starsNum,
        empty: empty,
      };
    } else {
      return {
        stars: [],
        empty: [],
      };
    }
  };

  // Return
  return (
    <section
      aria-label="content"
      className="flex items-center gap-x-6 bg-white py-4 px-6 rounded-lg"
    >
      <div aria-label="content-left" className="flex flex-col gap-y-6">
        <div aria-label="poster">
          <img
            src={movie.image}
            alt="poster"
            className="w-[300px] h-[200px] min-w-[300px] min-h-[200px] bg-black object-cover"
          />
        </div>
      </div>
      <div aria-label="content-right" className="space-y-3">
        <div aria-label="title" className="content-right-grid">
          <h4 className="font-semibold">Title:</h4>
          <p>{movie.title}</p>
        </div>
        <div aria-label="synopsis" className="content-right-grid">
          <h4 className="font-semibold">Synopsis:</h4>
          <p>{movie.description}</p>
        </div>
        <div aria-label="genres" className="content-right-grid">
          <h4 className="font-semibold">Genres:</h4>
          <p>{movie.relatedGenres.join(", ")}</p>
        </div>
        <div aria-label="year" className="content-right-grid">
          <h4 className="font-semibold">Year:</h4>
          <p>{movie.year}</p>
        </div>
        <div aria-label="duration" className="content-right-grid">
          <h4 className="font-semibold">Duration:</h4>
          <p>{movie.duration} min</p>
        </div>
        <div aria-label="rating" className="content-right-grid">
          <h4 className="font-semibold">Rating:</h4>
          <div aria-label="stars" className="flex items-center gap-x-4">
            <div aria-label="icons" className="flex">
              {getRating().stars.map((star, index) => (
                <div key={index} aria-label="filled-stars" className="text-2xl">
                  <FaStar />
                </div>
              ))}
              {getRating().empty.map((star, index) => (
                <div key={index} aria-label="filled-stars" className="text-2xl">
                  <FaRegStar />
                </div>
              ))}
            </div>
            <p className="h-full">[{movie.rating}/10]</p>
          </div>
        </div>
      </div>
    </section>
  );
};
export default TabsDetailsComponent;
