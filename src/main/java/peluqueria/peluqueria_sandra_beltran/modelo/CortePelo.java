package peluqueria.peluqueria_sandra_beltran.modelo;

import java.time.LocalDate;
import java.time.LocalTime;

public class CortePelo extends Servicio {

    private TipoCorte tipoCorte;
    private boolean incluyePeinadoEspecial;

    public CortePelo(String idServicio, String fecha, String hora,
                     Estado estadoServicio, Cliente cliente,
                     TipoCorte tipoCorte, boolean incluyePeinadoEspecial) {

        super(idServicio, fecha, hora, estadoServicio, cliente);

        setTipoCorte(tipoCorte);
        setIncluyePeinadoEspecial(incluyePeinadoEspecial);
    }

    public enum TipoCorte {
        Basico,
        Degradado,
        Capas
    }

    public TipoCorte getTipoCorte() {
        return tipoCorte;
    }

    public void setTipoCorte(TipoCorte tipoCorte) {
        if (tipoCorte == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un tipo de corte");
        }

        this.tipoCorte = tipoCorte;
    }

    public boolean isIncluyePeinadoEspecial() {
        return incluyePeinadoEspecial;
    }

    public void setIncluyePeinadoEspecial(boolean incluyePeinadoEspecial) {
        this.incluyePeinadoEspecial = incluyePeinadoEspecial;
    }

    @Override
    public double calcularCosto() {

        double costo = 10000;

        if (tipoCorte == TipoCorte.Degradado) {
            costo *= 1.5;
        } else if (tipoCorte == TipoCorte.Capas) {
            costo *= 1.2;
        }

        if (incluyePeinadoEspecial) {
            costo += 8000;
        }

        return costo;
    }

    @Override
    public String getTipoServicio() {
        return "Corte de pelo";
    }

    @Override
    public void avanzarEstado() {

        if (getEstadoServicio() == Estado.agendado) {
            setEstadoServicio(Estado.realizado);
        }
    }

    @Override
    public void cancelarServicio() {

        if (getEstadoServicio() == Estado.agendado) {
            setEstadoServicio(Estado.cancelado);
        }
    }
}
