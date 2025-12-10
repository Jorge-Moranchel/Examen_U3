package com.example.ExamenU3.model;

import java.util.Date;

public class Report {
    private Long id;
    private String productName;
    private String problemDescription;
    private Date ReportDate;

    public Report(Long id, String productName, String problemDescription, Date ReportDate) {
        this.id = id;
        this.productName = productName;
        this.problemDescription = problemDescription;
    }
    public Object getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getProductName() {
        return productName;
    }


}
