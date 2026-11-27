public class PrevencionLavadoDinero implements Observador {
    @Override
    public String getNombreEntidad() {
        return "PrevencionLavadoDinero (AML-Corp)";
    }

    @Override
    public void actualizar(EventoRiesgoCuenta evento) {
        System.out.println("[Prevencion Lavado Dinero] Auditando movimientos internacionales y beneficiarios finales de "
                + evento.getRazonSocial() + " bajo nivel " + evento.getNivelNuevo() + ".");
    }
}