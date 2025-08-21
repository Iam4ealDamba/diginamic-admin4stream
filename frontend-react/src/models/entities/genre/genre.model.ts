export class GenreOneModel {
  id: number;
  name: string;
  constructor(id: number, name: string) {
    this.id = id;
    this.name = name;
  }
}

export class GenreCreateModel {
  name: string;
  constructor(name: string) {
    this.name = name;
  }
}
