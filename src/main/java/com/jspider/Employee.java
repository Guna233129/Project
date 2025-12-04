package com.jspider;

import jakarta.persistence.*;

@Entity
@Table(name = "emp")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "empno")
    private long empNo;

    @Column(name = "ename",nullable = false)
    private  String empname;

    @Column(name = "email",nullable = false,unique = true)
    private String email;
}
