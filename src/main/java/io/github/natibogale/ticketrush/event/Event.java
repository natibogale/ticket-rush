package io.github.natibogale.ticketrush.event;

import jakarta.persistence.*;


@Entity
@Table (name="events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="name", nullable = false)
    private String name;

    @Column(name="total_tickets", nullable = false)
    private int totalTickets;

    @Column(name="tickets_left", nullable = false)
    private int ticketsLeft;

    @Version
    private Long version;


    protected Event() {
        // JPA only
    }

    public Event(String name, int totalTickets, int ticketsLeft) {
        this.name = name;
        this.totalTickets = totalTickets;
        this.ticketsLeft = ticketsLeft;
    }

    public Event(String name, int totalTickets){
        this.name = name;
        this.totalTickets = totalTickets;
        this.ticketsLeft = totalTickets;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    
    public int getTotalTickets() {
        return totalTickets;
    }

    public int getTicketsLeft() {
        return ticketsLeft;
    }
    
    public Long getVersion() {
        return version;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setTotalTickets(int totalTickets) {
        this.totalTickets = totalTickets;
    }
    
    public void setTicketsLeft(int ticketsLeft) {
        this.ticketsLeft = ticketsLeft;
    }
    
    public void setVersion(Long version) {
        this.version = version;
    }

    @Override
    public String toString() {
        return "Event [id=" + id + ", name=" + name + ", totalTickets=" + totalTickets + ", ticketsLeft=" + ticketsLeft + ", version=" + version + "]";
    }
}