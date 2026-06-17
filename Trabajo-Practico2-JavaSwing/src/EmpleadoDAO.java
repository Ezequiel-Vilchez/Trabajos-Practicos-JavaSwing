import java.sql.*;
import java.util.ArrayList;

public class EmpleadoDAO implements OperacionesDAO {

    @Override
    public void insertar(Empleado emp) {
        String sql = "INSERT INTO empleados (nombre, id_departamento, fotografia) VALUES (?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getNombre());
            ps.setInt   (2, emp.getIdDepartamento());
            ps.setString(3, emp.getFotografia());
            ps.executeUpdate();
            System.out.println("Empleado insertado: " + emp.getNombre());

        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    @Override
    public void modificar(Empleado emp) {
        String sql = "UPDATE empleados SET nombre=?, id_departamento=?, fotografia=? WHERE id=?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getNombre());
            ps.setInt   (2, emp.getIdDepartamento());
            ps.setString(3, emp.getFotografia());
            ps.setInt   (4, emp.getId());
            int filas = ps.executeUpdate();
            System.out.println(filas > 0 ? "Empleado actualizado." : "ID no encontrado.");

        } catch (SQLException e) {
            System.out.println("Error al modificar: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM empleados WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            System.out.println(filas > 0 ? "Empleado eliminado." : "ID no encontrado.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
    
    @Override
    public ArrayList<Empleado> consultarTodos() {
        ArrayList<Empleado> lista = new ArrayList<>();
        String sql = "SELECT e.id, e.nombre, e.id_departamento, d.nombre_depto, e.fotografia " +
                     "FROM empleados e " +
                     "JOIN departamentos d ON e.id_departamento = d.id_depto " +
                     "ORDER BY e.id";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Empleado(
                    rs.getInt   ("id"),
                    rs.getString("nombre"),
                    rs.getInt   ("id_departamento"),
                    rs.getString("nombre_depto"),
                    rs.getString("fotografia")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
        return lista;
    }

    public ArrayList<Departamento> consultarDepartamentos() {
        ArrayList<Departamento> lista = new ArrayList<>();
        String sql = "SELECT id_depto, nombre_depto FROM departamentos ORDER BY nombre_depto";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Departamento(
                    rs.getInt   ("id_depto"),
                    rs.getString("nombre_depto")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar departamentos: " + e.getMessage());
        }
        return lista;
    }
}
