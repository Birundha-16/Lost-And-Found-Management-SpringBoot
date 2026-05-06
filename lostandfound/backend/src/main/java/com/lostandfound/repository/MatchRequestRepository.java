package com.lostandfound.repository;

import com.lostandfound.model.MatchRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MatchRequestRepository extends JpaRepository<MatchRequest, Long> {
    Optional<MatchRequest> findByRequestId(String requestId);
    List<MatchRequest> findByStatus(String status);
}
