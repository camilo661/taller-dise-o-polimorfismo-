package notificaciones;

public class Destinatario {

    private String id;
    private String nombreCompleto;
    private String correoElectronico;
    private String numeroCelular;
    private String tokenDispositivo;

    public Destinatario(String id, String nombreCompleto,
                        String correoElectronico, String numeroCelular,
                        String tokenDispositivo) {
        this.id                = id;
        this.nombreCompleto    = nombreCompleto;
        this.correoElectronico = correoElectronico;
        this.numeroCelular     = numeroCelular;
        this.tokenDispositivo  = tokenDispositivo;
    }

    public String getId() { return id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombre) { this.nombreCompleto = nombre; }

    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correo) { this.correoElectronico = correo; }

    public String getNumeroCelular() { return numeroCelular; }
    public void setNumeroCelular(String numero) { this.numeroCelular = numero; }

    public String getTokenDispositivo() { return tokenDispositivo; }
    public void setTokenDispositivo(String token) { this.tokenDispositivo = token; }

    @Override
    public String toString() {
        return "Destinatario{id='" + id + "', nombre='" + nombreCompleto
             + "', correo='" + correoElectronico + "', celular='" + numeroCelular + "'}";
    }
}
