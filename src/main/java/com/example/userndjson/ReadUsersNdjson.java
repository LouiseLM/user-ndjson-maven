
package com.example.userndjson;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.example.userndjson.model.UserRecord;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ReadUsersNdjson {
    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : "users.ndjson";
        ObjectMapper mapper = new ObjectMapper();
        Path p = Paths.get(path);
        try (BufferedReader reader = Files.newBufferedReader(p, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                UserRecord u = mapper.readValue(line, UserRecord.class);
                System.out.printf("#%d %s %s (%s %s) enabled=%s",
                        u.getPersonId(), u.getFirstName(), u.getLastName(),
                        u.getAddress(), u.getStreetNumber(), u.isEnabled());
            }
        } catch (IOException e) {
            throw new RuntimeException("Kunne ikke læse NDJSON: " + e.getMessage(), e);
        }
    }
}
