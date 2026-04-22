package notificaciones;

public interface CanalNotificacion {
    boolean enviar(Notificacion notificacion);
    boolean validarDestino(Destinatario destinatario);
    String getTipoCanal();
}
