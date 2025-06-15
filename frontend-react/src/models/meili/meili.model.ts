export type MeiliResponseModel<T> = {
  genreToFilter: string;
  hits: T[];
  limit: number;
  offset: number;
  query: string;
  timeTookInMs: number;
  total: number;
};
