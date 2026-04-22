package notificaciones;

import java.util.Date;

public abstract class Notificacion {

    private String              codigo;
    private String              mensaje;
    private Date                fechaEnvio;
    private EstadoNotificacion  estado;
    private Destinatario        destinatario;

    public Notificacion(String codigo, Destinatario destinatario) {
        this.codigo       = codigo;
        this.destinatario = destinatario;
        this.estado       = EstadoNotificacion.PENDIENTE;
        this.fechaEnvio   = new Date();
    }

    public String getCodigo() { return codigo; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public Date getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(Date fecha) { this.fechaEnvio = fecha; }

    public EstadoNotificacion getEstado() { return estado; }
    public void setEstado(EstadoNotificacion estado) { this.estado = estado; }

    public Destinatario getDestinatario() { return destinatario; }
    public void setDestinatario(Destinatario destinatario) { this.destinatario = destinatario; }

    protected abstract String construirMensaje();

    @Override
    public String toString() {
        return "Notificacion{codigo='" + codigo + "', tipo=" + getClass().getSimpleName()
             + ", estado=" + estado + ", destinatario=" + destinatario
             + ", fechaEnvio=" + fechaEnvio + "}";
    }
}
