package com.tripsync.invitation.entity;

import java.time.LocalDateTime;

import com.tripsync.invitation.enums.InvitationStatus;
import com.tripsync.trip.entity.Trip;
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
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "trip_invitation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TripInvitation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long tripInvitationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "trip_id", nullable = false)
	private Trip trip;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_invited_by_id", nullable = false)
	private User userInvitedBy;

	@Column(nullable = false, length = 150)
	private String inviteeEmail;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private TripMemberRole tripMemberRole = TripMemberRole.VIEWER;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private InvitationStatus invitationStatus = InvitationStatus.PENDING;

	@Column(nullable = false)
	private LocalDateTime inviationExpiresAt;

}
