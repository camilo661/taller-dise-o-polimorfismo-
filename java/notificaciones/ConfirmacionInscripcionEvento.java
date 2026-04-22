package notificaciones;

import java.util.Date;

public class ConfirmacionInscripcionEvento extends Notificacion {

    private String nombreEvento;
    private Date   fechaEvento;
    private String lugar;

    public ConfirmacionInscripcionEvento(String codigo, Destinatario destinatario,
                                          String nombreEvento, Date fechaEvento,
                                          String lugar) {
        super(codigo, destinatario);
        this.nombreEvento = nombreEvento;
        this.fechaEvento  = fechaEvento;
        this.lugar        = lugar;
        setMensaje(construirMensaje());
    }

    public String getNombreEvento() { return nombreEvento; }
    public void setNombreEvento(String nombre) {
        this.nombreEvento = nombre;
        setMensaje(construirMensaje());
    }

    public Date getFechaEvento() { return fechaEvento; }
    public void setFechaEvento(Date fecha) {
        this.fechaEvento = fecha;
        setMensaje(construirMensaje());
    }

    public String getLugar() { return lugar; }
    public void setLugar(String lugar) {
        this.lugar = lugar;
        setMensaje(construirMensaje());
    }

    @Override
    public String construirMensaje() {
        return "Estimado/a " + getDestinatario().getNombreCompleto()
             + ", su inscripcion al evento \"" + nombreEvento + "\""
             + " ha sido confirmada. Fecha: " + fechaEvento
             + ". Lugar: " + lugar;
    }

    @Override
    public String toString() {
        return "ConfirmacionInscripcionEvento{codigo='" + getCodigo()
             + "', evento='" + nombreEvento
             + "', lugar='" + lugar + "', estado=" + getEstado() + "}";
    }
}
