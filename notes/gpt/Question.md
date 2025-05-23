# Question:

---

Votre projet est une application Java basée sur Spring Boot, utilisant Maven comme système de build. Elle gère
l’authentification et l’administration de contenus multimédias (films, séries, saisons, épisodes, membres, abonnés).
Voici le contexte et les spécifications de l’application:

### Backend

* Java 17,
* Spring Boot 3,
* PostgreSQL 13
* MeiliSearch
* Docker

### Frontend

* Angular
* Typescript
* TailwindCSS

## Context

A Streaming platform need a service to manage all their movies, tv shows, tags and subscribers.

They need to manage those media with status (PUBLISHED, DRAFT, ARCHIVED, DELETED)

For all thoses medias, we can attach genres.

Here is the attributes of the media :

### Movies

* id: Long
* title: String
* description: String
* duration: Int
* year: Int
* rating: Double
* cover: String (URL)
* status: String (PUBLISHED, DRAFT, ARCHIVED, DELETED)
* genres: List<Genres>
* trailer: String (URL)

### TV Shows

* id: Long
* title: String
* description: String
* duration: Int
* year: Int
* rating: Double
* cover: String (URL)
* status: String (PUBLISHED, DRAFT, ARCHIVED, DELETED)
* genres: List<Genres>
* trailer: String (URL)
* seasons: List<Seasons>

### Seasons

* id: Long
* number: Int
* episodes: List<Episodes>

### Episodes

* id: Long
* number: Int
* title: String
* description: String
* duration: Int
* cover: String (URL)
* status: String (PUBLISHED, DRAFT, ARCHIVED, DELETED)

### Genres

* id: Long
* name: String

### Subscribers

* id: Long
* name: String
* email: String
* password: String
* username: String
* role: String (SUB)

### Members

* id: Long
* username: String
* firstName: String
* lastName: String
* email: String
* password: String
* role: String (ADMIN, MANAGER, MEMBER)

They also need to be able to have different members working on this service, with some roles and permissions (ADMIN,
MANAGER, MEMBER). These roles are fixed and can't be modified. All subscribers have the role of sub (SUB) and can't be
modified.

All those user need to follow the CRUD principle.

Here is what each user can do :

### Admin

* Can create, read, update and delete all medias
* Can create, read, update and delete all genres
* Can create, read, update and delete all subscribers
* Can create, read, update and delete all members

### Manager

* Can create, read, update and delete all medias
* Can create, read, update and delete all genres
* Can create, read, update and delete all subscribers
* Can create, read, update and delete all members with the role of member (MEMBER)

### Member

* Can create, read and update all medias
* Can create, read and update all genres
* Can create, read and update all subscribers
* Can read all members

### Goal

What i want from you is to help me to implement those features. you can propose to me any solution you think is the best
and modify some of the features if you think it's necessary but only to simplify them. I Want this app to be made
quickly and easily maintainable.

# Response

---

🧪 5. How You Can Proceed
We can now start implementing in this order:

Step 1: Core Models (Entities + Repositories)
✅ Genre, Media (abstract), Movie, TVShow, Season, Episode

✅ Member, Subscriber, with Role enum

Step 2: Authentication
✅ JWT Auth (login, token generation)

✅ Spring Security config per role (ADMIN, MANAGER, MEMBER, SUB)

Step 3: Business Logic
✅ Services for CRUD operations

✅ MeiliSearch sync

Step 4: API Controllers
✅ RESTful endpoints grouped by domain

✅ Use DTOs for input/output

Step 5: Testing & Validation
✅ Write service/unit tests

✅ Use @Valid for request validation