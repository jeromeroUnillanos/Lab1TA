package universidad.servicio;
import universidad.dao.InscripcionDAO;
import universidad.modelo.Inscripcion;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class CursosInscritos implements Servicios<Inscripcion> {
    private final List<Inscripcion> listado = new ArrayList<>();
    private final InscripcionDAO dao;

    public CursosInscritos(Connection conn) {
        this.dao = new InscripcionDAO(conn);
        this.dao.crearTabla();
    }
    public Inscripcion inscribirCurso(Inscripcion i) {listado.add(i); return i;}
    public boolean eliminar(Inscripcion i) {if (i.getId() != null) dao.eliminar(i.getId()); return listado.remove(i);}
    public boolean actualizar(Inscripcion i) {
        if (i.getId() == null) return false;
        return dao.actualizarEstado(i.getId(), i.getEstado());
    }
    @Override public void guardarInformacion(Inscripcion i) {if (i.getId() == null) dao.guardar(i); else dao.actualizarEstado(i.getId(), i.getEstado());}
    @Override public List<Inscripcion> cargarDatos() {
        List<Inscripcion> desdeDb = dao.listar();
        listado.clear();
        listado.addAll(desdeDb);
        return List.copyOf(desdeDb);
    }
    public List<Inscripcion> getListado() {return List.copyOf(listado);}
    @Override public String toString() { return "CursosInscritos{total=" + listado.size() + "}"; }
}
