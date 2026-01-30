package com.nari.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
public class Enquiry {

	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
    private Integer enquiryId;
	
	private String studentName;
	
	private Long studentPhno;
	
	private String classMode;
	
	private String status;
	
	@JoinColumn(name="counsellorId")
	@ManyToOne
	private Counsellor counsellor;
	
	@JoinColumn(name="courseId")
	@ManyToOne
	private Course course;
	
	@CreationTimestamp
	@Column(updatable=false)
	private LocalDateTime createdDate;
	
	@UpdateTimestamp
	@Column(insertable=false)
	private LocalDateTime updatedDate;
	
}
