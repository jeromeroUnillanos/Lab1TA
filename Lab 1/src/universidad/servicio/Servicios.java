package universidad.servicio;
import java.util.List;

public interface Servicios<T> {void guardarInformacion(T t); List<T> cargarDatos();}
