package com.taller.tickets.controller;

import com.taller.tickets.model.Ticket;
import com.taller.tickets.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // RESPONDERÁ DATOS EN FORMATO JSON
    @CrossOrigin(origins = "*") // PERMITE QUE EL FRONTEND SE CONECTE AL BACKEND
@RequestMapping("/api/tickets") // ATIENDE SOLICITUDES GET PARA LISTAR TICKETS
public class TicketController {
    private final TicketService ticketService;
    public TicketController (TicketService ticketService) {
        this.ticketService = ticketService;
    }
    @GetMapping
    public List<Ticket> listarTickets() {
        return ticketService.listarTicket();
    }

    @PostMapping
    public ResponseEntity<Ticket> registrarTicket(@RequestBody Ticket ticket) {
        Ticket nuevoTicket = ticketService.registrarTicket (ticket);
        return new ResponseEntity<>(nuevoTicket, HttpStatus.CREATED);
    }
}
// REQUETSBODY = ATENDERÁ LA PETICIÓN EN FORMATO JSON
// RESPONSEENTITY = PERMITE ______ EN FORMATO HTTP (101 = SE CREÓ CORRECTAMENTE)