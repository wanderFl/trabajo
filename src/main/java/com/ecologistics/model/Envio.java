package com.ecologistics.model;

/**
 * Modelo de datos para un envío de EcoLogistics S.A.
 * Representa la información básica de un envío: identificador, cliente,
 * dirección y estado.
 */
public class Envio {

    private String idEnvio;
    private String cliente;
    private String direccion;
    private String estado;

    // Constructor vacío
    public Envio() {
    }

    // Constructor completo
    public Envio(String idEnvio, String cliente, String direccion, String estado) {
        this.idEnvio = idEnvio;
        this.cliente = cliente;
        this.direccion = direccion;
        this.estado = estado;
    }

    // Getters y Setters
    public String getIdEnvio() {
        return idEnvio;
    }

    public void setIdEnvio(String idEnvio) {
        this.idEnvio = idEnvio;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Envio{" +
                "idEnvio='" + idEnvio + '\'' +
                ", cliente='" + cliente + '\'' +
                ", direccion='" + direccion + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Envio envio = (Envio) o;
        return idEnvio != null ? idEnvio.equals(envio.idEnvio) : envio.idEnvio == null;
    }

    @Override
    public int hashCode() {
        return idEnvio != null ? idEnvio.hashCode() : 0;
    }
}