package notificaciones;

public class PublicacionCalificaciones extends Notificacion {

    private String curso;
    private String periodoAcademico;
    private double notaFinal;

    public PublicacionCalificaciones(String codigo, Destinatario destinatario,
                                     String curso, String periodoAcademico,
                                     double notaFinal) {
        super(codigo, destinatario);
        this.curso           = curso;
        this.periodoAcademico = periodoAcademico;
        this.notaFinal       = notaFinal;
        setMensaje(construirMensaje());
    }

    public String getCurso() { return curso; }
    public void setCurso(String curso) {
        this.curso = curso;
        setMensaje(construirMensaje());
    }

    public String getPeriodoAcademico() { return periodoAcademico; }
    public void setPeriodoAcademico(String periodo) {
        this.periodoAcademico = periodo;
        setMensaje(construirMensaje());
    }

    public double getNotaFinal() { return notaFinal; }
    public void setNotaFinal(double nota) {
        this.notaFinal = nota;
        setMensaje(construirMensaje());
    }

    @Override
    public String construirMensaje() {
        return "Estimado/a " + getDestinatario().getNombreCompleto()
             + ", se han publicado sus calificaciones del curso " + curso
             + " (" + periodoAcademico + "). Nota final: " + notaFinal;
    }

    @Override
    public String toString() {
        return "PublicacionCalificaciones{codigo='" + getCodigo()
             + "', curso='" + curso + "', periodo='" + periodoAcademico
             + "', nota=" + notaFinal + ", estado=" + getEstado() + "}";
    }
}
