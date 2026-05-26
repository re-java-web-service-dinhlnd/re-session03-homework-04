package com.re.entity;

import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

@JacksonXmlRootElement(namespace = "Student")
public class Student {
    private String studentCode;
    private String fullName;
    private Double averageScore;

    public Student(String studentCode, String fullName, Double averageScore) {
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.averageScore = averageScore;
    }

    public Student() {
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(Double averageScore) {
        this.averageScore = averageScore;
    }
}
