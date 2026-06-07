package com.taller.tickets.service;

import com.taller.tickets.model.Ticket;
import com.taller.tickets.repository.TicketRepository;
import org.springframework.stereotype.Service;
import java.util.List;

// ESTE EVITA QUE EL CONTROLLER TENGA TODA LA CARGA LÓGICA
    @Service
    public class TicketService {
        private final TicketRepository ticketRepository;

        public TicketService (TicketRepository ticketRepository) {
            this.ticketRepository = ticketRepository;
        }

        public List<Ticket> listarTicket(){
            return ticketRepository.findAll();
        }
        public Ticket registrarTicket (Ticket ticket) {
            if (ticket.getEstado() == null || ticket.getEstado().isBlank()) {
                ticket.setEstado ("Registrado");
            }
            return ticketRepository.save(ticket);
        }
    }
