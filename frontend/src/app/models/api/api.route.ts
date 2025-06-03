const API_URL = 'http://localhost:8090/api';
const MOVIES = `${API_URL}/movies`;
const SHOWS = `${API_URL}/shows`;
const GENRES = `${API_URL}/genres`;
const MEMBERS = `${API_URL}/members`;
const SUBSCRIBERS = `${API_URL}/subscribers`;
const AUTH = `${API_URL}/auth`;

export const APIRoutes = {
  auth: {
    login: `${AUTH}/login`,
    register: `${AUTH}/register`,
  },
  movies: {
    default: `${MOVIES}`,
    search: `${MOVIES}/search`,
  },
  shows: {
    default: `${SHOWS}`,
    search: `${SHOWS}/search`,
  },
  genres: {
    default: `${GENRES}`,
  },
  members: {
    default: `${MEMBERS}`,
    search: `${MEMBERS}/search`,
  },
  subscribers: {
    default: `${SUBSCRIBERS}`,
    search: `${SUBSCRIBERS}/search`,
  },
};
