package com.lostandfound.service;

import com.lostandfound.model.MatchRequest;
import com.lostandfound.repository.MatchRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class MatchRequestService {

    @Autowired
    private MatchRequestRepository matchRequestRepository;

    private static final AtomicInteger requestCounter = new AtomicInteger(1);

    public MatchRequestService(MatchRequestRepository matchRequestRepository) {
        this.matchRequestRepository = matchRequestRepository;
        requestCounter.set((int) matchRequestRepository.count() + 1);
    }

    public MatchRequest createRequest(String lostItemId, String foundItemId, String requesterId) {
        MatchRequest request = new MatchRequest(lostItemId, foundItemId, requesterId);
        request.setRequestId("REQ" + String.format("%03d", requestCounter.getAndIncrement()));
        return matchRequestRepository.save(request);
    }

    public List<MatchRequest> findPendingRequests() {
        return matchRequestRepository.findByStatus("PENDING");
    }

    public Optional<MatchRequest> findByRequestId(String requestId) {
        return matchRequestRepository.findByRequestId(requestId);
    }

    public List<MatchRequest> getAllRequests() {
        return matchRequestRepository.findAll();
    }

    public MatchRequest updateStatus(String requestId, String status) {
        MatchRequest request = matchRequestRepository.findByRequestId(requestId)
            .orElseThrow(() -> new RuntimeException("Request not found"));
        request.setStatus(status);
        return matchRequestRepository.save(request);
    }

    public long countRequests() { return matchRequestRepository.count(); }
}
