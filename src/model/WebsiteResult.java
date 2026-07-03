package model;

public class WebsiteResult {

    public String website;
    public String ip;
    public int statusCode;
    public long latency;
    public String status;

    public WebsiteResult(String website, String ip, int statusCode, long latency, String status) {
        this.website = website;
        this.ip = ip;
        this.statusCode = statusCode;
        this.latency = latency;
        this.status = status;
    }
}