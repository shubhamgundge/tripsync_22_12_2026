package com.tripsync.invitation.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tripsync.invitation.entity.TripInvitation;
import com.tripsync.invitation.enums.InvitationStatus;

public interface TripInvitationRepository extends JpaRepository<TripInvitation, Long>{

	List<TripInvitation> findByEmailIgnoreCase(String inviteeEmail);
	
	List<TripInvitation> findByTripId(Long tripId);
	
	Optional<TripInvitation> findByTripInvitationIdAndInviteeEmailIgnoreCase(Long tripInvitationId, String inviteeEmail);
	
	boolean existsByTripIdAndInviteeEmailIgnoreCaseAndInvitationStatus(Long tripId, String inviteeEmail, InvitationStatus invitationStatus);
	
}
