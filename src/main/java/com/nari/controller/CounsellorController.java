package com.nari.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nari.dto.DashboardResponseDto;
import com.nari.entity.Counsellor;
import com.nari.service.CounsellorService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class CounsellorController {
	
    @Autowired
    private CounsellorService counsellorService;
	
	@GetMapping("/")
	public String getLoginForm(Model model) {
		Counsellor cobj = new Counsellor();
		model.addAttribute("counsellor", cobj);
		
		return "index";
	}
	
	
	@PostMapping("/login")
	public String login(Counsellor counsellor,Model model,HttpServletRequest request) {
		
		Counsellor c = counsellorService.login(counsellor.getEmail(), counsellor.getPassword());
		
		if(c == null) {
			model.addAttribute("emsg", "Invalid Credentials");
	        return "index"; 
		}
		else {
			HttpSession session = request.getSession(true);
			session.setAttribute("CID", c.getCounsellorId());
			session.setAttribute("CNAME", c.getName());
			return "redirect:dashboard";
		}  
	}
	
	@GetMapping("/dashboard")
	public String dashBoard(Model model,HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		Integer cid = (Integer)session.getAttribute("CID");
		
		DashboardResponseDto dashboardInfoDto = counsellorService.getDashboardInfo(cid);
		model.addAttribute("dashboardInfo",dashboardInfoDto);
		return "dashboard";
	}
	
	@GetMapping("/logout")
	public String logout(Model model,HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.invalidate();
		return "redirect:/";
		
	}
	
	
	@GetMapping("/register")
    public String register(Model model) {
		Counsellor cobj = new Counsellor();
        model.addAttribute("counsellor", cobj);
        return "register";
    }

    @PostMapping("/register")
    public String handleRegistation(Counsellor counsellor, Model model) {
    	
    	if(!counsellorService.isEmailUnique(counsellor.getEmail())) {
    		model.addAttribute("emsg","Duplicate Email found." );
    	}
    	else {
    		Boolean register = counsellorService.register(counsellor);
    		if(register) {
    			model.addAttribute("smsg", "Register succesfully, please login");
    		}
    		else {
    			model.addAttribute("emsg", "Registation failed, try again");
    		}
    	}
    	return "register";
    }
    
}
