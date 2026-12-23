package com.tripsync.trip.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.tripsync.common.entity.BaseEntity;
import com.tripsync.trip.enums.TripStatus;
import com.tripsync.user.entity.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@Table(name = "trips")
public class Trip extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long tripId;

	@Column(nullable = false, length = 150)
	private String tripTitle;

	@Column(nullable = false, length = 150)
	private String tripDestination;

	@Column(length = 1000)
	private String tripDescription;

	@Column(nullable = false)
	private LocalDate tripStartDate;

	@Column(nullable = false)
	private LocalDate tripEndDate;

	@Column(precision = 12, scale = 2)
	private BigDecimal tripBudget;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private TripStatus tripStatus = TripStatus.PLANNED;

	// lazy - fetch type lazy aslya mule trip sobat nehmi user cha details bhetnar nhi,
	// jevha pahije tevha ch bhetel
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "trip_user_id", nullable = false)
	private User tripUser;

}
