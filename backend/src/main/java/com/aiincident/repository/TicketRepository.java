
package com.aiincident.repository;

import com.aiincident.model.Ticket;
import com.aiincident.model.TicketCategory;
import com.aiincident.model.TicketPriority;
import com.aiincident.model.TicketStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long>, JpaSpecificationExecutor<Ticket> {

    @Override
    @EntityGraph(attributePaths = {"customer", "assignedAgent", "analysis"})
    Optional<Ticket> findById(Long id);

    @EntityGraph(attributePaths = {"customer", "assignedAgent", "analysis"})
    List<Ticket> findByCustomerId(Long customerId);

    @Override
    @EntityGraph(attributePaths = {"customer", "assignedAgent", "analysis"})
    List<Ticket> findAll(Specification<Ticket> specification);

    long countByStatus(TicketStatus status);

    long countByPriority(TicketPriority priority);

    long countByCategory(TicketCategory category);
}
