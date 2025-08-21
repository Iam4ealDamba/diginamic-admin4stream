export class MediaOneModel {
  id: number;
  title: string;
  description: string;
  duration: number;
  year: number;
  rating: number;
  image: string;
  relatedGenres: string[];

  constructor(
    id: number,
    title: string,
    description: string,
    duration: number,
    year: number,
    rating: number,
    image: string,
    relatedGenres: any[]
  ) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.duration = duration;
    this.year = year;
    this.rating = rating;
    this.image = image;
    this.relatedGenres = relatedGenres;
  }
}
