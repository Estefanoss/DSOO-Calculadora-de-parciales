import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AsignaturaDAO {


    private void validarNombreTabla(String nombreTabla) {
        if (nombreTabla == null || !nombreTabla.matches("^[a-zA-Z0-9_]+$")) {
            throw new IllegalArgumentException("Nombre de tabla inválido: " + nombreTabla);
        }
    }


    public ArrayList<String> obtenerPorSemestre(String escuelaProfesional, int semestre) {
        escuelaProfesional = escuelaProfesional.replace(" ", "_").toLowerCase();
        validarNombreTabla(escuelaProfesional);

        ArrayList<String> asignaturas = new ArrayList<>();
        String sql = "SELECT nombre_asignatura FROM " + escuelaProfesional + " WHERE semestre = ? ORDER BY nombre_asignatura";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, semestre);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    asignaturas.add(rs.getString("nombre_asignatura"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener asignaturas de " + escuelaProfesional + " (semestre " + semestre + "): " + e.getMessage());
        }

        return asignaturas;
    }

    public ArrayList<String> obtenerEscuelasProfesionales() {
        ArrayList<String> escuelas = new ArrayList<>();
        String sql = "SELECT table_name FROM information_schema.tables " +
                    "WHERE table_schema = 'public' AND table_type = 'BASE TABLE' " +
                    "ORDER BY table_name";

        try (Connection conn = ConexionBD.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                escuelas.add(rs.getString("table_name").replace("_", " ").toUpperCase());
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener las escuelas profesionales: " + e.getMessage());
        }

        return escuelas;
    }
}