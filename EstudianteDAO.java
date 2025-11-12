import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    public void crear(Estudiante e) {
        String sql = "INSERT INTO estudiantes(nombre, apellido, edad, carrera) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getNombre());
            stmt.setString(2, e.getApellido());
            stmt.setInt(3, e.getEdad());
            stmt.setString(4, e.getCarrera());
            stmt.executeUpdate();
            System.out.println("✅ Estudiante agregado correctamente.");
        } catch (SQLException ex) {
            System.out.println("❌ Error al agregar estudiante: " + ex.getMessage());
        }
    }

    public List<Estudiante> obtenerTodos() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Estudiante e = new Estudiante();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                e.setEdad(rs.getInt("edad"));
                e.setCarrera(rs.getString("carrera"));
                lista.add(e);
            }
        } catch (SQLException ex) {
            System.out.println("❌ Error al obtener estudiantes: " + ex.getMessage());
        }
        return lista;
    }

    public Estudiante obtenerPorId(int id) {
        Estudiante e = null;
        String sql = "SELECT * FROM estudiantes WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                e = new Estudiante();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                e.setEdad(rs.getInt("edad"));
                e.setCarrera(rs.getString("carrera"));
            }
        } catch (SQLException ex) {
            System.out.println("❌ Error al buscar estudiante: " + ex.getMessage());
        }
        return e;
    }

    public void actualizar(Estudiante e) {
        String sql = "UPDATE estudiantes SET nombre=?, apellido=?, edad=?, carrera=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getNombre());
            stmt.setString(2, e.getApellido());
            stmt.setInt(3, e.getEdad());
            stmt.setString(4, e.getCarrera());
            stmt.setInt(5, e.getId());
            stmt.executeUpdate();
            System.out.println("✅ Estudiante actualizado correctamente.");
        } catch (SQLException ex) {
            System.out.println("❌ Error al actualizar estudiante: " + ex.getMessage());
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM estudiantes WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("🗑️ Estudiante eliminado correctamente.");
        } catch (SQLException ex) {
            System.out.println("❌ Error al eliminar estudiante: " + ex.getMessage());
        }
    }

    public int contarEstudiantes() {
    String sql = "SELECT COUNT(*) AS total FROM estudiantes";
    try (Connection conn = DatabaseConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        if (rs.next()) {
            return rs.getInt("total");
        }
    } catch (SQLException e) {
        System.out.println("❌ Error al contar estudiantes: " + e.getMessage());
    }
    return 0;

}

public double promedioEdad() {
    String sql = "SELECT AVG(edad) AS promedio FROM estudiantes";
    try (Connection conn = DatabaseConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        if (rs.next()) {
            return rs.getDouble("promedio");
        }
    } catch (SQLException e) {
        System.out.println("❌ Error al calcular promedio de edad: " + e.getMessage());
    }
    return 0.0;
}

}
