package network;

import java.net.InetAddress;//Imports Java's networking class.

public class DNSResolver {

    public static String resolve(String domain) {
        try {
            InetAddress address = InetAddress.getByName(domain);
            return address.getHostAddress();
        } catch (Exception e) {
            return "DNS Resolution Failed";
        }
    }
}