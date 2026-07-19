package com.ats.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "ROLES")
@Data
public class Role {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ROLE_ID")
	Integer roleId;

	@Column(name = "ROLE_NAME", nullable = false, length = 50)
	String roleName;
	@Column(name = "ROLE_DESCRIPTION", nullable = false, length = 256)
	String roleDescription;

	@Column(name = "STATUS", nullable = false)
	char status;

	@Column(name = "CREATED_BY")
	private Integer createdBy;

	@Column(name = "CREATED_DATE")
	private LocalDateTime createdDate;

}
