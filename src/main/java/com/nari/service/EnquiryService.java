package com.nari.service;

import java.util.List;

import com.nari.dto.EnqFilterRequestDto;
import com.nari.dto.EnquiryDto;
import com.nari.entity.Enquiry;

public interface EnquiryService {
	
	public Boolean addEnquiry(EnquiryDto enquiryDto,Integer CounsellorId);
	
	public List<Enquiry> getAllEnquiry(Integer counsellorId);
	
	public List<Enquiry> getEnquiriesWithFliter(EnqFilterRequestDto fliterRequestDto,Integer counsellorId);
	
	public Enquiry getEnquiryById(Integer enquiryId);
	
	public Boolean updateEnquiry(EnquiryDto enquiryDto);
	
	
}
