package com.tripsync.user.entity;

import com.tripsync.common.entity.BaseEntity;
import com.tripsync.user.enums.AccountStatus;
import com.tripsync.user.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
// duplicate email database level vr prevent karnyasathi uniqueConstraint use karayche
@Table(name = "users", uniqueConstraints = { @UniqueConstraint(name = "uk_users_email", columnNames = "userEmail") })
@Getter
@Setter
@NoArgsConstructor
public class User extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userId;

	@Column(nullable = false, length = 100)
	private String userFullName;

	@Column(nullable = false, length = 150)
	private String userEmail;

	@Column(nullable = false, name = "user_password_hash", length = 100)
	private String userPasswordHash;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Role userRole = Role.USER;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private AccountStatus userAccountStatus = AccountStatus.ACTIVE;

}
