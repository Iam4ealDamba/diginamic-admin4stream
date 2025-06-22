export class ShowOneModel {
  public id: number;
  public title: string;
  public description: string;
  public duration: number;
  public year: number;
  public rating: number;
  public image: string;
  public relatedGenres: string;
  public seasons: string;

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
    relatedGenres: string,
    seasons: string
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
