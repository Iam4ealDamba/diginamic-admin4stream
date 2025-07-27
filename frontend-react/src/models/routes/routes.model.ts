export const apiRoutes = {
  auth: {
    login: "/auth/login",
    register: "/auth/register",
    me: "/auth/me",
    refresh: "/auth/refresh",
    updatePassword: "/auth/update-password",
  },
  movies: {
    base: "/movies",
    search: "/movies/search",
  },
  shows: {
    base: "/shows",
    search: "/shows/search",
  },
  seasons: {
    base: "/seasons",
    search: "/seasons/search",
  },
  episodes: {
    base: "/episodes",
    search: "/episodes/search",
  },
  members: {
    base: "/members",
    search: "/members/search",
  },
  subscribers: {
    base: "/subscribers",
    search: "/subscribers/search",
  },
  genres: {
    base: "/genres",
    search: "/genres/search",
  },
};
