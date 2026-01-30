package com.nari.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.thymeleaf.util.StringUtils;

import com.nari.dto.EnqFilterRequestDto;
import com.nari.dto.EnquiryDto;
import com.nari.entity.Counsellor;
import com.nari.entity.Course;
import com.nari.entity.Enquiry;
import com.nari.repository.CounsellorRepo;
import com.nari.repository.CourseRepo;
import com.nari.repository.EnquiryRepo;

@Service
public class EnquiryServiceImpl implements EnquiryService{
	
	@Autowired
	private EnquiryRepo enquiryRepo;
	
	@Autowired
	private CounsellorRepo counsellorRepo;
	
	@Autowired
	private CourseRepo courseRepo;
	
	
	
	@Override
	public Boolean addEnquiry(EnquiryDto enquiryDto, Integer CounsellorId) {
		
		Counsellor counsellor = counsellorRepo.findById(CounsellorId).orElseThrow();
		
		Course course = courseRepo.findById(enquiryDto.getCourseId()).orElseThrow();
		
		Enquiry entity = new Enquiry();
		
		BeanUtils.copyProperties(enquiryDto, entity);
		
		entity.setCounsellor(counsellor);
		entity.setCourse(course);
		
		Enquiry savedEnq = enquiryRepo.save(entity);
		
		return savedEnq.getEnquiryId() != null;
	}
	
	
	@Override
	public List<Enquiry> getAllEnquiry(Integer counsellorId) {
		return enquiryRepo.findByCounsellorCounsellorId(counsellorId);
	}
	
	@Override
	public List<Enquiry> getEnquiriesWithFliter(EnqFilterRequestDto filterRequestDto, Integer counsellorId) {
		
		Enquiry entity = new Enquiry();
		
		Counsellor counsellor = counsellorRepo.findById(counsellorId).orElseThrow();
		entity.setCounsellor(counsellor);
		
		if(!StringUtils.isEmpty(filterRequestDto.getClassMode())) {
			entity.setClassMode(filterRequestDto.getClassMode());
		}
		
		if(!StringUtils.isEmpty(filterRequestDto.getStatus())) {
			entity.setStatus(filterRequestDto.getStatus());
		}
		if(filterRequestDto.getCourseId()!=null && filterRequestDto.getCourseId()>0) {
			Course course = courseRepo.findById(filterRequestDto.getCourseId()).orElseThrow();
			entity.setCourse(course);
		}
		return enquiryRepo.findAll(Example.of(entity));
	}
	
	@SuppressWarnings("deprecation")
	@Override
	public Enquiry getEnquiryById(Integer enquiryId) {
		return enquiryRepo.getById(enquiryId);
	}
	
	@Override
	public Boolean updateEnquiry(EnquiryDto enquiryDto) {
		Optional<Enquiry> byId = enquiryRepo.findById(enquiryDto.getEnquiryId());
		if(byId.isPresent()) {
			Enquiry enquiry = byId.get();
			
			enquiry.setStudentName(enquiryDto.getStudentName());
			enquiry.setStudentPhno(enquiryDto.getStudentPhno());
			enquiry.setStatus(enquiryDto.getStatus());
			enquiryRepo.save(enquiry);
			return true;
		}
		return false;
	}

	

	
}


