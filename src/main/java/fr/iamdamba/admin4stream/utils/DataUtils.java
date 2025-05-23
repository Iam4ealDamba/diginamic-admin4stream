package fr.iamdamba.admin4stream.utils;

import fr.iamdamba.admin4stream.initializer.mock.MockDataFactory;
import org.json.JSONArray;

import java.io.IOException;
import java.io.InputStream;

public class DataUtils {
    public static JSONArray getJsonArrayFromResource(String resourcePath) throws IOException {
        InputStream inputStream = MockDataFactory.class.getResourceAsStream(resourcePath);
        if (inputStream == null) {
            throw new IllegalStateException(resourcePath + " not found");
        }

        String content = new String(inputStream.readAllBytes(), "UTF-8");
        JSONArray data = new JSONArray(content);

        return data;
    }
}
