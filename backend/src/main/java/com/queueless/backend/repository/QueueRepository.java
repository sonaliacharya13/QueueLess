
package com.queueless.backend.repository;

import com.queueless.backend.entity.ServiceQueue;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;

public interface QueueRepository
        extends JpaRepository<ServiceQueue, Long> {

    Optional<ServiceQueue> findByServiceIdAndQueueDate(
        Long serviceId,
        LocalDate queueDate
    );
}