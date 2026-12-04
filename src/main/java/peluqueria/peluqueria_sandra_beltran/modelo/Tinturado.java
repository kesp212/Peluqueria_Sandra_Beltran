package peluqueria.peluqueria_sandra_beltran.modelo;

public class Tinturado extends Servicio {

    private LargoCabello largoCabello;
    private boolean requiereDecoloracion;

    public Tinturado(String idServicio, String fecha, String hora,
                     Estado estadoServicio, Cliente cliente,
                     LargoCabello largoCabello, boolean requiereDecoloracion) {

        super(idServicio, fecha, hora, estadoServicio, cliente);

        setLargoCabello(largoCabello);
        setRequiereDecoloracion(requiereDecoloracion);
    }

    public enum LargoCabello {
        corto,
        medio,
        largo,
        extraLargo
    }

    public LargoCabello getLargoCabello() {
        return largoCabello;
    }

    public void setLargoCabello(LargoCabello largoCabello) {
        if (largoCabello == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar el largo del cabello");
        }

        this.largoCabello = largoCabello;
    }

    public boolean isRequiereDecoloracion() {
        return requiereDecoloracion;
    }

    public void setRequiereDecoloracion(boolean requiereDecoloracion) {
        this.requiereDecoloracion = requiereDecoloracion;
    }
    //Se modificaron los valores por maña
    @Override
    public double calcularCosto() {

        double costo = 50000;

        if (largoCabello == LargoCabello.medio) {
            costo *= 1.15;
        } else if (largoCabello == LargoCabello.largo) {
            costo *= 1.20;
        } else if (largoCabello == LargoCabello.extraLargo) {
            costo *= 1.35;
        }

        if (requiereDecoloracion) {
            costo += 12000;
        }

        return costo;
    }

    @Override
    public String getTipoServicio() {
        return "Tinturado";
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
