package com.nari.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nari.entity.Course;

@Service
public interface CourseService {
	
	public List<Course> getCourses();

}
