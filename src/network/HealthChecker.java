package network;

import model.MonitorResult;

import java.net.HttpURLConnection;
import java.net.URL;

public class HealthChecker {

    public static MonitorResult check(String website) {

        try {

            long start = System.currentTimeMillis();

            URL url = new URL(website);

            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);

            int statusCode = connection.getResponseCode();

            long end = System.currentTimeMillis();

            long latency = end - start;

            return new MonitorResult(statusCode, latency);

        } catch (Exception e) {

            return new MonitorResult(-1, -1);

        }
    }
}