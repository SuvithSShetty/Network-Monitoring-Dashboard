package network;

public class LatencyChecker {

    public static long measure(String website) {

        long start = System.currentTimeMillis();

        HealthChecker.check(website);

        long end = System.currentTimeMillis();

        return end - start;
    }
}