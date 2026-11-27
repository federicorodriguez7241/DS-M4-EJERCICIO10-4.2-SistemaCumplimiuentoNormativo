public class OrganismosRegulatoriosInternacionales implements Observador {
    @Override
    public String getNombreEntidad() {
        return "OrganismosRegulatoriosInternacionales";
    }

    @Override
    public void actualizar(EventoRiesgoCuenta evento) {
        // simulamos una falla de comunicacion externa para verificar el aislamiento de errores
        if (evento.getJustificacion() != null && evento.getJustificacion().contains("ERROR_GATEWAY_INTERNACIONAL")) {
            throw new RuntimeException("Fallo de conexion TLS con el nodo de reporte regulatorio internacional.");
        }

        System.out.println("[Organismos Internacionales] Transmitiendo reporte normativo [" + evento.getIdAuditoria()
                + "] para " + evento.getRazonSocial() + " (Nivel: " + evento.getNivelNuevo() + ").");
    }
}