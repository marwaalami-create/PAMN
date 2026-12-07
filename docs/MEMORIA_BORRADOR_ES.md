# Memoria del trabajo final PAMN — borrador

**Nombre de la aplicación:** StudyFlow  
**Número del grupo:** [completar]  
**Plataforma:** Android, Kotlin y Jetpack Compose  
**Repositorio:** [añadir enlace]  

> Borrador pendiente. Sustituir todos los campos entre corchetes y ajustar cada apartado a la implementación real. No afirmar pruebas, aportaciones ni resultados que no se hayan realizado.

## 1. Introducción y objetivos

StudyFlow es una aplicación para ayudar a estudiantes a organizar materias, tareas y fechas de entrega, y a iniciar sesiones de estudio con un temporizador. El público objetivo son estudiantes que necesitan una agenda de estudio sencilla y disponible sin conexión.

El alcance inicial incluye creación de materias y tareas, consulta de tareas pendientes y completadas, persistencia local y un temporizador de 25 minutos. No incluye cuentas, sincronización entre dispositivos ni servicios remotos.

## 2. Análisis de requisitos

### Requisitos funcionales

- RF1: mostrar las tareas ordenadas por fecha de entrega.
- RF2: crear materias evitando nombres vacíos o duplicados.
- RF3: crear tareas con título y fecha válidos; la materia es opcional.
- RF4: marcar una tarea como completada y volver a abrirla.
- RF5: filtrar tareas pendientes y completadas.
- RF6: iniciar, pausar y reiniciar el temporizador.
- RF7: conservar los datos después de cerrar y volver a abrir la aplicación.

### Requisitos no funcionales

- RNF1: mantener los datos en el dispositivo y poder usar la aplicación sin conexión.
- RNF2: realizar las operaciones de almacenamiento fuera del hilo de interfaz.
- RNF3: validar entradas y mostrar mensajes claros.
- RNF4: mantener una navegación comprensible en los tamaños de pantalla probados.

## 3. Diseño de interfaz y experiencia de usuario

La navegación principal ofrece cuatro secciones: Hoy, Actividades, Materias y Focus. Adjuntar capturas reales de la versión final. Explicar los cambios entre los prototipos iniciales y la interfaz implementada, y comentar legibilidad y accesibilidad básica.

La paleta personalizada combina azul índigo para la acción principal, verde azulado para acciones secundarias y fondos claros para conservar contraste y legibilidad.

**Prototipos/capturas:** [insertar]  
**Cambios de diseño:** [describir según el desarrollo real]

## 4. Arquitectura de la aplicación

La interfaz se desarrolla con Jetpack Compose. `StudyFlowViewModel` mantiene el estado observable y aplica las operaciones de alta y cambio de estado. `LocalStudyStore` serializa y guarda los datos localmente mediante preferencias de Android; las operaciones se ejecutan en `Dispatchers.IO`. Los modelos principales son `StudyTask`, `StudySubject` y `StudyFlowState`.

Insertar un diagrama que muestre: Compose UI → ViewModel → LocalStudyStore → SharedPreferences. Verificar y actualizar este diagrama con la arquitectura final.

## 5. Gestión y persistencia de datos

La aplicación guarda listas de materias y tareas en el almacenamiento privado de la aplicación. Cada tarea contiene identificador, título, materia, fecha y estado de finalización. Cada materia contiene identificador y nombre. Se eligió almacenamiento local por el volumen reducido y el uso individual sin necesidad de sincronización.

## 6. Desarrollo e implementación

El proyecto utiliza Kotlin, Android SDK, Jetpack Compose, Material 3, ViewModel y corrutinas. La serialización JSON se realiza en operaciones asíncronas sobre `Dispatchers.IO`. Completar con versiones definitivas de herramientas y dependencias una vez que Gradle se sincronice.

**Estructura del proyecto:** [actualizar con los paquetes finales]  
**Decisiones técnicas y problemas resueltos:** [documentar]

## 7. Pruebas y validación

Se han preparado pruebas unitarias para validar títulos y fechas, además de casos manuales para alta, finalización, persistencia y temporizador. Completar la tabla solo después de ejecutarlos en Android Studio y registrar dispositivo/emulador, versión de Android y resultado observado.

| ID | Caso | Resultado esperado | Resultado observado | Dispositivo/versión |
|---|---|---|---|---|
| T1 | Crear materia válida | Aparece en la lista | [pendiente] | [pendiente] |
| T2 | Crear tarea completa | Aparece ordenada por fecha | [pendiente] | [pendiente] |
| T3 | Guardar tarea sin título | Se muestra validación | [pendiente] | [pendiente] |
| T4 | Introducir fecha inexistente | Se rechaza la fecha | [pendiente] | [pendiente] |
| T5 | Completar y reabrir tarea | Cambia entre listas | [pendiente] | [pendiente] |
| T6 | Cerrar y volver a abrir la app | Los datos siguen guardados | [pendiente] | [pendiente] |
| T7 | Iniciar, pausar y reiniciar timer | El contador responde | [pendiente] | [pendiente] |
| T8 | Crear tarea seleccionando “Sin materia” | Se guarda sin asignatura aunque existan materias | [pendiente] | [pendiente] |

## 8. Proceso de desarrollo y gestión del proyecto

Describir las fases y el reparto real del trabajo. Incluir enlaces a issues, hitos y pull requests representativos, y explicar la contribución individual. El enunciado prevé equipos de dos o tres; confirmar con el docente que se acepta una entrega individual antes de cerrar este apartado.

**Equipo y contribuciones:** [completar, sin incluir nombres en la portada]  
**Planificación y cambios:** [completar]  
**Enlaces GitHub:** [completar]

## 9. Uso de herramientas de IA generativa

Se utilizó ChatGPT como apoyo para proponer StudyFlow, organizar requisitos y preparar una primera estructura de código y documentación. El equipo debe revisar, adaptar y probar cada aportación, y explicar las decisiones durante la defensa. Añadir ejemplos representativos de instrucciones y resultados, e indicar qué partes se modificaron o descartaron. La responsabilidad del código final corresponde al equipo.

## 10. Conclusiones y trabajo futuro

Completar después de las pruebas: valorar qué objetivos se cumplieron con evidencias, describir dificultades y aprendizajes, y separar las funciones realmente entregadas de las mejoras futuras, como notificaciones, selección de materias y resúmenes de tiempo de estudio.

## Fuentes

- Android Developers, documentación oficial de Jetpack Compose y Android: [añadir páginas consultadas].
- Kotlin Documentation: [añadir páginas consultadas].
- Android Developers y Kotlin: consultar `DEPENDENCIAS_Y_FUENTES.md` y verificar las versiones reales al compilar.
- Gradle Wrapper 9.5.0, obtenido del repositorio oficial Gradle; Apache License 2.0.
- No se han añadido imágenes ni recursos gráficos externos al prototipo inicial.
