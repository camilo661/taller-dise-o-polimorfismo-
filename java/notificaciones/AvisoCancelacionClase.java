package notificaciones;

import java.util.Date;

public class AvisoCancelacionClase extends Notificacion {

    private String asignatura;
    private Date   fechaClase;
    private String motivo;

    public AvisoCancelacionClase(String codigo, Destinatario destinatario,
                                  String asignatura, Date fechaClase,
                                  String motivo) {
        super(codigo, destinatario);
        this.asignatura = asignatura;
        this.fechaClase = fechaClase;
        this.motivo     = motivo;
        setMensaje(construirMensaje());
    }

    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
        setMensaje(construirMensaje());
    }

    public Date getFechaClase() { return fechaClase; }
    public void setFechaClase(Date fecha) {
        this.fechaClase = fecha;
        setMensaje(construirMensaje());
    }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) {
        this.motivo = motivo;
        setMensaje(construirMensaje());
    }

    @Override
    public String construirMensaje() {
        return "Estimado/a " + getDestinatario().getNombreCompleto()
             + ", la clase de " + asignatura
             + " del " + fechaClase + " ha sido cancelada."
             + " Motivo: " + motivo;
    }

    @Override
    public String toString() {
        return "AvisoCancelacionClase{codigo='" + getCodigo()
             + "', asignatura='" + asignatura
             + "', motivo='" + motivo + "', estado=" + getEstado() + "}";
    }
}
