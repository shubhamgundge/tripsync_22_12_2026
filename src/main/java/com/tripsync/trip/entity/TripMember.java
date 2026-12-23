package com.tripsync.trip.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.jpa.convert.threeten.Jsr310JpaConverters.LocalDateConverter;

import com.tripsync.common.entity.BaseEntity;
import com.tripsync.trip.enums.TripMemberRole;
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
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "trip_members", uniqueConstraints = {
		@UniqueConstraint(name = "uk_trip_members_trip_users", columnNames = { "trip_id", "user_id" }) })
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TripMember extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long tripMemberId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "trip_id", nullable = false)
	private Trip trip;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private TripMemberRole tripMemberRole = TripMemberRole.VIEWER;

	@Column(nullable = false)
	private LocalDateTime tripMemberJoinedAt;

}
