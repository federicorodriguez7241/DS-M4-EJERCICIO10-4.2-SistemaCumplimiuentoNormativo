public class EventoRiesgoCuenta {
    private final String idAuditoria;
    private final String numeroCuenta;
    private final String razonSocial;
    private final String nivelAnterior;
    private final String nivelNuevo;
    private final String justificacion;

    public EventoRiesgoCuenta(String idAuditoria, String numeroCuenta, String razonSocial,
                              String nivelAnterior, String nivelNuevo, String justificacion) {
        this.idAuditoria = idAuditoria;
        this.numeroCuenta = numeroCuenta;
        this.razonSocial = razonSocial;
        this.nivelAnterior = nivelAnterior;
        this.nivelNuevo = nivelNuevo;
        this.justificacion = justificacion;
    }

    public String getIdAuditoria() { return idAuditoria; }
    public String getNumeroCuenta() { return numeroCuenta; }
    public String getRazonSocial() { return razonSocial; }
    public String getNivelAnterior() { return nivelAnterior; }
    public String getNivelNuevo() { return nivelNuevo; }
    public String getJustificacion() { return justificacion; }

    @Override
    public String toString() {
        return "Auditoria[" + idAuditoria + "] Cuenta: " + numeroCuenta + " (" + razonSocial + ") | Riesgo: "
                + nivelAnterior + " -> " + nivelNuevo + " | Motivo: " + justificacion;
    }
}