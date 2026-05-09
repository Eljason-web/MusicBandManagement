package org.example;

import org.example.collection.MusicBand;
import org.example.collection.MusicBandCollection;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;

public class JsonWriter {
    public void write(MusicBandCollection collection, String filename) throws IOException {
        if (collection == null || filename == null) {
            throw new IllegalArgumentException("Collection and filename required");
        }

        String json = toJson(collection);

        try (OutputStreamWriter writer = new OutputStreamWriter(
                new FileOutputStream(filename),
                StandardCharsets.UTF_8)) {
            writer.write(json);
        }
    }

    private String toJson(MusicBandCollection collection) {
        StringBuilder json = new StringBuilder("\n");
        LinkedHashMap<String, MusicBand> map = collection.getMusicBandLinkedHashMap();
        int count = 0;
        int total = map.size();

        for (var entry : map.entrySet()) {
            String key = escapeJson(entry.getKey());
            MusicBand band = entry.getValue();


            json.append(" \"").append(key).append("\": {\n");
            json.append(" \"id\": ").append(band.getId()).append(",\n");
            json.append(" \"name\": \"").append(escapeJson(band.getName())).append("\",\n");
            json.append(" \"genre\": \"").append(escapeJson(band.getGenre())).append("\",\n");
            json.append(" \"year\": ").append(band.getYear()).append(".\n");
            json.append(" \"members\": ").append(band.getMembers());

            if (++count < total) {
                json.append("\n },\n");
            } else {
                json.append("\n  }\n");
            }
        }
        json.append("}");
        return json.toString();
    }

    private String escapeJson(String value) {
        if (value == null) return "";
        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r","\\r")
                .replace("\t", "\\t");
    }
}
