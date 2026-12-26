package io.github.natibogale.ticketrush.event;

public record EventResponse(Long id, String name, int totalTickets, int ticketsLeft) {

    static EventResponse from(Event event) {
        return new EventResponse(event.getId(), event.getName(),
                event.getTotalTickets(), event.getTicketsLeft());
    }
}