package scheduler;

import config.ConfigLoader;
import logger.FailureLogger;
import model.MonitorResult;
import model.WebsiteStatus;
import network.DNSResolver;
import network.HealthChecker;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MonitorScheduler {

    public static void start() throws InterruptedException {

        List<String> websites = ConfigLoader.loadWebsites();

        while (true) {

            System.out.println("\n=================================================================================");
            System.out.printf("%-20s %-10s %-10s %-12s %-18s%n",
                    "Website", "Status", "Code", "Latency", "IP Address");
            System.out.println("=================================================================================");

            ExecutorService executor = Executors.newFixedThreadPool(websites.size());

            for (String domain : websites) {

                executor.submit(() -> {

                    String website = "https://" + domain;

                    String ip = DNSResolver.resolve(domain);
                    MonitorResult result = HealthChecker.check(website);

                    int statusCode = result.statusCode;
                    long latency = result.latency;

                    boolean isDown = (statusCode == -1);

                    Boolean previous = WebsiteStatus.previousStatus.get(domain);

                    if (isDown && (previous == null || !previous)) {
                        FailureLogger.log(domain);
                    }

                    WebsiteStatus.previousStatus.put(domain, isDown);

                    String status = isDown ? "DOWN" : "UP";

                    synchronized (System.out) {
                        System.out.printf("%-20s %-10s %-10d %-12d %-18s%n",
                                domain,
                                status,
                                statusCode,
                                latency,
                                ip);
                    }
                });
            }

            executor.shutdown();
            executor.awaitTermination(30, TimeUnit.SECONDS);

            System.out.println("=================================================================================");
            System.out.println("Refreshing in 10 seconds...\n");

            Thread.sleep(10000);
        }
    }
}