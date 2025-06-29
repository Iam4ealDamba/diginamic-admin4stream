"use client";

import RatingComponent from "@/components/rating/page";
import { ShowOneModel } from "@/models/entities/show/show.model";
import { MediaOneModel } from "@/models/media/media.model";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";

// ||||||||||||||||||||||||||||| TabsDetailsComponent Component ||||||||||||||||||||||||||||||||||||

interface ITabsDetailsComponentProps {
  data: ShowOneModel;
}

const ShowTabsDetailsComponent: FC<ITabsDetailsComponentProps> = ({ data }) => {
  // ||||||| Functions |||||||
  const getTotalEpisodes = () => {
    let total = 0;
    data.seasons.forEach((season) => {
      total += season.episodes.length;
    });
    return total;
  };

  // Return
  return (
    <section
      aria-label="content"
      className="flex items-start gap-x-6 bg-white py-4 px-6 rounded-lg"
    >
      <div aria-label="content-left" className="flex flex-col gap-y-6">
        <div aria-label="poster">
          <img
            src={data.image}
            alt="poster"
            className="w-[300px] h-[200px] min-w-[300px] min-h-[200px] bg-black object-cover"
          />
        </div>
      </div>
      <div aria-label="content-right" className="space-y-3">
        <div aria-label="title" className="content-right-grid">
          <h4 className="font-semibold">Title:</h4>
          <p>{data.title}</p>
        </div>
        <div aria-label="synopsis" className="content-right-grid">
          <h4 className="font-semibold">Synopsis:</h4>
          <p>{data.description}</p>
        </div>
        <div aria-label="genres" className="content-right-grid">
          <h4 className="font-semibold">Genres:</h4>
          <p>{data.relatedGenres.join(", ")}</p>
        </div>
        <div aria-label="year" className="content-right-grid">
          <h4 className="font-semibold">Year:</h4>
          <p>{data.year}</p>
        </div>
        <div aria-label="duration" className="content-right-grid">
          <h4 className="font-semibold">Duration:</h4>
          <p>{data.duration} min</p>
        </div>

        <div aria-label="saisons" className="content-right-grid">
          <h4 className="font-semibold">N° Saisons:</h4>
          <p>{data.seasons.length} saisons</p>
        </div>
        <div aria-label="episodes" className="content-right-grid">
          <h4 className="font-semibold">N° Episodes:</h4>
          <p>{getTotalEpisodes()} episodes</p>
        </div>
        <div aria-label="rating" className="content-right-grid">
          <h4 className="font-semibold">Rating:</h4>
          <div aria-label="stars" className="flex items-center gap-x-4">
            <RatingComponent rating={data.rating} size="text-2xl" />
            <p className="h-full">[{data.rating}/10]</p>
          </div>
        </div>
      </div>
    </section>
  );
};
export default ShowTabsDetailsComponent;
