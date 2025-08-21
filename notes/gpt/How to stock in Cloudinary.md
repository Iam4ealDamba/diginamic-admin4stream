# Using **Cloudinary** to store and serve your media (images, trailers, etc.) is a great choice — it's fast, reliable, and has a generous free tier.

------

## ✅ What You’ll Achieve

- Upload media files (cover images, trailers) from your **Spring Boot** backend.
- Get back a **secure public URL** to store in your PostgreSQL DB.
- Serve that media from Cloudinary's CDN.

------

## 🧰 What You Need

1. A [Cloudinary account](https://cloudinary.com/)
2. Your Cloudinary credentials:
   - `cloud_name`
   - `api_key`
   - `api_secret`

------

## 🚀 Step-by-Step Setup

### 1. Add Cloudinary Java SDK to `pom.xml`

```xml
<dependency>
  <groupId>com.cloudinary</groupId>
  <artifactId>cloudinary-http44</artifactId>
  <version>1.36.0</version>
</dependency>
```

> ✅ If you want Apache HttpClient 5, use `cloudinary-http5`.

------

### 2. Configure Cloudinary as a Spring Bean

```java
@Configuration
public class CloudinaryConfig {

    @Value("${cloudinary.cloud_name}")
    private String cloudName;

    @Value("${cloudinary.api_key}")
    private String apiKey;

    @Value("${cloudinary.api_secret}")
    private String apiSecret;

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
            "cloud_name", cloudName,
            "api_key", apiKey,
            "api_secret", apiSecret,
            "secure", true
        ));
    }
}
```

------

### 3. Set Your Credentials in `application.yml`

```yaml
cloudinary:
  cloud_name: your-cloud-name
  api_key: your-api-key
  api_secret: your-api-secret
```

> 🔒 Make sure this is secured or moved to a secrets manager in production.

------

### 4. Create a Service to Upload Media

```java
@Service
public class CloudinaryService {

    private final Cloudinary cloudinary;

    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    public String uploadFile(MultipartFile file) {
        try {
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(),
                    ObjectUtils.asMap("resource_type", "auto"));
            return uploadResult.get("secure_url").toString();
        } catch (IOException e) {
            throw new RuntimeException("Cloudinary upload failed", e);
        }
    }
}
```

- `"resource_type": "auto"` → detects image, video, raw file, etc.
- You can also set folders, public IDs, transformations, etc.

------

### 5. Create a REST Controller

```java
@RestController
@RequestMapping("/api/media")
public class MediaUploadController {

    private final CloudinaryService cloudinaryService;

    public MediaUploadController(CloudinaryService cloudinaryService) {
        this.cloudinaryService = cloudinaryService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
        String url = cloudinaryService.uploadFile(file);
        return ResponseEntity.ok(Map.of("url", url));
    }
}
```

Now you can POST to `/api/media/upload` with a file, and you’ll get back:

```json
{
  "url": "https://res.cloudinary.com/your-cloud-name/image/upload/v123456789/myfile.jpg"
}
```

Save that URL in your DB, and you’re done.

------

## ✅ Use Case Examples

- Upload cover image for a movie
- Upload trailer (MP4)
- Upload user avatars (subscribers or members)

------

## 🧠 Optional Enhancements

- Add folder structure: `ObjectUtils.asMap("folder", "covers/")`
- Validate file type (e.g., only images or only MP4)
- Generate different versions (e.g., thumbnails using Cloudinary transformations)
- Async processing with a queue if you have a lot of uploads

------

## ➕ Next Steps

Would you like me to:

- Integrate this upload URL with your `Movie` entity logic?
- Add a test endpoint or Swagger doc?
- Add support for replacing and deleting media from Cloudinary?

Let me know and I’ll generate more tailored code.

# How can i delete files from my Spring Boot API

---

To delete files from Cloudinary via your Spring Boot **API**, you need to:

1. Store the **`public_id`** of the uploaded file (not just the URL).
2. Use Cloudinary’s Java SDK to delete it using that `public_id`.

------

## ✅ Step-by-Step: Cloudinary File Deletion

### 1. 🧩 When uploading, get and store `public_id`

Modify your upload method to return/store both the **URL** and the **`public_id`**:

```java
public Map<String, String> uploadFile(MultipartFile file) {
    try {
        Map uploadResult = cloudinary.uploader().upload(file.getBytes(),
                ObjectUtils.asMap("resource_type", "auto"));
        return Map.of(
            "url", uploadResult.get("secure_url").toString(),
            "public_id", uploadResult.get("public_id").toString()
        );
    } catch (IOException e) {
        throw new RuntimeException("Cloudinary upload failed", e);
    }
}
```

Store the `public_id` in your entity (e.g., `Movie.coverPublicId`) along with the URL.

------

### 2. ✅ Implement a Delete Method in Your Service

```java
public void deleteFile(String publicId) {
    try {
        cloudinary.uploader().destroy(publicId, ObjectUtils.asMap(
            "resource_type", "auto"
        ));
    } catch (IOException e) {
        throw new RuntimeException("Cloudinary deletion failed", e);
    }
}
```

------

### 3. ✂️ Create a Controller Endpoint

```java
@DeleteMapping("/delete")
public ResponseEntity<?> deleteFile(@RequestParam String publicId) {
    cloudinaryService.deleteFile(publicId);
    return ResponseEntity.ok("File deleted successfully");
}
```

Call:

```
DELETE /api/media/delete?publicId=cover_images/abc123
```

------

## 🧠 How Do You Get the `public_id`?

You can extract it from the upload response or manually from the URL:

For example:

```
URL: https://res.cloudinary.com/demo/image/upload/v12345/my_folder/filename.jpg
public_id: my_folder/filename
```

⚠️ Don’t include the file extension when deleting. Cloudinary needs only the `public_id`.

------

## 🗂 Optional: Store URL + public_id in Entity

```java
@Entity
public class Movie {
    private String coverUrl;
    private String coverPublicId;
    // ...
}
```

Then when updating or deleting a movie, use `coverPublicId` to remove the file.

------

## ✅ Summary

| Action | Required Info   | Cloudinary Call                      |
| ------ | --------------- | ------------------------------------ |
| Upload | `MultipartFile` | `cloudinary.uploader().upload(...)`  |
| Delete | `public_id`     | `cloudinary.uploader().destroy(...)` |



# Example of a `MovieController` that integrates with **Cloudinary** to:

- Upload a cover image when creating a movie
- Delete the image when deleting the movie

It assumes you already have:

- A `Movie` entity with `coverUrl` and `coverPublicId` fields
- A `MovieRepository`
- Cloudinary configured as shown earlier

------

## ✅ `Movie` Entity

```java
@Entity
public class Movie {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private int duration;
    private int year;
    private double rating;

    private String coverUrl;
    private String coverPublicId;

    private String trailer;
    private String status;

    // Getters and setters
}
```

------

## ✅ `MovieRepository`

```java
@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
}
```

------

## ✅ `CloudinaryService`

```java
@Service
public class CloudinaryService {

    private final Cloudinary cloudinary;

    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    public Map<String, String> uploadFile(MultipartFile file) {
        try {
            Map result = cloudinary.uploader().upload(file.getBytes(),
                    ObjectUtils.asMap("resource_type", "auto"));
            return Map.of(
                "url", result.get("secure_url").toString(),
                "public_id", result.get("public_id").toString()
            );
        } catch (IOException e) {
            throw new RuntimeException("Cloudinary upload failed", e);
        }
    }

    public void deleteFile(String publicId) {
        try {
            cloudinary.uploader().destroy(publicId,
                    ObjectUtils.asMap("resource_type", "auto"));
        } catch (IOException e) {
            throw new RuntimeException("Cloudinary deletion failed", e);
        }
    }
}
```

------

## ✅ `MovieController`

```java
@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieRepository movieRepository;
    private final CloudinaryService cloudinaryService;

    public MovieController(MovieRepository movieRepository, CloudinaryService cloudinaryService) {
        this.movieRepository = movieRepository;
        this.cloudinaryService = cloudinaryService;
    }

    // Create a movie with cover image upload
    @PostMapping
    public ResponseEntity<Movie> createMovie(
            @RequestPart("movie") Movie movie,
            @RequestPart("cover") MultipartFile coverFile
    ) {
        Map<String, String> uploadResult = cloudinaryService.uploadFile(coverFile);
        movie.setCoverUrl(uploadResult.get("url"));
        movie.setCoverPublicId(uploadResult.get("public_id"));

        Movie saved = movieRepository.save(movie);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Delete movie and its Cloudinary cover
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable Long id) {
        Optional<Movie> optional = movieRepository.findById(id);
        if (optional.isEmpty()) return ResponseEntity.notFound().build();

        Movie movie = optional.get();

        // Delete Cloudinary image if present
        if (movie.getCoverPublicId() != null) {
            cloudinaryService.deleteFile(movie.getCoverPublicId());
        }

        movieRepository.delete(movie);
        return ResponseEntity.ok("Movie and cover deleted");
    }

    // Optional: Get all movies
    @GetMapping
    public List<Movie> getAll() {
        return movieRepository.findAll();
    }
}
```

------

## 🧪 Sample `curl` to Test Upload

```bash
curl -X POST http://localhost:8080/api/movies \
  -H "Content-Type: multipart/form-data" \
  -F 'movie={"title":"Inception","description":"Dreams!", "duration":148,"year":2010,"rating":8.8,"status":"PUBLISHED"};type=application/json' \
  -F 'cover=@/path/to/image.jpg'
```

Or test easily with **Postman**: set `movie` as JSON (Content-Type: `application/json`) and `cover` as File.

------

## ✅ What’s Next?

Would you like:

- Update method with optional image replacement?
- Same structure for `TVShow`?
- Role-based security (Admin/Manager/Member) for these endpoints?