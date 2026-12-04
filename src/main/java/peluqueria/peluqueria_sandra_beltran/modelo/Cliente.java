package peluqueria.peluqueria_sandra_beltran.modelo;

public class Cliente {

    private String rut;
    private String nombre;
    private int telefono;

    public Cliente(String rut, String nombre, int telefono) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || !rut.trim().matches(
                "(?i)^\\d{1,2}\\.?\\d{3}\\.?\\d{3}-?[\\dk]$")) {
            throw new IllegalArgumentException(
                    "El RUT ingresado no tiene un formato válido");
        }

        this.rut = rut.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || !nombre.trim().matches(
                "[\\p{L}]+(?:[ '-][\\p{L}]+)*")) {
            throw new IllegalArgumentException(
                    "El nombre contiene caracteres inválidos o está vacío");
        }

        this.nombre = nombre.trim();
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if (telefono <= 0) {
            throw new IllegalArgumentException(
                    "El teléfono debe ser un número positivo y no debe incluir +56");
        }

        this.telefono = telefono;
    }
}
