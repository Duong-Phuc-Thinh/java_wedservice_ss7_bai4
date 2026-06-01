package com.elearning.service;

import com.elearning.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public String findCourseById(long id) {
        if (id != 1L) {
            throw new ResourceNotFoundException("Course id " + id + " not found");
        }
        return "Spring AOP co ban";
    }
}
