# To provide default data when your **Spring Boot

** application starts, the best practice is to use a `CommandLineRunner` or `ApplicationRunner`. These are special
Spring components that run
**after the application context is loaded**.

------

## ✅ Use `CommandLineRunner` to Insert Default Data

Here's how to do it cleanly:

### 1. 🏗️ Create a Data Initializer Class

```java

@Component
public class DataInitializer implements CommandLineRunner {

    private final GenreRepository genreRepository;
    private final MemberRepository memberRepository;

    public DataInitializer(GenreRepository genreRepository, MemberRepository memberRepository) {
        this.genreRepository = genreRepository;
        this.memberRepository = memberRepository;
    }

    @Override
    public void run(String... args) {
        // Add default genres
        if (genreRepository.count() == 0) {
            genreRepository.saveAll(List.of(
                    new Genre("Action"),
                    new Genre("Drama"),
                    new Genre("Comedy"),
                    new Genre("Science Fiction")
            ));
        }

        // Add default admin user
        if (memberRepository.count() == 0) {
            Member admin = new Member();
            admin.setUsername("admin");
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setEmail("admin@example.com");
            admin.setPassword("admin123"); // ✅ hash this in production!
            admin.setRole("ADMIN");

            memberRepository.save(admin);
        }
    }
}
```

------

### 3. 🛡️ Optional: Use `@Profile("dev")` for Dev-Only Data

You can limit data initialization to certain profiles:

```java

@Component
@Profile("dev")
public class DataInitializer implements CommandLineRunner {
    // ...
}
```

Then in your `application.yml`:

```yaml
spring:
  profiles:
    active: dev
```

------

## 🧪 When It Runs

- This code will run **once on startup**.
- It checks `repository.count()` to avoid duplicate insertions.
- You can also check by `findByName(...)` or `existsBy...(...)`.

------

## 🧠 Good Practices

- ✅ Always check if data already exists to avoid duplicates.
- 🔐 For users, **always hash passwords** using BCrypt.
- 🧪 Write unit tests to make sure data insertion works in dev/test environments.
- 📦 Use `@Profile` or Spring Config to isolate dev/test/prod environments.

------

# And how can i implement this on my test files ?

------
Great question! To **initialize default data for tests** in your Spring Boot app, you have **several clean ways** to do
it depending on your needs.

---

## ✅ 1. Use `@TestConfiguration` + `@BeforeEach` (Recommended)

Create a special config class only for tests that loads your seed data **before each test** or **once before all**.

### ✅ Example: Test Data Configuration

```java

@TestConfiguration
public class TestDataConfig {

    @Bean
    public CommandLineRunner testDataLoader(GenreRepository genreRepository,
                                            MemberRepository memberRepository) {
        return args -> {
            if (genreRepository.count() == 0) {
                genreRepository.saveAll(List.of(
                        new Genre("Action"),
                        new Genre("Drama")
                ));
            }

            if (memberRepository.count() == 0) {
                Member admin = new Member();
                admin.setUsername("admin");
                admin.setFirstName("Admin");
                admin.setLastName("User");
                admin.setEmail("admin@test.com");
                admin.setPassword("admin123"); // ❗ hash if necessary
                admin.setRole("ADMIN");

                memberRepository.save(admin);
            }
        };
    }
}
```

Then inject it into your test:

```java

@SpringBootTest
@Import(TestDataConfig.class)
class MovieServiceTest {
    // Your tests
}
```

---

## ✅ 2. Use `@Sql` to Load Test Data from SQL File

Put an SQL file in `src/test/resources`:

```sql
-- src/test/resources/test-data.sql
INSERT INTO genre (id, name)
VALUES (1, 'Action'),
       (2, 'Drama');
INSERT INTO member (id, username, email, password, role)
VALUES (1, 'admin', 'admin@test.com', 'pass', 'ADMIN');
```

Then annotate your test class:

```java

@SpringBootTest
@Sql(scripts = "/test-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class GenreServiceTest {
    // Tests with seeded DB
}
```

---

## ✅ 3. Use `@BeforeEach` in the Test Itself

This works for small amounts of test data:

```java

@SpringBootTest
class MovieControllerTest {

    @Autowired
    private GenreRepository genreRepository;

    @BeforeEach
    void setUp() {
        genreRepository.deleteAll();
        genreRepository.save(new Genre("Comedy"));
        genreRepository.save(new Genre("Horror"));
    }

    @Test
    void shouldGetGenres() {
        // ...
    }
}
```

---

## ✅ 4. Use Flyway/Liquibase for Integration Tests (Advanced)

If you're using Flyway or Liquibase, you can:

* Add a `V1__test_data.sql` in `src/test/resources/db/migration`
* Configure `application-test.yml` to run Flyway in the test context

---

## 🧠 Pro Tips

| Scenario                              | Best Tool                                               |
|---------------------------------------|---------------------------------------------------------|
| Simple data                           | `@BeforeEach` or `@Sql`                                 |
| Large structured data                 | `@Sql` or `CommandLineRunner` with `@TestConfiguration` |
| Reuse across tests                    | `@Import(TestDataConfig.class)`                         |
| Realistic integration test (full app) | Use **TestContainers** with `CommandLineRunner`         |

---

Example of Mock Data Factory:

