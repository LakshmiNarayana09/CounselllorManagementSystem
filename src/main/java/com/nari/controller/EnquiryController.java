package com.nari.controller;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.nari.dto.EnqFilterRequestDto;
import com.nari.dto.EnquiryDto;
import com.nari.entity.Course;
import com.nari.entity.Enquiry;
import com.nari.service.CounsellorService;
import com.nari.service.CourseService;
import com.nari.service.EnquiryService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;


@Controller
public class EnquiryController {
	
	@Autowired
	private EnquiryService enquiryService;
	
	@Autowired
	private CourseService courseService;
	
	@GetMapping("/enquiry")
	public String enquiryForm(Model model) {
		EnquiryDto enquiryDto = new EnquiryDto();
		model.addAttribute("enquiryDto", enquiryDto);
		model.addAttribute("courses", courseService.getCourses());
		return "add-enq";
	}
	
	@PostMapping("/add")
	public String addEnquiry(@ModelAttribute("enquiryDto") EnquiryDto enquiryDto, Model model,HttpServletRequest request) {
		
		HttpSession session = request.getSession(false);
		Integer cid = (Integer)session.getAttribute("CID");
		
		Boolean status = enquiryService.addEnquiry(enquiryDto, cid);
		if(status) {
			model.addAttribute("smsg", "Enquiry added");
		}
		else {
			model.addAttribute("emsg", "Enquiry not added");
		}
		
		model.addAttribute("courses", courseService.getCourses());
		return "add-enq";
	}
	
	@GetMapping("/view-enquiries")
	public String viewAllEnquiries(Model model,HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		Integer cid = (Integer)session.getAttribute("CID");
		
		model.addAttribute("enquiries", enquiryService.getAllEnquiry(cid));
		model.addAttribute("filterRequestDto", new EnqFilterRequestDto());
		model.addAttribute("courses", courseService.getCourses());
		
		return "view-enqs";
	}
	
	@PostMapping("/filter-enquiries")
	public String viewEnquiries(@ModelAttribute("filterRequestDto") EnqFilterRequestDto filterRequestDto,Model model,HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		Integer cid = (Integer)session.getAttribute("CID");
		
		List<Enquiry> enquiriesWithFliter = enquiryService.getEnquiriesWithFliter(filterRequestDto, cid);
		
		model.addAttribute("enquiries", enquiriesWithFliter);
		model.addAttribute("courses", courseService.getCourses());
		
		return "view-enqs";
	}
	
	@GetMapping("/editEnq")
	public String editEnqiury(@RequestParam("enquiryId")Integer enquiryId,Model model) {
		
		Enquiry enquiryById = enquiryService.getEnquiryById(enquiryId);
		
		EnquiryDto dto = new EnquiryDto();
		BeanUtils.copyProperties(enquiryById, dto);
		dto.setCourseId(enquiryById.getCourse().getCourseId());
		
		model.addAttribute("enquiryDto", dto);
		model.addAttribute("courses", courseService.getCourses());
		
		
		return "add-enq";
	}
	

	
	
}
