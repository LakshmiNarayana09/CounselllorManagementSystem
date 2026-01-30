package com.nari.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nari.entity.Course;
import com.nari.repository.CourseRepo;

@Service
public class CourseServiceImpl implements CourseService{

	@Autowired
	private CourseRepo courseRepo;

	@Override
	public List<Course> getCourses() {
		return courseRepo.findAll();
	}

}
