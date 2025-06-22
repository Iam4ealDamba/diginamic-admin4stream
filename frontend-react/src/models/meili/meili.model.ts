export type MeiliResponseMovieModel<T> = {
  genreToFilter: string;
  hits: T[];
  limit: number;
  offset: number;
  query: string;
  timeTookInMs: number;
  total: number;
};

export type MeiliResponseMembersModel<T> = {
  roleToFilter: string;
  hits: T[];
  limit: number;
  offset: number;
  query: string;
  timeTookInMs: number;
  total: number;
};

export type MeiliResponseShowsModel<T> = {
  roleToFilter: string;
  hits: T[];
  limit: number;
  offset: number;
  query: string;
  timeTookInMs: number;
  total: number;
};

export type MeiliResponseSubscribersModel<T> = {
  roleToFilter: string;
  hits: T[];
  limit: number;
  offset: number;
  query: string;
  timeTookInMs: number;
  total: number;
};
