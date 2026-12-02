package org.example;

import java.util.Date;

public class suscripcion {

    private usuario usuario;
    private String tiposuscripcion;
    private double costo;
    private Date fechaInicio;
    private Date fechaFin;

    public suscripcion(usuario usuario, String tiposuscripcion, double costo, Date fechaInicio, Date fechaFin) {
        this.usuario = usuario;
        this.tiposuscripcion = tiposuscripcion;
        this.costo = costo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(usuario usuario) {
        this.usuario = usuario;
    }

    public String getTiposuscripcion() {
        return tiposuscripcion;
    }

    public void setTiposuscripcion(String tiposuscripcion) {
        this.tiposuscripcion = tiposuscripcion;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    @Override
    public String toString() {
        return "suscripcion{" +
                "usuario=" + usuario.nombre +
                ", tiposuscripcion='" + tiposuscripcion + '\'' +
                ", costo=" + costo +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                '}';
    }

    public static void main(String[] args) {

    }
}
