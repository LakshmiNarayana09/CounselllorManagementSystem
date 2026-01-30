package com.nari.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nari.entity.Course;

public interface CourseRepo extends JpaRepository<Course,Integer>{
	

}
