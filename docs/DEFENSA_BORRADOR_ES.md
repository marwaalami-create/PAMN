# Guion de defensa — borrador

El documento del curso reserva 16 minutos para la defensa, incluidas las preguntas. Como el trabajo está autorizado en modalidad individual, adaptar el ritmo y la demostración a una sola presentadora, siguiendo las indicaciones del profesor.

## Presentación y demostración — unos 12 minutos

1. **Finalidad y usuarios (1 min):** qué problema resuelve StudyFlow y para quién.
2. **Requisitos y alcance (1 min):** funciones incluidas y decisiones de no incorporar cuenta o servidor.
3. **Interfaz y navegación (2 min):** mostrar Hoy, Actividades, Materias y Focus.
4. **Arquitectura y datos (2 min):** Compose, ViewModel, almacenamiento local y operaciones de I/O. La interfaz está en español y no requiere conexión.
5. **Demo funcional (4 min):** mostrar que las actividades quedan ordenadas por fecha, crear una actividad con fecha inválida para enseñar la validación, marcar una tarea completada, cerrar/abrir y mostrar persistencia; iniciar/pausar/resetear el temporizador.
6. **Pruebas, desarrollo y conclusión (2 min):** mostrar las cinco pruebas unitarias correctas, la matriz de pruebas manuales, el repositorio y la versión final. Mostrar las capturas del orden cronológico y del rechazo de `2026-02-31` en español. Explicar que el emulador tuvo un aviso de bloqueo de Android System UI, pero se reinició y se completaron esas pruebas. Queda por conseguir una captura correcta del estado completado y del filtro correspondiente.

## Preguntas — 3 a 4 minutos

Prepararse para explicar validaciones, persistencia, corrutinas, decisiones de arquitectura, límites conocidos, contribuciones propias y uso de IA. La estudiante debe poder explicar el código trabajado y el funcionamiento general.

## Preparación antes de presentar

- Ensayar una vez con el AVD `Medium_Phone_API_37.0` ya configurado; conservar la app y los datos de demostración preparados.
- Añadir datos de demo o practicar el recorrido desde una base vacía.
- Confirmar que la etiqueta/release corresponde al commit entregado.
- Llevar capturas o un APK de demostración si el entorno de presentación lo requiere.
- No presentar los resultados de prueba como hechos hasta ejecutarlos.
