"use client";

import RatingComponent from "@/components/rating/page";
import { MediaOneModel } from "@/models/media/media.model";
import { GenreOneModel } from "@/models/entities/genre/genre.model";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";

// ||||||||||||||||||||||||||||| GenreTabsDetailsComponent Component ||||||||||||||||||||||||||||||||||||

interface IGenreTabsDetailsComponentProps {
  data: GenreOneModel;
}

const GenreTabsDetailsComponent: FC<IGenreTabsDetailsComponentProps> = ({
  data,
}) => {
  // Return
  return (
    <section
      aria-label="content"
      className="flex items-start gap-x-6 bg-white py-4 px-6 rounded-lg"
    >
      <div aria-label="content-right" className="space-y-3">
        <div aria-label="username" className="content-right-grid">
          <h4 className="font-semibold">Id du genre:</h4>
          <p>{data.id}</p>
        </div>
        <div aria-label="firstname" className="content-right-grid">
          <h4 className="font-semibold">Nom du genre:</h4>
          <p>{data.name}</p>
        </div>
      </div>
    </section>
  );
};
export default GenreTabsDetailsComponent;
