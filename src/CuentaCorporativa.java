import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CuentaCorporativa implements SujetoObservable {
    private final String numeroCuenta;
    private final String razonSocial;
    private String nivelRiesgoActual;
    private int secuenciaAuditoria;

    // colecciones seguras ante acceso y modificacion concurrente multihilo
    private final List<Observador> observadores;
    private final List<RegistroAuditoriaCuenta> bitacoraAuditorias;

    public CuentaCorporativa(String numeroCuenta, String razonSocial, String nivelInicial) {
        this.numeroCuenta = numeroCuenta;
        this.razonSocial = razonSocial;
        this.nivelRiesgoActual = nivelInicial.trim().toUpperCase();
        this.secuenciaAuditoria = 0;
        this.observadores = new CopyOnWriteArrayList<>();
        this.bitacoraAuditorias = new CopyOnWriteArrayList<>();
    }

    public String getNumeroCuenta() { return numeroCuenta; }
    public String getRazonSocial() { return razonSocial; }
    public String getNivelRiesgoActual() { return nivelRiesgoActual; }

    public List<RegistroAuditoriaCuenta> getBitacoraAuditorias() {
        return Collections.unmodifiableList(bitacoraAuditorias);
    }

    @Override
    public void registrarObservador(Observador observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void eliminarObservador(Observador observador) {
        if (observador != null) {
            observadores.remove(observador);
        }
    }

    public synchronized RegistroAuditoriaCuenta modificarNivelRiesgo(String nuevoNivel, String justificacion) {
        if (nuevoNivel == null || nuevoNivel.trim().isEmpty()) {
            return null;
        }
        String nivelNormalizado = nuevoNivel.trim().toUpperCase();
        if (this.nivelRiesgoActual.equals(nivelNormalizado)) {
            System.out.println("[Banco Corporativo] La cuenta " + numeroCuenta + " ya opera bajo nivel " + nivelNormalizado + ".");
            return null;
        }

        secuenciaAuditoria++;
        String idAuditoria = "AUD-" + numeroCuenta + "-" + secuenciaAuditoria;
        EventoRiesgoCuenta evento = new EventoRiesgoCuenta(
                idAuditoria, numeroCuenta, razonSocial, this.nivelRiesgoActual, nivelNormalizado, justificacion
        );

        this.nivelRiesgoActual = nivelNormalizado;
        System.out.println("\n[Banco Corporativo - Riesgos] Alteracion de perfil -> " + evento.toString());

        RegistroAuditoriaCuenta acta = notificarObservadores(evento);
        bitacoraAuditorias.add(acta);
        return acta;
    }

    @Override
    public RegistroAuditoriaCuenta notificarObservadores(EventoRiesgoCuenta evento) {
        List<String> exitosas = new ArrayList<>();
        List<String> incidencias = new ArrayList<>();

        for (Observador entidad : observadores) {
            try {
                entidad.actualizar(evento);
                exitosas.add(entidad.getNombreEntidad());
            } catch (Exception e) {
                // aislamiento estricto por observador para evitar fallos en cascada
                String registroFallo = entidad.getNombreEntidad() + " [Error: " + e.getMessage() + "]";
                incidencias.add(registroFallo);
                System.out.println("[ALERTA DE CUMPLIMIENTO] Incidencia aislada en " + registroFallo);
            }
        }

        return new RegistroAuditoriaCuenta(evento, exitosas, incidencias);
    }
}