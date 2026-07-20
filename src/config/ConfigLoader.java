package config;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ConfigLoader {

    public static List<String> loadWebsites() {
        List<String> websites = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("config.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (!line.isEmpty()) {
                    websites.add(line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading config.txt");
        }

        return websites;
    }
}