public interface SujetoObservable {
    void registrarObservador(Observador observador);
    void eliminarObservador(Observador observador);
    RegistroAuditoriaCuenta notificarObservadores(EventoRiesgoCuenta evento);
}