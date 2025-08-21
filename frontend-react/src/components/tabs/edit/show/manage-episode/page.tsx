"use client";

import ManageEpisodeCreatePage from "@/components/tabs/manage/episode/create/page";
import ManageEpisodeEditPage from "@/components/tabs/manage/episode/page";
import {
  EpisodeOneModel,
  SeasonOneModel,
  ShowOneModel,
} from "@/models/entities/show/show.model";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useState } from "react";

// ||||||||||||||||||||||||||||| ManageEpisodesComponent Component ||||||||||||||||||||||||||||||||||||

interface IManageEpisodesComponentProps {
  show: ShowOneModel;
}

const ManageEpisodesComponent: FC<IManageEpisodesComponentProps> = ({
  show,
}) => {
  // ||||||| Hooks |||||||
  const [seasons, setSeasons] = useState<SeasonOneModel[]>([]);
  const [season, setSeason] = useState<SeasonOneModel>();
  const [episodes, setEpisodes] = useState<EpisodeOneModel[]>([]);
  const [selectedSeason, setSelectedSeason] = useState<string>("");
  const [selectedEpisode, setSelectedEpisode] = useState<string>("");
  const [renderEpisodeContent, setRenderEpisodeContent] =
    useState<React.ReactNode>(<div></div>);

  // ||||||| Functions |||||||
  const setEpisodesList = () => {
    console.log(season);

    // Set episodes
    if (season) setEpisodes(season.episodes);
  };
  const setSeasonsList = () => {
    // Set episodes
    setSeasons(show.seasons);
  };
  const getLastSeasonNumber = () => {
    let lastEpisodeNumber = 0;
    if (season) {
      season.episodes.forEach((episode) => {
        if (episode.number > lastEpisodeNumber) {
          lastEpisodeNumber = episode.number;
        }
      });
      return lastEpisodeNumber + 1;
    } else {
      return 1;
    }
  };
  const handleSetSeason = () => {
    if (selectedSeason !== "") {
      let season = seasons.find(
        (season) => season.id === Number(selectedSeason)
      );
      setSeason(season!);
    } else {
      setSeason(undefined);
    }
    setRenderEpisodeContent(<div></div>);
    setSelectedEpisode("");
  };
  const handleSetEpisode = () => {
    if (selectedEpisode == "new") {
      setRenderEpisodeContent(
        <ManageEpisodeCreatePage
          key={"new"}
          season={season!}
          defaultEpisodeNumber={getLastSeasonNumber()!}
        ></ManageEpisodeCreatePage>
      );
    } else if (selectedEpisode !== "" && selectedEpisode !== "new") {
      let episode = episodes.find(
        (episode) => episode.id === Number(selectedEpisode)
      );
      setRenderEpisodeContent(
        <ManageEpisodeEditPage
          key={episode!.id}
          season={season!}
          selectedEpisode={episode!}
        ></ManageEpisodeEditPage>
      );
    } else {
      setRenderEpisodeContent(<div></div>);
    }
  };

  // ||||||| Render |||||||

  // UseEffect
  useEffect(() => {
    setSeasonsList();
  }, [show]);

  useEffect(() => {
    setEpisodesList();
  }, [season]);

  useEffect(() => {
    handleSetSeason();
  }, [selectedSeason]);

  useEffect(() => {
    handleSetEpisode();
  }, [selectedEpisode]);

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
            {seasons.map((season) => (
              <option key={season.id} value={season.id}>
                {season.title}
              </option>
            ))}
          </select>
          <select
            className="select hover:outline-0 focus:outline-0"
            value={selectedEpisode}
            onChange={(e) => {
              setSelectedEpisode(e.target.value);
            }}
            hidden={selectedSeason === ""}
          >
            <option value="" disabled>
              choisir un episode
            </option>
            <option value="new">Créer un episode</option>
            {episodes.map((episode) => (
              <option key={episode.id} value={episode.id}>
                {episode.title}
              </option>
            ))}
          </select>
        </div>
      </div>
      <div aria-label="bottom-section">{renderEpisodeContent}</div>
    </section>
  );
};
export default ManageEpisodesComponent;
