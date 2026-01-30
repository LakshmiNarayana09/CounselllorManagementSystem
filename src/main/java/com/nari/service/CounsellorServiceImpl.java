package com.nari.service;

import java.util.List;

import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nari.dto.DashboardResponseDto;
import com.nari.entity.Counsellor;
import com.nari.entity.Enquiry;
import com.nari.repository.CounsellorRepo;
import com.nari.repository.EnquiryRepo;

@Service
public class CounsellorServiceImpl implements CounsellorService {

	@Autowired
	private CounsellorRepo counsellorRepo;
	
	@Autowired
	private EnquiryRepo enquiryRepo;

	@Override
	public Boolean register(Counsellor counsellor) {
		Counsellor savedCounsellor = counsellorRepo.save(counsellor);
		if(savedCounsellor.getCounsellorId() != null) {
			return true;
		}
		return false;
	}

	

	@Override
	public Boolean isEmailUnique(String email) {
		Optional<Counsellor> byEmail = counsellorRepo.findByEmail(email);
		if(byEmail.isPresent()) {
			return false;
		}
		return true;
	}

	@Override
	public Counsellor login(String email, String password) {
		Optional<Counsellor> byEmailAndPassword = counsellorRepo.findByEmailAndPassword(email, password);
		if(byEmailAndPassword.isPresent()) {
			return byEmailAndPassword.get();
		}
		return null;
	}

	@Override
	public DashboardResponseDto getDashboardInfo(Integer counsellerId) {
		
		List<Enquiry> enquiryList = enquiryRepo.findByCounsellorCounsellorId(counsellerId);
		
		int totalEnqs = enquiryList.size();
		
		/*Map<String,Long> statusWiseMap= enquiryList.stream()
				.collect(Collectors.groupingBy(
						  Enquiry::getStatus,Collectors.counting()
						));
		*/
		Map<String, Long> statusWiseMap = enquiryList.stream()
		            .collect(Collectors.groupingBy(
		                    e -> Optional.ofNullable(e.getStatus()).orElse("UNKNOWN"),
		                    Collectors.counting()
		            ));
	
		int openCnt = statusWiseMap.getOrDefault("OPEN", 0l).intValue();
		
		int enrolledCnt = statusWiseMap.getOrDefault("ENROLLED", 0l).intValue();
		
		int lostCnt = statusWiseMap.getOrDefault("LOST", 0l).intValue();
		
		DashboardResponseDto dto = DashboardResponseDto.builder()
				.totalEnqs(totalEnqs)
				.openEnqs(openCnt)
				.enrolledEnqs(enrolledCnt)
				.lostEnqs(lostCnt)
				.build();
		
		return dto;
	}

	

}






