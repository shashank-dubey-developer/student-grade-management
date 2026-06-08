package com.grades.sgms.dto;

import java.util.List;

public class GpaReportDTO {
    private Long studentId;
    private String studentName;
    private String email;
    private double gpa;
    private int totalCredits;
    private List<CourseGradeDTO> courseGrades;

    public GpaReportDTO() {}
    public GpaReportDTO(Long studentId, String studentName, String email, double gpa, int totalCredits, List<CourseGradeDTO> courseGrades) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.gpa = gpa;
        this.totalCredits = totalCredits;
        this.courseGrades = courseGrades;
    }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public int getTotalCredits() { return totalCredits; }
    public void setTotalCredits(int totalCredits) { this.totalCredits = totalCredits; }
    public List<CourseGradeDTO> getCourseGrades() { return courseGrades; }
    public void setCourseGrades(List<CourseGradeDTO> courseGrades) { this.courseGrades = courseGrades; }

    public static class CourseGradeDTO {
        private String courseName;
        private String courseCode;
        private int credits;
        private Double score;
        private String letterGrade;
        private double gpaPoints;

        public CourseGradeDTO() {}
        public CourseGradeDTO(String courseName, String courseCode, int credits, Double score, String letterGrade, double gpaPoints) {
            this.courseName = courseName;
            this.courseCode = courseCode;
            this.credits = credits;
            this.score = score;
            this.letterGrade = letterGrade;
            this.gpaPoints = gpaPoints;
        }

        public String getCourseName() { return courseName; }
        public void setCourseName(String courseName) { this.courseName = courseName; }
        public String getCourseCode() { return courseCode; }
        public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
        public int getCredits() { return credits; }
        public void setCredits(int credits) { this.credits = credits; }
        public Double getScore() { return score; }
        public void setScore(Double score) { this.score = score; }
        public String getLetterGrade() { return letterGrade; }
        public void setLetterGrade(String letterGrade) { this.letterGrade = letterGrade; }
        public double getGpaPoints() { return gpaPoints; }
        public void setGpaPoints(double gpaPoints) { this.gpaPoints = gpaPoints; }
    }
}
