package com.tripsync.trip.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tripsync.trip.entity.TripMember;

public interface TripMemberRepository extends JpaRepository<TripMember, Long> {

	List<TripMember> findByTripId(Long tripId);

	List<TripMember> findByUserId(Long userId);

	Optional<TripMember> findByTripIdAndUserId(Long tripId, Long userId);

	boolean existsByTripIdAndUserId(Long tripId, Long userId);

}
