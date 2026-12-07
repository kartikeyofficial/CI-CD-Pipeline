package com.CICD.service;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public void getStudent(){
        System.out.println("""
                {
                    "name":"Sakshi Kumari",
                    "rollNo": 112,
                    "email":"sakshikumari@gmail.com",
                    "course":"CSE+IT"
                }""");
    }

}
