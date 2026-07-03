package model;

public class MonitorResult {

    public int statusCode;
    public long latency;

    public MonitorResult(int statusCode, long latency) {
        this.statusCode = statusCode;
        this.latency = latency;
    }
}