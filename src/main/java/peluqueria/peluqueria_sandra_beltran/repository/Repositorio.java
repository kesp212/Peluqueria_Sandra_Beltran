package peluqueria.peluqueria_sandra_beltran.repository;


import peluqueria.peluqueria_sandra_beltran.conexion.ConexionBD;
import peluqueria.peluqueria_sandra_beltran.modelo.Cliente;
import peluqueria.peluqueria_sandra_beltran.modelo.CortePelo;
import peluqueria.peluqueria_sandra_beltran.modelo.Servicio;
import peluqueria.peluqueria_sandra_beltran.modelo.Tinturado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Repositorio {
    public List<Servicio> listarTodos() throws SQLException {

        List<Servicio> lista = new ArrayList<>();

        String sql = "SELECT * FROM servicio ORDER BY fecha, hora";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(crearServicio(rs));
            }
        }

        return lista;
    }

    private Servicio crearServicio(ResultSet rs) throws SQLException {

        Cliente cliente = new Cliente(
                rs.getString("rut"),
                rs.getString("nombre"),
                rs.getInt("telefono")
        );

        String id = rs.getString("id_servicio");
        String fecha = rs.getString("fecha");
        String hora = rs.getString("hora");
        Servicio.Estado estado = Servicio.Estado.valueOf(rs.getString("estado"));

        if (rs.getString("tipo_servicio").equals("CORTE")) {

            CortePelo.TipoCorte tipoCorte =
                    CortePelo.TipoCorte.valueOf(rs.getString("tipo_corte"));
            boolean peinadoEspecial = rs.getBoolean("peinado_especial");

            return new CortePelo(id, fecha, hora, estado, cliente, tipoCorte, peinadoEspecial);

        } else {

            Tinturado.LargoCabello largo =
                    Tinturado.LargoCabello.valueOf(rs.getString("largo_cabello"));
            boolean decoloracion = rs.getBoolean("requiere_decoloracion");

            return new Tinturado(id, fecha, hora, estado, cliente, largo, decoloracion);
        }
    }

    public void eliminar(String idServicio) throws SQLException {

        String sql = "DELETE FROM servicio WHERE id_servicio = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, idServicio);
            ps.executeUpdate();
        }
    }
    public void agregar(Servicio servicio) throws SQLException {

        String sql = "INSERT INTO servicio "
                + "(id_servicio, tipo_servicio, fecha, hora, estado, "
                + "rut, nombre, telefono, "
                + "tipo_corte, peinado_especial, "
                + "largo_cabello, requiere_decoloracion) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, servicio.getIdServicio());
            ps.setString(3, servicio.getFecha());
            ps.setString(4, servicio.getHora());
            ps.setString(5, servicio.getEstadoServicio().name());
            ps.setString(6, servicio.getCliente().getRut());
            ps.setString(7, servicio.getCliente().getNombre());
            ps.setInt(8, servicio.getCliente().getTelefono());

            if (servicio instanceof CortePelo) {

                CortePelo corte = (CortePelo) servicio;

                ps.setString(2, "CORTE");
                ps.setString(9, corte.getTipoCorte().name());
                ps.setBoolean(10, corte.isIncluyePeinadoEspecial());
                ps.setString(11, null);
                ps.setBoolean(12, false);

            } else if (servicio instanceof Tinturado) {

                Tinturado tinturado = (Tinturado) servicio;

                ps.setString(2, "TINTURADO");
                ps.setString(9, null);
                ps.setBoolean(10, false);
                ps.setString(11, tinturado.getLargoCabello().name());
                ps.setBoolean(12, tinturado.isRequiereDecoloracion());
            }

            ps.executeUpdate();
        }
    }

    public void modificar(Servicio servicio) throws SQLException {

        String sql = "UPDATE servicio SET "
                + "rut = ?, nombre = ?, telefono = ?, "
                + "fecha = ?, hora = ?, estado = ? "
                + "WHERE id_servicio = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, servicio.getCliente().getRut());
            ps.setString(2, servicio.getCliente().getNombre());
            ps.setInt(3, servicio.getCliente().getTelefono());
            ps.setString(4, servicio.getFecha());
            ps.setString(5, servicio.getHora());
            ps.setString(6, servicio.getEstadoServicio().name());
            ps.setString(7, servicio.getIdServicio());

            ps.executeUpdate();
        }
    }

}
