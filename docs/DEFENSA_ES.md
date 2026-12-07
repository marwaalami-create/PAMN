# Guion de defensa individual

Duración del curso: 16 minutos por equipo; para la presentación individual se propone reservar unos 12 minutos para exposición y demostración y 4 minutos para preguntas. Ajustar el ritmo a las instrucciones de la docente.

## Presentación y demostración (unos 12 minutos)

1. **Finalidad y público (1 min):** StudyFlow reúne materias, fechas y tareas y permite iniciar un bloque de estudio. Está dirigida a estudiantes.
2. **Alcance y requisitos (1 min):** mostrar las cuatro secciones, explicar el timer fijo y el trabajo offline; delimitar las funciones que no se implementaron.
3. **Interfaz (2 min):** recorrer Hoy, Actividades, Materias y Enfoque; señalar que los textos y fechas están en español.
4. **Arquitectura y datos (2 min):** explicar `MainActivity`, Compose, `StudyFlowViewModel`/`StateFlow`, `LocalStudyStore`, SharedPreferences JSON y `Dispatchers.IO`.
5. **Demo funcional (4 min):** mostrar actividades ordenadas, filtro de completadas, añadir una actividad sin materia, provocar el rechazo de `2026-02-31`, y luego iniciar, pausar y reiniciar el timer. Mostrar una materia y sus datos persistidos tras reabrir la app.
6. **Pruebas, desarrollo y conclusión (2 min):** resumir cinco unit tests, pruebas manuales en API 37 e issues #1–#3/milestones 1–3; explicar cómo la etiqueta `v1.0.0` identifica el commit entregado, un problema encontrado, los límites del prototipo y el trabajo futuro.

## Preguntas (3–4 minutos)

Preparar explicaciones claras de la validación de fecha, `StateFlow`, corrutinas y `Dispatchers.IO`, estructura JSON, persistencia, por qué no se necesita servidor, decisión de usar SharedPreferences y posible migración a DataStore, contribuciones personales y uso de ChatGPT.

## Preparación

- Indicar Grupo P27 y el trabajo individual autorizado; explicar que, por decisión de la autora, el enlace aparece en la memoria y en `GitHub_URL.txt`.
- Iniciar `Medium_Phone_API_37.0` antes de la exposición y mantener preparados datos que permitan mostrar pendientes y completadas.
- Mostrar la etiqueta y release `v1.0.0` asociadas al commit final.
- Llevar `GitHub_URL.txt`, memoria final, código y APK debug si el entorno de presentación lo requiere.
- Ensayar sin leer las diapositivas y poder explicar el código de cada flujo.