```java
package fr.iamdamba.admin4stream.mock;

import fr.iamdamba.admin4stream.entities.*;
import fr.iamdamba.admin4stream.enums.RoleEnum;

import java.util.List;
import java.util.stream.IntStream;

public class MockDataFactory {

    public static GenreEntity genre(String name) {
        return GenreEntity.builder()
                .name(name)
                .build();
    }

    public static MovieEntity movie(String title, List<GenreEntity> genres) {
        return MovieEntity.builder()
                .title(title)
                .description("Description of " + title)
                .duration(120)
                .year(2024)
                .rating(7.5)
                .image("https://placehold.co/600x400?text=" + title)
                .relatedGenreEntities(genres)
                .build();
    }

    public static ShowEntity show(String title, List<GenreEntity> genres) {
        return ShowEntity.builder()
                .title(title)
                .description("Description of " + title)
                .duration(45)
                .year(2023)
                .rating(8.2)
                .image("https://placehold.co/600x400?text=" + title)
                .relatedGenreEntities(genres)
                .build();
    }

    public static SeasonEntity season(int number, ShowEntity show) {
        return SeasonEntity.builder()
                .number(number)
                .title("Season " + number)
                .description("Description of season " + number)
                .showEntity(show)
                .build();
    }

    public static EpisodeEntity episode(String title, SeasonEntity season) {
        return EpisodeEntity.builder()
                .title(title)
                .description("Episode " + title)
                .duration(45)
                .year(2024)
                .rating(9.0)
                .image("https://placehold.co/400x300?text=" + title)
                .seasonEntity(season)
                .build();
    }

    public static MemberEntity member(String username, RoleEnum role) {
        return MemberEntity.builder()
                .username(username)
                .firstName("John")
                .lastName("Doe")
                .email(username + "@admin.com")
                .password("securepassword")
                .role(role)
                .build();
    }

    public static SubscriberEntity subscriber(String username) {
        return SubscriberEntity.builder()
                .username(username)
                .email(username + "@user.com")
                .password("userpassword")
                .avatar("https://placehold.co/100x100")
                .role(RoleEnum.SUBSCRIBER)
                .build();
    }

    public static List<GenreEntity> genreList() {
        return List.of(
                genre("Action"),
                genre("Drama"),
                genre("Comedy"),
                genre("Sci-Fi"),
                genre("Fantasy")
        );
    }

    public static List<MovieEntity> movieList(List<GenreEntity> genres) {
        return List.of(
                movie("Inception", genres),
                movie("The Matrix", genres),
                movie("Interstellar", genres)
        );
    }

    public static List<ShowEntity> showList(List<GenreEntity> genres) {
        return List.of(
                show("Breaking Bad", genres),
                show("Stranger Things", genres)
        );
    }

    public static List<SeasonEntity> seasonsForShow(ShowEntity show) {
        return IntStream.range(1, 3)
                .mapToObj(i -> season(i, show))
                .toList();
    }

    public static List<EpisodeEntity> episodesForSeason(SeasonEntity season) {
        return IntStream.range(1, 4)
                .mapToObj(i -> episode("Episode " + i, season))
                .toList();
    }
}

```

Example of `DataInitializer`:

```java
package fr.iamdamba.admin4stream.initializer;

import fr.iamdamba.admin4stream.entities.*;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.initializer.mock.MockDataFactory;
import fr.iamdamba.admin4stream.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;
    private final SeasonRepository seasonRepository;
    private final EpisodeRepository episodeRepository;
    private final MemberRepository memberRepository;
    private final SubscriberRepository subscriberRepository;

    @Override
    public void run(String... args) throws Exception {

        // -------------------------
        // 1. Genres
        // -------------------------
        if (genreRepository.count() == 0) {
            List<GenreEntity> genres = MockDataFactory.genreList();
            genreRepository.saveAll(genres);
        }

        List<GenreEntity> savedGenres = genreRepository.findAll();

        // -------------------------
        // 2. Movies
        // -------------------------
        if (movieRepository.count() == 0) {
            List<MovieEntity> movies = MockDataFactory.movieList(savedGenres);
            movieRepository.saveAll(movies);
        }

        // -------------------------
        // 3. Shows, Seasons, Episodes
        // -------------------------
        if (showRepository.count() == 0) {
            List<ShowEntity> shows = MockDataFactory.showList(savedGenres);
            showRepository.saveAll(shows);

            List<SeasonEntity> allSeasons = new ArrayList<>();
            List<EpisodeEntity> allEpisodes = new ArrayList<>();

            for (ShowEntity show : shows) {
                List<SeasonEntity> seasons = MockDataFactory.seasonsForShow(show);
                seasonRepository.saveAll(seasons);
                allSeasons.addAll(seasons);

                for (SeasonEntity season : seasons) {
                    List<EpisodeEntity> episodes = MockDataFactory.episodesForSeason(season);
                    episodeRepository.saveAll(episodes);
                    allEpisodes.addAll(episodes);
                }
            }
        }

        // -------------------------
        // 4. Members
        // -------------------------
        if (memberRepository.count() == 0) {
            List<MemberEntity> members = List.of(
                    MockDataFactory.member("admin", RoleEnum.ADMIN),
                    MockDataFactory.member("manager", RoleEnum.MANAGER),
                    MockDataFactory.member("member", RoleEnum.MEMBER)
            );
            memberRepository.saveAll(members);
        }

        // -------------------------
        // 5. Subscribers
        // -------------------------
        if (subscriberRepository.count() == 0) {
            List<SubscriberEntity> subscribers = List.of(
                    MockDataFactory.subscriber("user1"),
                    MockDataFactory.subscriber("user2")
            );
            subscriberRepository.saveAll(subscribers);
        }
    }
}
```

### ✅ Logic Recap

Section Logic Genres Loaded from genreList(), persisted if DB is empty.

Movies Created using all saved genres, then saved.
Shows For each show: generates 2 seasons.

Seasons For each season: generates 3 episodes.

Members Adds one of each role (ADMIN, MANAGER, MEMBER). Subscribers Adds basic users.

Let me know if you'd like to:

* Add randomized data (e.g. via Faker).

* Encrypt passwords with Spring Security.

* Add logging to the initializer.

* Isolate test profiles so data only loads in dev or test.
