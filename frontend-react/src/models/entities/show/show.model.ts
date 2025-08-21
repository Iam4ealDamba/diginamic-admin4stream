// Show
export class ShowOneModel {
  public id: number;
  public title: string;
  public description: string;
  public duration: number;
  public year: number;
  public rating: number;
  public image: string;
  public relatedGenres: string[];
  public seasons: SeasonOneModel[];

  /**
   *
   */
  constructor(
    id: number,
    title: string,
    description: string,
    duration: number,
    year: number,
    rating: number,
    image: string,
    relatedGenres: string[],
    seasons: SeasonOneModel[]
  ) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.duration = duration;
    this.year = year;
    this.rating = rating;
    this.image = image;
    this.relatedGenres = relatedGenres;
    this.seasons = seasons;
  }
}

// Season
export class SeasonOneModel {
  public id: number;
  public number: number;
  public title: string;
  public description: string;
  public episodes: EpisodeOneModel[];

  constructor(
    id: number,
    number: number,
    title: string,
    description: string,
    episodes: EpisodeOneModel[]
  ) {
    this.id = id;
    this.number = number;
    this.title = title;
    this.description = description;
    this.episodes = episodes;
  }
}

// Episode
export class EpisodeOneModel {
  public id: number;
  public title: string;
  public description: string;
  public number: number;
  public duration: number;
  public year: number;
  public image: string;
  public rating: number;

  constructor(
    id: number,
    title: string,
    description: string,
    number: number,
    duration: number,
    year: number,
    image: string,
    rating: number
  ) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.number = number;
    this.duration = duration;
    this.year = year;
    this.image = image;
    this.rating = rating;
  }
}
