package notificaciones;

public class CanalCorreoElectronico implements CanalNotificacion {

    private String servidorSMTP;
    private int    puerto;
    private String remitente;

    public CanalCorreoElectronico(String servidorSMTP, int puerto, String remitente) {
        this.servidorSMTP = servidorSMTP;
        this.puerto       = puerto;
        this.remitente    = remitente;
    }

    public String getServidorSMTP() { return servidorSMTP; }
    public void setServidorSMTP(String servidor) { this.servidorSMTP = servidor; }

    public int getPuerto() { return puerto; }
    public void setPuerto(int puerto) { this.puerto = puerto; }

    public String getRemitente() { return remitente; }
    public void setRemitente(String remitente) { this.remitente = remitente; }

    @Override
    public boolean enviar(Notificacion notificacion) {
        if (!validarDestino(notificacion.getDestinatario())) {
            notificacion.setEstado(EstadoNotificacion.FALLIDA);
            return false;
        }
        System.out.println("[CORREO] De: " + remitente
            + " | Para: " + notificacion.getDestinatario().getCorreoElectronico()
            + " | Servidor: " + servidorSMTP + ":" + puerto
            + "\nMensaje: " + notificacion.getMensaje());
        notificacion.setEstado(EstadoNotificacion.ENVIADA);
        return true;
    }

    @Override
    public boolean validarDestino(Destinatario destinatario) {
        String correo = destinatario.getCorreoElectronico();
        return correo != null && correo.contains("@");
    }

    @Override
    public String getTipoCanal() { return "CORREO_ELECTRONICO"; }

    @Override
    public String toString() {
        return "CanalCorreoElectronico{servidor='" + servidorSMTP
             + "', puerto=" + puerto + ", remitente='" + remitente + "'}";
    }
}
