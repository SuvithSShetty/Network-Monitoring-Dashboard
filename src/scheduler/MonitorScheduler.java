package scheduler;

import network.DNSResolver;
import network.HealthChecker;

public class MonitorScheduler {public static void start() throws InterruptedException {

    String[] websites = {
            "nutanix.com",
            "google.com",
            "github.com",
            "oracle.com"
    };

    while (true) {

        System.out.println("\n=================================================================================");
        System.out.printf("%-20s %-10s %-10s %-12s %-18s%n",
                "Website", "Status", "Code", "Latency", "IP Address");
        System.out.println("=================================================================================");

        for (String domain : websites) {

            String website = "https://" + domain;

            String ip = DNSResolver.resolve(domain);
            model.MonitorResult result = HealthChecker.check(website);

            int statusCode = result.statusCode;
            long latency = result.latency;

            boolean isDown = (statusCode == -1);

            Boolean previous = model.WebsiteStatus.previousStatus.get(domain);

            if (isDown && (previous == null || !previous)) {
                logger.FailureLogger.log(domain);
            }

            model.WebsiteStatus.previousStatus.put(domain, isDown);

            String status = isDown ? "DOWN" : "UP";

            System.out.printf("%-20s %-10s %-10d %-12d %-18s%n",
                    domain,
                    status,
                    statusCode,
                    latency,
                    ip);
        }

        System.out.println("=================================================================================");
        System.out.println("Refreshing in 10 seconds...\n");

        Thread.sleep(10000);
    }
}

}