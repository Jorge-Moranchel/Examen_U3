package com.example.ExamenU3.controller;

import com.example.ExamenU3.model.Report;
import com.example.ExamenU3.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController("/report")
public class ReportController {

    private ReportService service;
    public ReportController(ReportService reportService) {
        this.service = reportService;
    }
    @PostMapping("/report")
    public ResponseEntity<Report> addReport(@RequestParam String productName, @RequestParam String problemDescription, @RequestParam Date reportDate) {

    }
    @GetMapping("/{id}"){
        public Optional<Report> getReport(@PathVariable Long id){

        }
    }
}