Pour intégrer Meilisearch avec vos entités `Movie`, `Genre` et `TVShow` dans votre projet Spring Boot, voici les étapes principales :

**1. Ajouter la dépendance Meilisearch à votre `pom.xml` :**
```xml
<dependency>
    <groupId>com.meilisearch.sdk</groupId>
    <artifactId>meilisearch-java</artifactId>
    <version>0.11.1</version>
</dependency>
```

**2. Créer un service Meilisearch pour l’indexation :**
Ce service gérera la connexion et l’indexation des entités.

```java
package fr.iamdamba.admin4stream.services;

import com.meilisearch.sdk.Client;
import com.meilisearch.sdk.Index;
import org.springframework.stereotype.Service;

@Service
public class MeiliSearchService {
    private final Client client;

    public MeiliSearchService() {
        this.client = new Client("http://localhost:7700", "VOTRE_CLE_API");
    }

    public void addDocument(String indexName, Object document) throws Exception {
        Index index = client.index(indexName);
        index.addDocuments(document);
    }
}
```

**3. Adapter vos entités pour l’indexation :**
Assurez-vous que vos entités (ou DTOs) sont sérialisables en JSON.

**4. Indexer lors de la création ou mise à jour :**
Dans vos services `MovieService`, `GenreService`, `TVShowService`, appelez le service Meilisearch après chaque ajout ou modification.

Exemple pour un film :
```java
@Autowired
private MeiliSearchService meiliSearchService;

public MovieOneDTO save(MovieCreateDTO newEntity) {
    // ... logique d’enregistrement
    meiliSearchService.addDocument("movies", movieEntity);
    // ...
}
```

**5. Rechercher dans Meilisearch :**
Ajoutez une méthode pour interroger Meilisearch selon vos besoins.

```java
public String search(String indexName, String query) throws Exception {
    Index index = client.index(indexName);
    return index.search(query).getHits().toString();
}
```

**Résumé :**
- Ajoutez la dépendance Meilisearch.
- Créez un service pour gérer l’indexation.
- Appelez ce service dans vos services métier lors des ajouts/mises à jour.
- Utilisez Meilisearch pour la recherche rapide sur vos entités.

Adaptez les noms d’index (`movies`, `genres`, `tvshows`) selon vos besoins.