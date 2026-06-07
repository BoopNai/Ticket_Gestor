package com.taller.tickets.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombres;
    private String tipo;
    private String descripcion;
    private String prioridad;
    private String estado;

    public Ticket () {

    }
    public Ticket (Long id, String nombres, String tipo, String descripcion, String prioridad, String estado) {
       this.id = id;
       this.nombres = nombres;
       this.tipo = tipo;
       this.prioridad = prioridad;
       this.descripcion = descripcion;
       this.estado = estado;
    }
    // LOS GETTERS AND SETTERS SIRVEN PARA OBTENER Y PONER DATOS DE CADA ATRIBUTO
    // SIRVEN PARA PONERLOS EN OTRAS CLASES


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
// _______________________________________________
    public String getNombre() {
        return nombres;
    }
    public void setNombre(String nombres) {
        this.nombres = nombres;
    }
// ________________________________________________
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
// _______________________________________________
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
// _______________________________________________
    public String getPrioridad() {
        return prioridad;
    }
    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }
// _______________________________________________
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
// _______________________________________________

}