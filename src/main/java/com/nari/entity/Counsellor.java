package com.nari.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Counsellor {

	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	private Integer counsellorId;
	
	private String name;
	
	@Email
	@NotNull
	private String email;
	
	private String password;
	
	private Long phno;
	
	@CreationTimestamp
	@Column(updatable=false)
	private LocalDateTime createdDate;
	
	@UpdateTimestamp
	@Column(insertable=false)
	private LocalDateTime updatedDate;
	
}
