package com.example.candidates.dto;

public class MetricsResponse {
    private double averageAge;
    private double stddevAge;
    private long count;

    public double getAverageAge() { return averageAge; }
    public void setAverageAge(double averageAge) { this.averageAge = averageAge; }

    public double getStddevAge() { return stddevAge; }
    public void setStddevAge(double stddevAge) { this.stddevAge = stddevAge; }

    public long getCount() { return count; }
    public void setCount(long count) { this.count = count; }
}
