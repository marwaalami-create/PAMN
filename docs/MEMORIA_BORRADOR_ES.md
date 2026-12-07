# Memoria del trabajo final PAMN — borrador

**Nombre de la aplicación:** StudyFlow
**Modalidad:** individual, autorizada por el docente
**Plataforma:** Android, Kotlin y Jetpack Compose
**Repositorio:** https://github.com/marwaalami-create/PAMN

> Borrador pendiente. Sustituir los campos restantes entre corchetes. El trabajo se realiza individualmente, con autorización confirmada por el docente. Las pruebas manuales realizadas en el emulador están registradas abajo; los casos no ejecutados siguen marcados como pendientes.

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

La navegación principal ofrece cuatro secciones: Hoy, Actividades, Materias y Enfoque. La interfaz visible y los mensajes están en español; las fechas se muestran con el formato local español. Las capturas reales están en `docs/evidence/`, incluidas la pantalla inicial, el formulario y la lista ordenada. Completar la comparación con los prototipos iniciales y comentar legibilidad y accesibilidad básica.

La paleta personalizada combina azul índigo para la acción principal, verde azulado para acciones secundarias y fondos claros para conservar contraste y legibilidad.

**Prototipos/capturas:** [insertar]
**Cambios de diseño:** [describir según el desarrollo real]

## 4. Arquitectura de la aplicación

La interfaz se desarrolla con Jetpack Compose. `StudyFlowViewModel` mantiene el estado observable y aplica las operaciones de alta y cambio de estado. `LocalStudyStore` serializa y guarda los datos localmente mediante preferencias de Android; las operaciones se ejecutan en `Dispatchers.IO`. Los modelos principales son `StudyTask`, `StudySubject` y `StudyFlowState`.

Insertar un diagrama que muestre: Compose UI → ViewModel → LocalStudyStore → SharedPreferences. Verificar y actualizar este diagrama con la arquitectura final.

## 5. Gestión y persistencia de datos

La aplicación guarda listas de materias y tareas en el almacenamiento privado de la aplicación. Cada tarea contiene identificador, título, materia, fecha y estado de finalización. Cada materia contiene identificador y nombre. Se eligió almacenamiento local por el volumen reducido y el uso individual sin necesidad de sincronización.

## 6. Desarrollo e implementación

El proyecto utiliza Kotlin, Android SDK, Jetpack Compose, Material 3, ViewModel y corrutinas. La serialización JSON se realiza en operaciones asíncronas sobre `Dispatchers.IO`. Entorno verificado el 7 de diciembre de 2026: Android Studio build AI-262.10968.63.2622.17032966, JDK 25.0.4.1, Gradle 9.5.0, AGP 9.3.1, API de compilación 37.1 y targetSdk 36.

**Estructura del proyecto:** `MainActivity` y `StudyFlowViewModel` en `it.studyflow.app`; `LocalStudyStore` en `data`; modelos y validador en `model`; pantallas y tema en `ui`.
**Decisiones técnicas y problemas resueltos:** AGP 9 integra Kotlin; se retiró el plugin Android Kotlin duplicado y se configuró el JVM target en `kotlin.compilerOptions`. Las dependencias requieren compile SDK 37.1; se mantiene targetSdk 36.

## 7. Pruebas y validación

Las pruebas unitarias se ejecutaron el 7 de diciembre de 2026: 5 correctas, 0 fallos y 0 errores (título vacío, título válido, fecha válida, fecha imposible y texto sobrante tras la fecha). `assembleDebug` también terminó correctamente. La prueba manual se realizó en `Medium_Phone_API_37.0` (emulator-5554, API 37), después de completar la sincronización de Gradle y arrancar la app desde Android Studio. Las capturas se guardan en `docs/evidence/`.

