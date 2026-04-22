package notificaciones;

public class CanalSMS implements CanalNotificacion {

    private String proveedor;
    private String numeroOrigen;
    private int    limiteCaracteres;

    public CanalSMS(String proveedor, String numeroOrigen, int limiteCaracteres) {
        this.proveedor         = proveedor;
        this.numeroOrigen      = numeroOrigen;
        this.limiteCaracteres  = limiteCaracteres;
    }

    public String getProveedor() { return proveedor; }
    public void setProveedor(String proveedor) { this.proveedor = proveedor; }

    public String getNumeroOrigen() { return numeroOrigen; }
    public void setNumeroOrigen(String numero) { this.numeroOrigen = numero; }

    public int getLimiteCaracteres() { return limiteCaracteres; }
    public void setLimiteCaracteres(int limite) { this.limiteCaracteres = limite; }

    @Override
    public boolean enviar(Notificacion notificacion) {
        if (!validarDestino(notificacion.getDestinatario())) {
            notificacion.setEstado(EstadoNotificacion.FALLIDA);
            return false;
        }
        String mensaje = notificacion.getMensaje();
        if (mensaje.length() > limiteCaracteres) {
            mensaje = mensaje.substring(0, limiteCaracteres);
        }
        System.out.println("[SMS] Proveedor: " + proveedor
            + " | De: " + numeroOrigen
            + " | Para: " + notificacion.getDestinatario().getNumeroCelular()
            + "\nMensaje: " + mensaje);
        notificacion.setEstado(EstadoNotificacion.ENVIADA);
        return true;
    }

    @Override
    public boolean validarDestino(Destinatario destinatario) {
        String numero = destinatario.getNumeroCelular();
        return numero != null && !numero.isEmpty();
    }

    @Override
    public String getTipoCanal() { return "SMS"; }

    @Override
    public String toString() {
        return "CanalSMS{proveedor='" + proveedor
             + "', origen='" + numeroOrigen
             + "', limiteCaracteres=" + limiteCaracteres + "}";
    }
}
