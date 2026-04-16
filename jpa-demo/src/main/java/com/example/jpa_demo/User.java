package com.example.jpa_demo;

import jakarta.persistence.*;

@Entity
@Table(name = "user_info")
public class User {

    @Id
    @Column(name = "id")
    private Integer rollNo;

    @Column(name = "name")
    private String name;

    @Column(name = "mobile_no")
    private String mobileNo;

    @Column(name = "age")
    private Integer age;

    public User() {
    }

    public User(Integer rollNo, String name, String mobileNo, Integer age) {
        this.rollNo = rollNo;
        this.name = name;
        this.mobileNo = mobileNo;
        this.age = age;
    }

    public Integer getRollNo() {
        return rollNo;
    }

    public void setRollNo(Integer rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}