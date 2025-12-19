package com.example.wbjee_pyq.model;

public class PyqPaper {
    private int year;
    private String paper;
    private String subject;

    public PyqPaper(int year, String paper, String subject) {
        this.year = year;
        this.paper = paper;
        this.subject = subject;
    }

    public int getYear() {
        return year;
    }

    public String getPaper() {
        return paper;
    }

    public String getSubject() {
        return subject;
    }
}
