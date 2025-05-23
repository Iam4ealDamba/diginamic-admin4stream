package fr.iamdamba.admin4stream.initializer.mock;

import fr.iamdamba.admin4stream.entities.*;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.utils.DataUtils;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MockDataFactory {

    public static MemberEntity member(String username, RoleEnum role) {
        return MemberEntity.builder().username(username).firstName("John").lastName("Doe").email(username + "@admin.com").password("securepassword").role(role).build();
    }

    public static SubscriberEntity subscriber(String username) {
        return SubscriberEntity.builder().username(username).email(username + "@user.com").password("userpassword").avatar("https://placehold.co/100x100").role(RoleEnum.SUBSCRIBER).build();
    }

    public static List<GenreEntity> genreList() throws IOException {
        JSONArray genresJson = DataUtils.getJsonArrayFromResource("/medias/mock-genres.json");

        List<GenreEntity> genres = new ArrayList<>();
        for (int i = 0; i < genresJson.length(); i++) {
            JSONObject m = genresJson.getJSONObject(i);
            genres.add(GenreEntity.builder().name(m.getString("name")).build());
        }

        return genres;
    }

    public static List<MovieEntity> movieList(List<GenreEntity> availableGenres) throws IOException {
        JSONArray moviesJson = DataUtils.getJsonArrayFromResource("/medias/mock-movies.json");

        List<MovieEntity> movies = new ArrayList<>();
        for (int i = 0; i < moviesJson.length(); i++) {
            JSONObject m = moviesJson.getJSONObject(i);
            List<GenreEntity> genres = m.getJSONArray("genres").toList().stream().map(Object::toString).map(name -> availableGenres.stream().filter(g -> g.getName().equals(name)).findFirst().orElse(null)).filter(Objects::nonNull).collect(Collectors.toList());

            movies.add(MovieEntity.builder().title(m.getString("title")).description(m.getString("description")).duration(m.getInt("duration")).year(m.getInt("year")).rating(m.getDouble("rating")).image(m.getString("image")).relatedGenreEntities(genres).build());
        }

        return movies;
    }

    public static List<ShowEntity> showList(List<GenreEntity> availableGenres) throws IOException {
        JSONArray showJson = DataUtils.getJsonArrayFromResource("/medias/mock-tvshows.json");

        List<ShowEntity> shows = new ArrayList<>();
        for (int i = 0; i < showJson.length(); i++) {
            JSONObject s = showJson.getJSONObject(i);
            List<GenreEntity> genres = s.getJSONArray("genres").toList().stream().map(Object::toString).map(name -> availableGenres.stream().filter(g -> g.getName().equals(name)).findFirst().orElse(null)).filter(Objects::nonNull).collect(Collectors.toList());

            shows.add(ShowEntity.builder().title(s.getString("title")).description(s.getString("description")).duration(s.getInt("duration")).year(s.getInt("year")).rating(s.getDouble("rating")).image(s.getString("image")).relatedGenreEntities(genres).build());
        }

        return shows;
    }

    public static List<SeasonEntity> seasonsForShow(ShowEntity show) throws IOException {
        JSONArray showJson = DataUtils.getJsonArrayFromResource("/medias/mock-tvshows.json");

        List<SeasonEntity> seasons = new ArrayList<>();
        for (int i = 0; i < showJson.length(); i++) {
            JSONObject s = showJson.getJSONObject(i);
            if (s.getString("title").equals(show.getTitle())) {
                JSONArray seasonsJson = s.getJSONArray("seasons");
                for (int j = 0; j < seasonsJson.length(); j++) {
                    JSONObject seasonJson = seasonsJson.getJSONObject(j);
                    seasons.add(SeasonEntity.builder().number(seasonJson.getInt("number")).title(seasonJson.getString("title")).description(seasonJson.getString("description")).showEntity(show).build());
                }
            }
        }

        return seasons;
    }

    public static List<EpisodeEntity> episodesForSeason(SeasonEntity season) throws IOException {
        JSONArray showJson = DataUtils.getJsonArrayFromResource("/medias/mock-tvshows.json");

        List<EpisodeEntity> episodes = new ArrayList<>();
        for (int i = 0; i < showJson.length(); i++) {
            JSONObject s = showJson.getJSONObject(i);
            JSONArray seasonsJson = s.getJSONArray("seasons");
            for (int j = 0; j < seasonsJson.length(); j++) {
                JSONObject seasonJson = seasonsJson.getJSONObject(j);
                if (seasonJson.getInt("number") == season.getNumber() && s.getString("title").equals(season.getShowEntity().getTitle())) {
                    JSONArray episodesJson = seasonJson.getJSONArray("episodes");
                    for (int k = 0; k < episodesJson.length(); k++) {
                        JSONObject episodeJson = episodesJson.getJSONObject(k);
                        episodes.add(EpisodeEntity.builder().title(episodeJson.getString("title")).description(episodeJson.getString("description")).duration(episodeJson.getInt("duration")).year(episodeJson.getInt("year")).rating(episodeJson.getDouble("rating")).image(episodeJson.getString("image")).seasonEntity(season).build());
                    }
                }
            }
        }

        return episodes;
    }
}
