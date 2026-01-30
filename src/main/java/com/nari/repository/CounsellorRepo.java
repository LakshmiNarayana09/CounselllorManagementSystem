package com.nari.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nari.dto.DashboardResponseDto;
import com.nari.entity.Counsellor;

public interface CounsellorRepo extends JpaRepository<Counsellor,Integer>{

	Optional<Counsellor> findByEmailAndPassword(String email,String password);
	
	Optional<Counsellor> findByEmail(String email);
	

}
