package universidad;
import universidad.modelo.*;
import universidad.servicio.CursosInscritos;
import java.sql.Connection;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = H2Database.getConnection()) {
            CursosInscritos servicio = new CursosInscritos(conn);
            Profesor prof = new Profesor(1, "Ana Gómez", "ana@uni.edu");
            Curso opt = new Curso(101, "Optimización", prof);
            Curso prog = new Curso(102, "Programación", prof);
            Estudiante e1 = new Estudiante(1, "Carlos López", "carlos@uni.edu");
            Estudiante e2 = new Estudiante(2, "María Torres", "maria@uni.edu");
            Inscripcion i1 = servicio.inscribirCurso(new Inscripcion(e1, opt));
            Inscripcion i2 = servicio.inscribirCurso(new Inscripcion(e2, prog, "ACTIVA"));
            servicio.guardarInformacion(i1);
            servicio.guardarInformacion(i2);
            List<Inscripcion> desdeDb = servicio.cargarDatos();
            System.out.println("=== INSCRIPCIONES EN BASE DE DATOS H2 ===");
            desdeDb.forEach(System.out::println);
            if (!desdeDb.isEmpty()) {
                Inscripcion first = desdeDb.get(0);
                first.setEstado("CANCELADA");
                servicio.actualizar(first);
                System.out.println("\nDespués de actualizar estado:");
                servicio.cargarDatos().forEach(System.out::println);
            }
        } catch (Exception e) {e.printStackTrace();}
    }
}

