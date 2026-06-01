package com.nit.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
@Table(name ="User010")
public class User {

	@Id
	@SequenceGenerator(name ="useseq", sequenceName = "User_Seq", initialValue = 1, allocationSize = 1)
	@GeneratedValue(generator = "usereq" , strategy = GenerationType.SEQUENCE)
	Integer userId;
	
	@NonNull
	@Column(length = 30)
	String UserName;
	
	@NonNull
	@Column(length = 35)
	String email;
	
	@NonNull
	String password;
	
	@NonNull
	@Column(length = 25)
	String country;
	
}

