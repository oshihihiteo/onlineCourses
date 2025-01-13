package org.example.courseswebapplication.entity;

import java.util.List;

public class PerformancesWrapper {
    private List<PerformanceDTO> performances;

    public List<PerformanceDTO> getPerformances() {
        return performances;
    }

    public void setPerformances(List<PerformanceDTO> performances) {
        this.performances = performances;
    }
}

