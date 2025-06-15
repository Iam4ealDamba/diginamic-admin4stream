export class MovieOneModel {
  id: number;
  title: string;
  description: string;
  duration: number;
  year: number;
  rating: number;
  image: string;
  trailer: string;
  relatedGenres: string[];

  constructor(
    id: number,
    title: string,
    description: string,
    duration: number,
    year: number,
    rating: number,
    image: string,
    trailer: string,
    relatedGenres: any[]
  ) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.duration = duration;
    this.year = year;
    this.rating = rating;
    this.image = image;
    this.trailer = trailer;
    this.relatedGenres = relatedGenres;
  }
}

export class MovieCreateModel {
  title: string;
  description: string;
  duration: number;
  year: number;
  rating: number;
  image: string;
  relatedGenres: any[];

  constructor(
    title: string,
    description: string,
    duration: number,
    year: number,
    rating: number,
    image: string,
    relatedGenres: any[]
  ) {
    this.title = title;
    this.description = description;
    this.duration = duration;
    this.year = year;
    this.rating = rating;
    this.image = image;
    this.relatedGenres = relatedGenres;
  }
}

export class MovieUpdateModel {
  title: string;
  description: string;
  duration: number;
  year: number;
  rating: number;
  image: string;

  constructor(
    title: string,
    description: string,
    duration: number,
    year: number,
    rating: number,
    image: string
  ) {
    this.title = title;
    this.description = description;
    this.duration = duration;
    this.year = year;
    this.rating = rating;
    this.image = image;
  }
}
