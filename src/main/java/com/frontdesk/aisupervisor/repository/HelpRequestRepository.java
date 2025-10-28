package com.frontdesk.aisupervisor.repository;

import com.frontdesk.aisupervisor.model.HelpRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HelpRequestRepository extends JpaRepository<HelpRequest, Long> {
    List<HelpRequest> findByStatus(String status);
}
