"use client";

import ManageSeasonCreatePage from "@/components/tabs/manage/season/create/page";
import ManageSeasonEditPage from "@/components/tabs/manage/season/page";
import {
  SeasonOneModel,
  ShowOneModel,
} from "@/models/entities/show/show.model";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, JSX, useEffect, useState } from "react";

// ||||||||||||||||||||||||||||| ManageSeasonsComponent Component ||||||||||||||||||||||||||||||||||||

interface IManageSeasonsComponentProps {
  show: ShowOneModel;
}

const ManageSeasonsComponent: FC<IManageSeasonsComponentProps> = ({ show }) => {
  // ||||||| Hooks |||||||
  const [seasons, setSeasons] = useState<SeasonOneModel[]>([]); 
  const [selectedSeason, setSelectedSeason] = useState<string>("");
  const [renderSeasonContent, setRenderSeasonContent] = useState<React.ReactNode>(
    <div></div>
  );

  // ||||||| Functions |||||||
  const initiateSeasons = () => {
    // Set seasons
    setSeasons(show.seasons);
  };
  const getLastSeasonNumber = () => {
    let lastSeasonNumber = 0;
    seasons.forEach((season) => {
      if (season.number > lastSeasonNumber) {
        lastSeasonNumber = season.number;
      }
    });
    return lastSeasonNumber + 1;
  };
  const setShowContent = () => {
    if (selectedSeason === "new") {
      setRenderSeasonContent(
        <ManageSeasonCreatePage
          key={"new"}
          show={show}
          defaultSeasonNumber={getLastSeasonNumber()}
        ></ManageSeasonCreatePage>
      );
    } else if (selectedSeason !== "" && selectedSeason !== "new") {
      let season = seasons.find(
        (season) => season.id === Number(selectedSeason)
      );
      setRenderSeasonContent(
        <ManageSeasonEditPage
          key={season!.id}
          show={show}
          selectedSeason={season!}
        ></ManageSeasonEditPage>
      );
    } else {
      setRenderSeasonContent(<div></div>);
    }
  };

  // ||||||| Render |||||||
  useEffect(() => {
    initiateSeasons();
  }, []);

  useEffect(() => {
    setShowContent();
  }, [selectedSeason]);

  // Return
  return (
    <section className="flex flex-col gap-y-8">
      <div aria-label="top-section">
        <div>
          <select
            className="select hover:outline-0 focus:outline-0"
            value={selectedSeason}
            onChange={(e) => {
              setSelectedSeason(e.target.value);
            }}
          >
            <option value="" disabled>
              choisir une saison
            </option>
            <option value="new">Créer une saison</option>
            {seasons.map((season) => (
              <option key={season.id} value={season.id}>
                {season.title}
              </option>
            ))}
          </select>
        </div>
      </div>
      <div aria-label="bottom-section">{renderSeasonContent}</div>
    </section>
  );
};
export default ManageSeasonsComponent;
