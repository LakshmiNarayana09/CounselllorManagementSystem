package com.nari.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nari.dto.EnqFilterRequestDto;
import com.nari.dto.EnquiryDto;
import com.nari.entity.Enquiry;

public interface EnquiryRepo extends JpaRepository<Enquiry,Integer>{
	
	public List<Enquiry> findByCounsellorCounsellorId(Integer counsellorId);

}