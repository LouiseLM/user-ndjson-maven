
package com.example.userndjson;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.example.userndjson.model.UserRecord;
import com.example.userndjson.util.PasswordUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

public class App {
    public static void main(String[] args) {
        Config cfg = Config.fromArgs(args);
        List<UserRecord> users = demoUsers();

        // Hash passwords
        List<UserRecord> hashed = new ArrayList<>();
        for (UserRecord u : users) {
            String h = PasswordUtil.hash(u.getPassword(), cfg.cost);
            hashed.add(u.copyWithPassword(h));
        }

        writeNdjson(hashed, cfg.outputPath, cfg.append);
        System.out.printf("Skrev %d brugere til %s (append=%s, cost=%d)",
                hashed.size(), cfg.outputPath, cfg.append, cfg.cost);
    }

    static void writeNdjson(List<UserRecord> users, String outputPath, boolean append) {
        ObjectMapper mapper = new ObjectMapper();
        Path p = Paths.get(outputPath);
        OpenOption[] options = append
                ? new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.APPEND}
                : new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE};

        try (BufferedWriter writer = Files.newBufferedWriter(p, StandardCharsets.UTF_8, options)) {
            for (UserRecord u : users) {
                String json = mapper.writeValueAsString(u);
                writer.write(json);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Kunne ikke skrive NDJSON: " + e.getMessage(), e);
        }
    }

    static List<UserRecord> demoUsers() {
        return Arrays.asList(
                new UserRecord(1, "Anna", "Jensen", "Nørregade", "12", "secret123", true),
                new UserRecord(2, "Jonas", "Larsen", "Øster Allé", "7A", "p@ssw0rd", false),
                new UserRecord(3, "Sara", "Nielsen", "Vestergade", "45", "letmein", true)
        );
    }

    static class Config {
        String outputPath = "users.ndjson";
        boolean append = false;
        int cost = 12;

        static Config fromArgs(String[] args) {
            Config c = new Config();
            for (int i = 0; i < args.length; i++) {
                switch (args[i]) {
                    case "--out" -> {
                        if (i + 1 < args.length) c.outputPath = args[++i];
                    }
                    case "--append" -> c.append = true;
                    case "--cost" -> {
                        if (i + 1 < args.length) {
                            try { c.cost = Integer.parseInt(args[++i]); } catch (NumberFormatException ignore) {}
                        }
                    }
                    default -> {
                    }
                }
                // ignore unknown
                            }
            return c;
        }
    }
}
