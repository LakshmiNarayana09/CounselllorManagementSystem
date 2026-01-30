package com.nari.service;

import com.nari.dto.DashboardResponseDto;
import com.nari.entity.Counsellor;

public interface CounsellorService {
	
	public Boolean register(Counsellor counsellor);

	public Boolean isEmailUnique(String email);
	
	public Counsellor login(String email,String password);
	
	public DashboardResponseDto getDashboardInfo(Integer counsellerId);

}
