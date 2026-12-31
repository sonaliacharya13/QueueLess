
package com.queueless.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
    name = "service_queues",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"service_id", "queue_date"}
        )
    }
)
public class ServiceQueue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_id", nullable = false)
    private Service service;

    @Column(name = "queue_date", nullable = false)
    private LocalDate queueDate;

    @Column(nullable = false)
    private boolean active = true;

    @OneToMany(mappedBy = "queue")
    private List<QueueTicket> tickets = new ArrayList<>();

    public ServiceQueue() {
    }

    public Long getId() {
        return id;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public LocalDate getQueueDate() {
        return queueDate;
    }

    public void setQueueDate(LocalDate queueDate) {
        this.queueDate = queueDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public List<QueueTicket> getTickets() {
        return tickets;
    }
}