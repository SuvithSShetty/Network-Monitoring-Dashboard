package logger;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class FailureLogger {

    public static void log(String website) {

        try {

            FileWriter writer = new FileWriter("failures.txt", true);

            writer.write(LocalDateTime.now() +
                    " : " + website + " is DOWN\n");

            writer.close();

        } catch (IOException e) {

            System.out.println("Unable to write log.");

        }
    }
}