package notificaciones;

public class CanalAppMovil implements CanalNotificacion {

    private String nombreAplicacion;
    private String prioridad;
    private String icono;

    public CanalAppMovil(String nombreAplicacion, String prioridad, String icono) {
        this.nombreAplicacion = nombreAplicacion;
        this.prioridad        = prioridad;
        this.icono            = icono;
    }

    public String getNombreAplicacion() { return nombreAplicacion; }
    public void setNombreAplicacion(String nombre) { this.nombreAplicacion = nombre; }

    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }

    public String getIcono() { return icono; }
    public void setIcono(String icono) { this.icono = icono; }

    @Override
    public boolean enviar(Notificacion notificacion) {
        if (!validarDestino(notificacion.getDestinatario())) {
            notificacion.setEstado(EstadoNotificacion.FALLIDA);
            return false;
        }
        System.out.println("[APP MOVIL] App: " + nombreAplicacion
            + " | Prioridad: " + prioridad
            + " | Token: " + notificacion.getDestinatario().getTokenDispositivo()
            + "\nMensaje: " + notificacion.getMensaje());
        notificacion.setEstado(EstadoNotificacion.ENVIADA);
        return true;
    }

    @Override
    public boolean validarDestino(Destinatario destinatario) {
        String token = destinatario.getTokenDispositivo();
        return token != null && !token.isEmpty();
    }

    @Override
    public String getTipoCanal() { return "APP_MOVIL"; }

    @Override
    public String toString() {
        return "CanalAppMovil{app='" + nombreAplicacion
             + "', prioridad='" + prioridad + "', icono='" + icono + "'}";
    }
}
