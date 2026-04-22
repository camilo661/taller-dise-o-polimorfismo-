package notificaciones;

import java.util.Date;

public class Main {

    public static void main(String[] args) {

        // --- Destinatarios ---
        Destinatario estudiante = new Destinatario(
            "D001",
            "Ana Garcia",
            "ana.garcia@universidad.edu",
            "3001234567",
            "token-dispositivo-abc123"
        );

        // --- Canales ---
        CanalCorreoElectronico canalCorreo = new CanalCorreoElectronico(
            "smtp.universidad.edu", 587, "notificaciones@universidad.edu"
        );
        CanalSMS canalSMS = new CanalSMS(
            "TelecomCo", "+573000000000", 160
        );
        CanalAppMovil canalApp = new CanalAppMovil(
            "UniApp", "ALTA", "icono_uni.png"
        );

        // --- Servicio ---
        ServicioNotificacion servicio = new ServicioNotificacion();
        servicio.agregarCanal(canalCorreo);
        servicio.agregarCanal(canalSMS);
        servicio.agregarCanal(canalApp);

        System.out.println("=== Sistema de Notificaciones Universitarias ===\n");

        // 1. Recordatorio de pago de matricula
        RecordatorioPagoMatricula recPago = new RecordatorioPagoMatricula(
            "N001", estudiante, 1500000.0, new Date(), "REF-2026-001"
        );
        System.out.println("-- Recordatorio de pago via Correo --");
        servicio.enviarNotificacion(recPago, canalCorreo);
        System.out.println("Estado: " + recPago.getEstado() + "\n");

        // 2. Publicacion de calificaciones
        PublicacionCalificaciones pubCalif = new PublicacionCalificaciones(
            "N002", estudiante, "Programacion II", "2026-1", 4.5
        );
        System.out.println("-- Publicacion de calificaciones via SMS --");
        servicio.enviarNotificacion(pubCalif, canalSMS);
        System.out.println("Estado: " + pubCalif.getEstado() + "\n");

        // 3. Aviso de cancelacion de clase
        AvisoCancelacionClase avisoClase = new AvisoCancelacionClase(
            "N003", estudiante, "Calculo Diferencial",
            new Date(), "Incapacidad del docente"
        );
        System.out.println("-- Aviso cancelacion via App Movil --");
        servicio.enviarNotificacion(avisoClase, canalApp);
        System.out.println("Estado: " + avisoClase.getEstado() + "\n");

        // 4. Confirmacion de inscripcion a evento
        ConfirmacionInscripcionEvento confEvento = new ConfirmacionInscripcionEvento(
            "N004", estudiante, "Feria de Empleo 2026",
            new Date(), "Auditorio Principal - Bloque A"
        );
        System.out.println("-- Confirmacion inscripcion via Correo --");
        servicio.enviarNotificacion(confEvento, canalCorreo);
        System.out.println("Estado: " + confEvento.getEstado() + "\n");

        // Resumen
        System.out.println("=== Resumen: " + servicio.getNotificaciones().size()
            + " notificaciones procesadas ===");
        for (Notificacion n : servicio.getNotificaciones()) {
            System.out.println("  [" + n.getCodigo() + "] "
                + n.getClass().getSimpleName()
                + " -> " + n.getEstado());
        }
    }
}
