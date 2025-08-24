package universidad.dao;
import universidad.modelo.Inscripcion;
import universidad.modelo.Curso;
import universidad.modelo.Estudiante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InscripcionDAO {
    private final Connection conn;
    public InscripcionDAO(Connection conn) {this.conn = conn;}
    public void crearTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS inscripciones (" +
                     "id IDENTITY PRIMARY KEY, " +
                     "estudiante_nombre VARCHAR(120), " +
                     "curso_nombre VARCHAR(120), " +
                     "estado VARCHAR(30))";
        try (Statement st = conn.createStatement()) {st.execute(sql);} catch (SQLException e) {e.printStackTrace();}
    }
    public void guardar(Inscripcion i) {
        String sql = "INSERT INTO inscripciones(estudiante_nombre, curso_nombre, estado) VALUES(?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, i.getEstudiante().getNombre());
            ps.setString(2, i.getCurso().getNombre());
            ps.setString(3, i.getEstado());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {if (rs.next()) i.setId(rs.getLong(1));}
        } catch (SQLException e) {e.printStackTrace();}
    }
    public boolean actualizarEstado(long id, String nuevoEstado) {
        String sql = "UPDATE inscripciones SET estado=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setLong(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {e.printStackTrace(); return false;}
    }
    public void eliminar(long id) {
        String sql = "DELETE FROM inscripciones WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {e.printStackTrace();}
    }
    public List<Inscripcion> listar() {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = "SELECT id, estudiante_nombre, curso_nombre, estado FROM inscripciones";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Estudiante est = new Estudiante(0, rs.getString("estudiante_nombre"), "");
                Curso curso = new Curso(0, rs.getString("curso_nombre"), null);
                Inscripcion i = new Inscripcion(est, curso, rs.getString("estado"));
                i.setId(rs.getLong("id"));
                lista.add(i);
            }
        } catch (SQLException e) {e.printStackTrace();}
        return lista;
    }
}
