package co.edu.uniandes.csw.mueblesdelosalpes.dto;

import java.io.Serializable;

/**
 * Representa una oferta sobre un mueble.
 */
public class Oferta implements Serializable {
    
    private Long id;
    private Long referenciaMueble;   // Referencia del mueble al que aplica la oferta
    private double precioOferta;      // Precio especial en oferta
    private String descripcion;

    public Oferta() {
    }

    public Oferta(Long id, Long referenciaMueble, double precioOferta, String descripcion) {
        this.id = id;
        this.referenciaMueble = referenciaMueble;
        this.precioOferta = precioOferta;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getReferenciaMueble() {
        return referenciaMueble;
    }

    public void setReferenciaMueble(Long referenciaMueble) {
        this.referenciaMueble = referenciaMueble;
    }

    public double getPrecioOferta() {
        return precioOferta;
    }

    public void setPrecioOferta(double precioOferta) {
        this.precioOferta = precioOferta;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}