package notificaciones;

import java.util.Date;

public class RecordatorioPagoMatricula extends Notificacion {

    private double montoPendiente;
    private Date   fechaLimitePago;
    private String referenciaPago;

    public RecordatorioPagoMatricula(String codigo, Destinatario destinatario,
                                     double montoPendiente, Date fechaLimitePago,
                                     String referenciaPago) {
        super(codigo, destinatario);
        this.montoPendiente  = montoPendiente;
        this.fechaLimitePago = fechaLimitePago;
        this.referenciaPago  = referenciaPago;
        setMensaje(construirMensaje());
    }

    public double getMontoPendiente() { return montoPendiente; }
    public void setMontoPendiente(double monto) {
        this.montoPendiente = monto;
        setMensaje(construirMensaje());
    }

    public Date getFechaLimitePago() { return fechaLimitePago; }
    public void setFechaLimitePago(Date fecha) {
        this.fechaLimitePago = fecha;
        setMensaje(construirMensaje());
    }

    public String getReferenciaPago() { return referenciaPago; }
    public void setReferenciaPago(String referencia) {
        this.referenciaPago = referencia;
        setMensaje(construirMensaje());
    }

    @Override
    public String construirMensaje() {
        return "Estimado/a " + getDestinatario().getNombreCompleto()
             + ", tiene un pago pendiente de $" + montoPendiente
             + ". Referencia: " + referenciaPago
             + ". Fecha limite: " + fechaLimitePago;
    }

    @Override
    public String toString() {
        return "RecordatorioPagoMatricula{codigo='" + getCodigo()
             + "', monto=" + montoPendiente
             + ", referencia='" + referenciaPago
             + "', estado=" + getEstado() + "}";
    }
}
