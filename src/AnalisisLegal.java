public class AnalisisLegal implements Observador {
    @Override
    public String getNombreEntidad() {
        return "DepartamentoAnalisisLegal";
    }

    @Override
    public void actualizar(EventoRiesgoCuenta evento) {
        if ("ALTO".equals(evento.getNivelNuevo()) || "CRITICO".equals(evento.getNivelNuevo())) {
            System.out.println("[Analisis Legal] Aplicando clausulas de retencion preventiva y revision societaria para cuenta "
                    + evento.getNumeroCuenta() + ".");
        } else {
            System.out.println("[Analisis Legal] Actualizando expediente juridico corporativo de "
                    + evento.getRazonSocial() + ".");
        }
    }
}