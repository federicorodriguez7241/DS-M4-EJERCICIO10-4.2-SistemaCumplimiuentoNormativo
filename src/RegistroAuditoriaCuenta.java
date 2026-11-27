import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroAuditoriaCuenta {
    private final EventoRiesgoCuenta evento;
    private final List<String> entidadesExitosas;
    private final List<String> incidenciasProcesamiento;

    public RegistroAuditoriaCuenta(EventoRiesgoCuenta evento, List<String> exitosas, List<String> incidencias) {
        this.evento = evento;
        this.entidadesExitosas = Collections.unmodifiableList(new ArrayList<>(exitosas));
        this.incidenciasProcesamiento = Collections.unmodifiableList(new ArrayList<>(incidencias));
    }

    public EventoRiesgoCuenta getEvento() { return evento; }
    public List<String> getEntidadesExitosas() { return entidadesExitosas; }
    public List<String> getIncidenciasProcesamiento() { return incidenciasProcesamiento; }

    public void imprimirActaAuditoria() {
        System.out.println("\n=== ACTA INMUTABLE DE CUMPLIMIENTO Y AUDITORIA ===");
        System.out.println("Evento registrado: " + evento.toString());
        System.out.println("Entidades notificadas con exito (" + entidadesExitosas.size() + "): " + entidadesExitosas);
        System.out.println("Incidencias de procesamiento (" + incidenciasProcesamiento.size() + "): " + incidenciasProcesamiento);
        System.out.println("===================================================\n");
    }
}