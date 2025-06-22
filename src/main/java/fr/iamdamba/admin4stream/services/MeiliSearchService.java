package fr.iamdamba.admin4stream.services;

import com.meilisearch.sdk.Client;
import com.meilisearch.sdk.Config;
import com.meilisearch.sdk.Index;
import com.meilisearch.sdk.model.DocumentQuery;
import com.meilisearch.sdk.SearchRequest;
import com.meilisearch.sdk.model.SearchResult;
import com.meilisearch.sdk.model.TaskInfo;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@PropertySource("classpath:application.properties")
public class MeiliSearchService {
    private String host;
    private String masterKey;
    private Client client;

    /**
     * Initialize the MeiliSearch client
     */
    public MeiliSearchService(@Value("${meilisearch.host}") String host, @Value("${meilisearch.master-key}") String masterKey) {
        this.host = host;
        this.masterKey = masterKey;

        try {
            Config config = new Config(host, masterKey);
            this.client = new Client(config);
            // Test the connection
            this.client.health();
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize MeiliSearch client: " + e.getMessage(), e);
        }
    }

    /**
     * Create an index
     *
     * @param indexName the name of the index
     */
    public void createIndex(String indexName, String[] sortable, String[] filterable) throws Exception {
        Arrays.stream(client.getIndexes().getResults()).filter(index -> index.getUid().equals(indexName)).findFirst().ifPresentOrElse(
                index -> {
                    // Index already exists
                    System.out.println("Index " + indexName + " already exists.");
                },
                () -> {
                    // Create the index
                    client.createIndex(indexName, "id");
                }
        );

        // Set the index settings
        Index index = client.index(indexName);
        index.updateSortableAttributesSettings(new String[]{"id", "title", "year", "rating"});
        index.updateFilterableAttributesSettings(new String[]{"relatedGenres"});
    }

    /**
     * Reset all indexes
     *
     * @throws Exception
     */
    public void resetIndexes(List<String> indexes) throws Exception {
        for (String indexName : indexes) {
            client.deleteIndex(indexName);
        }
    }

    /**
     * Add a document to an index
     *
     * @param indexName
     * @param serializeDoc
     * @throws Exception
     */
    public void addDocument(String indexName, String serializeDoc) throws Exception {
        Index index = client.index(indexName);
        index.addDocuments(serializeDoc);
    }

    /**
     * Search a document in an index
     *
     * @param indexName
     * @param query
     * @param genreToFilter
     * @param limit
     * @param offset
     * @return
     * @throws Exception
     */
    public SearchResult searchDocument(String indexName, String query, String genreToFilter, int limit, int offset) throws Exception {
        Index index = client.index(indexName);
        SearchRequest searchRequest = SearchRequest
                .builder()
                .q(query)
                .sort(new String[]{"id:desc"})
                .offset(offset).limit(limit)
                .build();

        if (!genreToFilter.isEmpty() || !genreToFilter.isBlank()) {
            searchRequest.setFilter(new String[]{"relatedGenres = " + genreToFilter});
        }

        SearchResult searchResult = (SearchResult) index.search(searchRequest);
        return searchResult;
    }

    /**
     * Update a document in an index
     *
     * @param indexName
     * @param serializeDoc
     * @throws Exception
     */
    public void updateDocument(String indexName, String serializeDoc) throws Exception {
        Index index = client.index(indexName);
        JSONArray jsonArray = new JSONArray();
        jsonArray.put(new JSONObject(serializeDoc));
        index.updateDocuments(jsonArray.toString());
    }

    /**
     * Delete a document from an index
     *
     * @param indexName
     * @param id
     * @throws Exception
     */
    public void deleteDocument(String indexName, String id) throws Exception {
        Index index = client.index(indexName);
        index.deleteDocument(id);
    }
}
