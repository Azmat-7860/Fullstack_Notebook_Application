package com.ak.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@Entity
@Table(name = "NOTEBOOK_USERS_TABLE")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class UsersEntity {

	@Id
	@SequenceGenerator(name = "User_seq_gen", initialValue = 1000, allocationSize = 1)
	@GeneratedValue(generator = "User_seq_gen", strategy = GenerationType.SEQUENCE)
	private Integer userId;
	
	@NonNull
	@Column(length = 30)
	private String userName;
	
	@NonNull
	@Column(length = 30)
	private String userEmail;
	
	@NonNull
	@Column(length = 80)
	private String userPassword;
	
	@NonNull
	@Column(length = 10)
	private String userRole;
	
	@NonNull
	private Boolean userStatus = true;// true : active, false : deactive

	// MetaData

	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDateTime updatedAt;
	@Version
	private Integer updateCount;
}
