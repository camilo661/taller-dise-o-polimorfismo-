package notificaciones;

import java.util.ArrayList;
import java.util.List;

public class ServicioNotificacion {

    private List<CanalNotificacion> canalesDisponibles;
    private List<Notificacion>      notificaciones;

    public ServicioNotificacion() {
        this.canalesDisponibles = new ArrayList<>();
        this.notificaciones     = new ArrayList<>();
    }

    public List<CanalNotificacion> getCanalesDisponibles() {
        return canalesDisponibles;
    }

    public void agregarCanal(CanalNotificacion canal) {
        canalesDisponibles.add(canal);
    }

    public void eliminarCanal(CanalNotificacion canal) {
        canalesDisponibles.remove(canal);
    }

    public boolean enviarNotificacion(Notificacion notificacion,
                                       CanalNotificacion canal) {
        notificaciones.add(notificacion);
        notificacion.setMensaje(generarMensaje(notificacion));
        boolean resultado = canal.enviar(notificacion);
        return resultado;
    }

    public void actualizarEstado(Notificacion notificacion,
                                  EstadoNotificacion estado) {
        notificacion.setEstado(estado);
    }

    public String generarMensaje(Notificacion notificacion) {
        return notificacion.getMensaje();
    }

    public List<Notificacion> getNotificaciones() {
        return notificaciones;
    }

    @Override
    public String toString() {
        return "ServicioNotificacion{canales=" + canalesDisponibles.size()
             + ", notificaciones=" + notificaciones.size() + "}";
    }
}
