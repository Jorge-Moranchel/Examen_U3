package com.example.ExamenU3.service;

import com.example.ExamenU3.model.Report;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class ReportService {
    private final Map<String, Report> reports;
    public ReportService() {
        reports = new HashMap<>();
    }

}
