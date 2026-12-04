package peluqueria.peluqueria_sandra_beltran.modelo;

import java.time.LocalDate;
import java.time.LocalTime;

public abstract class Servicio implements Gestionable {

    private String idServicio;
    private String fecha;
    private String hora;
    private Estado estadoServicio;
    private Cliente cliente;

    public Servicio(String idServicio, String fecha, String hora,
                    Estado estadoServicio, Cliente cliente) {

        setIdServicio(idServicio);
        setFecha(fecha);
        setHora(hora);
        setEstadoServicio(estadoServicio);
        setCliente(cliente);
    }

    public enum Estado {
        agendado,
        realizado,
        cancelado
    }

    public String getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(String idServicio) {
        if (idServicio == null || idServicio.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El ID del servicio no puede estar vacío");
        }

        this.idServicio = idServicio.trim();
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La fecha no puede estar vacía");
        }

        this.fecha = fecha.trim();
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        if (hora == null || hora.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La hora no puede estar vacía");
        }

        this.hora = hora.trim();
    }

    public Estado getEstadoServicio() {
        return estadoServicio;
    }

    public void setEstadoServicio(Estado estadoServicio) {
        if (estadoServicio == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un estado");
        }

        this.estadoServicio = estadoServicio;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException(
                    "Debe asociar un cliente al servicio");
        }

        this.cliente = cliente;
    }

    public abstract double calcularCosto();

    public abstract String getTipoServicio();
}
