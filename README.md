Diseño de Software - Módulo 4
Ejercitación 4.E.2 - Patrón Observer
Ejercicio 10: Sistema Empresarial de Cumplimiento Normativo y Auditoría de Riesgos
Contexto del problema:
En una institución bancaria global, cualquier alteración en el perfil de riesgo de una cuenta corporativa debe activar de manera concurrente y auditada los subsistemas de prevención de lavado de dinero, análisis legal y notificación a organismos regulatorios internacionales.

Objetivo de aprendizaje:
Desarrollar un Observer robusto de grado empresarial que combine seguridad estricta, trazabilidad de eventos críticos y protección contra fallos en cascada durante la notificación.

Requisitos funcionales:

Registrar y disparar modificaciones en el nivel de riesgo de una cuenta asegurando la ejecución secuencial y controlada de todos los observadores regulatorios obligatorios.

Generar un registro inmutable de qué entidades fueron notificadas exitosamente y cuáles reportaron incidencias de procesamiento durante la auditoría.

Restricciones técnicas:

La arquitectura del sujeto observable debe implementar un mecanismo de aislamiento de errores por cada observador para asegurar que la falla de un sistema regulatorio no bloquee la ejecución de los demás.

La gestión interna de la lista de observadores debe ser completamente segura ante entornos de ejecución multihilo complejos.
***
# Lógica y Funcionamiento del Programa:
Para resolver este ejercicio apliqué el patrón Observer con controles empresariales de seguridad concurrente, aislamiento de fallos e inmutabilidad en los registros de auditoría regulatoria.

- Clase EventoRiesgoCuenta: Representa el evento crítico e inmutable emitido cada vez que cambia el nivel de riesgo de una cuenta corporativa, conservando el estado previo, el nuevo nivel asignado y la justificación operativa.

- Clase RegistroAuditoriaCuenta: Encapsula el resultado de cada ronda de notificación mediante listas no modificables (Collections.unmodifiableList), garantizando que las entidades notificadas exitosamente y las incidencias registradas no puedan alterarse una vez emitida el acta.

- Interfaces Observador y SujetoObservable: Definen el contrato uniforme de notificación y administración segura de los subsistemas regulatorios.

- Clase CuentaCorporativa: Implementa SujetoObservable utilizando CopyOnWriteArrayList para administrar su lista de observadores y bitácora histórica de forma segura en entornos multihilo, junto con synchronized en modificarNivelRiesgo() para asegurar transiciones de estado consistentes. En notificarObservadores(), cada observador se ejecuta dentro de un bloque try-catch individual que captura cualquier excepción sin interrumpir la ejecución de los demás subsistemas.

- Clases PrevencionLavadoDinero, AnalisisLegal y OrganismosRegulatoriosInternacionales: Son los observadores regulatorios concretos. Cada uno ejecuta sus controles obligatorios de forma independiente ante un cambio de riesgo, simulando además una incidencia de red en los organismos internacionales para verificar la protección contra fallos en cascada.

- Clase Main: En la prueba registré los tres subsistemas obligatorios, ejecuté un cambio de nivel de riesgo exitoso y luego una segunda escalada con fallo simulado en uno de los observadores para comprobar que los demás completan su auditoría y que el acta inmutable documenta tanto los éxitos como las incidencias.
***
# Ejecucion por consola
![Ejercicio 10.png](Ejercicio%2010.png)