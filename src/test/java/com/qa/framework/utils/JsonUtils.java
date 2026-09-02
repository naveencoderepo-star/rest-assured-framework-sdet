package com.qa.framework.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class JsonUtils {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <T> List<T> readJsonFile(String filePath, Class<T> clazz) {

        try (InputStream inputStream =
                     JsonUtils.class.getClassLoader()
                             .getResourceAsStream(filePath)) {

            if (inputStream == null) {
                throw new RuntimeException(
                        "JSON file not found: " + filePath
                );
            }

            return objectMapper.readValue(
                    inputStream,
                    objectMapper.getTypeFactory()
                            .constructCollectionType(List.class, clazz)
            );

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to read JSON file: " + filePath,
                    e
            );
        }
    }
}