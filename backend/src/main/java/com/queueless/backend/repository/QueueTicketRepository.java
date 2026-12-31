
package com.queueless.backend.repository;

import com.queueless.backend.entity.QueueTicket;
import com.queueless.backend.entity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QueueTicketRepository
        extends JpaRepository<QueueTicket, Long> {

    List<QueueTicket> findByQueueIdOrderByTokenNumberAsc(
        Long queueId
    );

    List<QueueTicket> findByQueueIdAndStatus(
        Long queueId,
        TicketStatus status
    );

    boolean existsByQueueIdAndUserIdAndStatusIn(
        Long queueId,
        Long userId,
        List<TicketStatus> statuses
    );
}