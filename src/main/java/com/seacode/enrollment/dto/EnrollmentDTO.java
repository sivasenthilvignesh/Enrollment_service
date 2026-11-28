package com.seacode.enrollment.dto;

public class EnrollmentDTO {
    private String name;
    private String phone;
    private String degree;
    private Integer yearOfPassout;
    private String email;
    private String course;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }
    public Integer getYearOfPassout() { return yearOfPassout; }
    public void setYearOfPassout(Integer yearOfPassout) { this.yearOfPassout = yearOfPassout; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}