public class Main {
    public static void main(String[] args) {

        // 1. Instanciamos la cuenta corporativa con nivel de riesgo inicial BAJO
        CuentaCorporativa cuentaEmpresa = new CuentaCorporativa("CTA-CORP-7740", "Global Exportaciones S.A.", "BAJO");

        // 2. Registramos los subsistemas regulatorios obligatorios
        Observador aml = new PrevencionLavadoDinero();
        Observador legal = new AnalisisLegal();
        Observador regulatorios = new OrganismosRegulatoriosInternacionales();

        cuentaEmpresa.registrarObservador(aml);
        cuentaEmpresa.registrarObservador(legal);
        cuentaEmpresa.registrarObservador(regulatorios);

        // Escenario A: Cambio a riesgo MEDIO sin incidencias en los subsistemas
        RegistroAuditoriaCuenta acta1 = cuentaEmpresa.modificarNivelRiesgo(
                "MEDIO", "Apertura de operaciones comerciales en nuevas jurisdicciones"
        );
        if (acta1 != null) {
            acta1.imprimirActaAuditoria();
        }

        // Escenario B: Escalada a riesgo CRITICO con fallo simulado en Organismos Internacionales
        // El sujeto aisla la excepcion y garantiza que AML y Analisis Legal completen su ejecucion
        RegistroAuditoriaCuenta acta2 = cuentaEmpresa.modificarNivelRiesgo(
                "CRITICO", "Transferencia transfronteriza no declarada - ERROR_GATEWAY_INTERNACIONAL"
        );
        if (acta2 != null) {
            acta2.imprimirActaAuditoria();
        }

        System.out.println("Actas inmutables conservadas en bitacora corporativa: "
                + cuentaEmpresa.getBitacoraAuditorias().size());
    }
}