| ID | Caso | Resultado esperado | Resultado observado | Dispositivo/versión |
|---|---|---|---|---|
| T1 | Crear materia válida | Aparece en la lista | Superado; aparece “matematica” | Emulador API 37; `evidence/materia-creata.png` |
| T2 | Crear tarea con título y fecha | Aparece en la lista | Superado; guardada para el 7 de diciembre | Emulador API 37; `evidence/attivita-senza-materia.png` |
| T3 | Guardar tarea sin título | Se muestra validación | Superado; aparece “Inserisci un titolo.” | Emulador API 37; `evidence/titolo-vuoto-rifiutato.png` |
| T4 | Introducir fecha inexistente | Se rechaza la fecha | Superado en español: `2026-02-31` fue rechazado con un mensaje en español | Emulador API 37; `evidence/fecha-imposible-rechazada-espanol.png` |
| T5 | Completar y reabrir tarea | Cambia entre listas | Ambas transiciones se observaron durante la prueba. Falta capturar la tarea mientras está completada: la captura actual del filtro aparece vacía porque se tomó después de reabrirla. | Emulador API 37; `evidence/attivita-riaperta.png`, `evidence/filtro-completate-vuoto.png` |
| T6 | Cerrar y volver a abrir la app | Los datos siguen guardados | Superado tras force-stop y reapertura | Emulador API 37; `evidence/attivita-persistita.png`, `evidence/materie-persistite.png` |
| T7 | Iniciar, pausar y reiniciar timer | El contador responde | Superado; 25:00 → 24:58 → pausa → reset a 25:00 | Emulador API 37; `evidence/focus-in-pausa.png`, `evidence/focus-reset.png` |
| T8 | Crear tarea seleccionando “Sin materia” | Se guarda sin asignatura aunque existan materias | Superado; tarea guardada con “Senza materia” | Emulador API 37; `evidence/attivita-senza-materia.png` |

La ordenación se verificó visualmente en la compilación española: las fechas 7, 8, 9 y 10 de diciembre aparecen en orden cronológico aunque se añadieron fuera de orden. La compilación española rechazó también la fecha imposible `2026-02-31` y mostró el error en español. Las capturas están en `docs/evidence/actividades-ordenadas-espanol.png` y `docs/evidence/fecha-imposible-rechazada-espanol.png`.

En una sesión posterior, el emulador mostró un aviso de bloqueo de Android System UI. Tras reiniciarlo, se pudieron completar las verificaciones de orden y validación en español. Es un problema del entorno de emulación y no se atribuye a StudyFlow. Antes de entregar, volver a capturar el estado de una tarea completada y su filtro, que actualmente carecen de evidencia visual adecuada.

## 8. Proceso de desarrollo y gestión del proyecto

La rama main contiene commits descriptivos para la configuración, implementación y documentación. El repositorio público PAMN está en https://github.com/marwaalami-create/PAMN. Aún hay que organizar issues e hitos y preparar la release final. El enunciado prevé normalmente equipos de dos o tres estudiantes; el docente ha confirmado la autorización para realizar este trabajo individualmente.

**Autora y contribuciones:** trabajo realizado por una estudiante en modalidad individual, autorizada por el docente. Completar el nombre y describir las contribuciones propias según las instrucciones de entrega.
**Planificación y cambios:** [completar]
**Enlaces GitHub:** [completar]

## 9. Uso de herramientas de IA generativa

Se utilizó ChatGPT como apoyo para proponer StudyFlow, organizar requisitos y preparar una primera estructura de código y documentación. La autora debe revisar, adaptar y probar cada aportación, y explicar las decisiones durante la defensa. Añadir ejemplos representativos de instrucciones y resultados, e indicar qué partes se modificaron o descartaron. La responsabilidad del código final corresponde a la autora.

## 10. Conclusiones y trabajo futuro

Completar después de las pruebas: valorar qué objetivos se cumplieron con evidencias, describir dificultades y aprendizajes, y separar las funciones realmente entregadas de las mejoras futuras, como notificaciones, selección de materias y resúmenes de tiempo de estudio.

## Fuentes

- Android Developers, documentación oficial de Jetpack Compose y Android: [añadir páginas consultadas].
- Kotlin Documentation: [añadir páginas consultadas].
- Android Developers y Kotlin: consultar `DEPENDENCIAS_Y_FUENTES.md` y verificar las versiones reales al compilar.
- Gradle Wrapper 9.5.0, obtenido del repositorio oficial Gradle; Apache License 2.0.
- No se han añadido imágenes ni recursos gráficos externos al prototipo inicial.
