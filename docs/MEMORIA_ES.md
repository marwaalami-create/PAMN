# Memoria del trabajo final PAMN

- **Nombre de la aplicación:** StudyFlow
- **Modalidad:** proyecto individual
- **Grupo:** P27 — proyecto individual
- **Plataforma:** Android, Kotlin y Jetpack Compose
- **Repositorio:** https://github.com/marwaalami-create/PAMN
- **Fechas de las pruebas registradas:** 7–8 de diciembre de 2026

> Grupo P27 — proyecto individual. Por decisión de la autora, el enlace al repositorio aparece en esta memoria y en `GitHub_URL.txt`.

## 1. Introducción y objetivos

StudyFlow es una agenda de estudio para estudiantes. Reúne materias, actividades con fecha de entrega, tareas pendientes o completadas y un temporizador de concentración. Su objetivo es facilitar una vista rápida de las próximas obligaciones y un inicio sencillo de sesión de estudio.

El público objetivo son estudiantes que quieren organizar su trabajo desde el teléfono. El prototipo se ejecuta en Android y funciona sin cuenta y sin conexión. El alcance incluye crear, editar y eliminar materias y actividades, asignar una materia de forma opcional, ordenar por fecha, cambiar el estado, conservar datos localmente y usar un temporizador fijo de 25 minutos.

## 2. Análisis de requisitos

**Actora:** una estudiante que crea materias, añade actividades, consulta fechas y actualiza su progreso.

| ID | Requisito funcional | Verificación |
|---|---|---|
| RF1 | Mostrar actividades ordenadas por fecha de entrega. | Fechas 7–10 de diciembre ordenadas en el emulador. |
| RF2 | Crear materias y evitar nombres vacíos o duplicados. | Alta y rechazo de duplicado observados. |
| RF3 | Crear actividades con título y fecha válidos; la materia es opcional. | Alta válida, alta sin materia y rechazo de 2026-02-31 observados. |
| RF4 | Marcar una actividad completada y volver a abrirla. | Transiciones observadas; filtro con actividades completadas capturado. |
| RF5 | Filtrar actividades pendientes y completadas. | Ambos estados visibles durante la prueba. |
| RF6 | Iniciar, pausar y reiniciar el temporizador. | 25:00 → 24:53, pausa a 24:47 y reset a 25:00. |
| RF7 | Conservar materias y actividades tras cerrar y abrir. | Datos visibles tras force-stop y reapertura. |
| RF8 | Editar y eliminar actividades. | Operaciones de actualización y borrado cubiertas por tests unitarios del reducer. |
| RF9 | Editar materias y conservar sus referencias en las actividades. | Renombrado cubierto por test unitario; la UI actualiza también las actividades asociadas. |
| RF10 | Eliminar materias sin eliminar actividades. | Test unitario comprueba que las actividades quedan sin materia asignada. |

**Requisitos no funcionales verificables:** el acceso a almacenamiento se ejecuta en `Dispatchers.IO`; las materias y actividades siguen disponibles al reabrir la app; la UI y las fechas se muestran en español; los flujos principales funcionan sin cuenta ni servicio de red. La comprobación de latencia, TalkBack y otros tamaños de pantalla queda fuera de esta versión.

## 3. Diseño de interfaz y experiencia de usuario

La barra inferior conduce a Hoy, Actividades, Materias y Enfoque. Los formularios permiten añadir y modificar materias y actividades; los menús de cada elemento ofrecen edición y eliminación con confirmación. Al eliminar una materia, las actividades asociadas se conservan sin materia. El selector de actividades separa pendientes de completadas. La interfaz está en español y las fechas se formatean con `es-ES`; no hay selector de idioma.

El tema usa fondos claros, azul índigo para la acción principal y verde azulado para la sección seleccionada. El formulario muestra errores junto al campo inválido. Las capturas reales de Hoy, Actividades, Materias, Enfoque y validaciones se conservan en `docs/evidence/`.

No se guardó un prototipo formal antes de implementar. La navegación en cuatro secciones, las materias opcionales y el temporizador fijo se eligieron para mantener un organizador personal pequeño y utilizable sin conexión. El wireframe de esta memoria es una reconstrucción del producto actual a partir de esos requisitos; no permite afirmar qué cambió respecto a un diseño inicial inexistente. Las pruebas de legibilidad se limitaron a un teléfono virtual; TalkBack, contraste medido y tabletas no se evaluaron.

## 4. Arquitectura de la aplicación

`MainActivity` aloja una interfaz de una sola actividad construida con Jetpack Compose. `StudyFlowViewModel` mantiene `StudyFlowState` mediante `StateFlow` y coordina las operaciones. `StudyFlowReducer` contiene transformaciones puras para ordenar, filtrar, editar y eliminar datos; `LocalStudyStore` lee y escribe las listas JSON en `SharedPreferences` privado. Las operaciones de acceso y serialización se ejecutan mediante `Dispatchers.IO`.

```mermaid
flowchart LR
  UI[Compose UI] --> VM[StudyFlowViewModel / StateFlow]
  VM --> Store[LocalStudyStore]
  Store --> Prefs[SharedPreferences privado / JSON]
```

La división separa presentación, estado y almacenamiento. Es suficiente para un prototipo individual y de datos reducidos; una evolución con más entidades podría introducir un repositorio y DataStore o una base de datos.

## 5. Gestión y persistencia de datos

`StudyTask` contiene identificador, título, materia, fecha en milisegundos y estado de finalización. `StudySubject` contiene identificador y nombre. `StudyFlowState` contiene ambas listas y el indicador de carga.

Las listas se serializan como arrays JSON en dos claves de SharedPreferences dentro del almacenamiento privado. No se usa base de datos porque el volumen es pequeño y no hay consultas relacionales ni sincronización. Android Developers recomienda DataStore para proyectos nuevos; mantener SharedPreferences en este MVP simplifica el alcance, pero es una limitación técnica conocida y una posible migración futura. El temporizador no persiste y se reinicia a 25 minutos al volver a Enfoque.

## 6. Desarrollo e implementación

El código se organiza en `ui` (pantallas y tema), `model` (modelos y validador), `data` (almacén local), `StudyFlowViewModel` y `MainActivity`. Se utiliza Kotlin, Android SDK, Jetpack Compose, Material 3, AndroidX Lifecycle, corrutinas y JUnit. No se conectan servicios, APIs ni recursos externos.

Versiones registradas: Android Studio AI-262.10968.63.2622.17032966, JDK 25.0.4.1, Gradle Wrapper 9.5.0, Android Gradle Plugin 9.3.1, Kotlin 2.4.10, Compose BOM 2026.11.01, compileSdk 37.1, targetSdk 36 y minSdk 26. La UI fija en español reside en `StudyFlowApp.kt`; el formateo de fechas usa `Locale.forLanguageTag("es-ES")`.

El acceso a almacenamiento se realiza en `Dispatchers.IO` para no detener la interfaz. La rama `main` reúne el trabajo. Durante la primera sincronización hubo que alinear Android Gradle Plugin, Kotlin y el compile SDK de las dependencias. En una sesión el emulador mostró un aviso de bloqueo de Android System UI; tras reiniciarlo se completaron las verificaciones, por lo que no se atribuye el aviso a la aplicación.

## 7. Pruebas y validación

El 7 de diciembre de 2026 pasaron las cinco pruebas del validador y `assembleDebug` generó el APK. El 8 de diciembre, la suite ampliada pasó sus 12 pruebas unitarias. Las pruebas manuales registradas se hicieron en `Medium_Phone_API_37.0`, Android API 37.

| Caso | Resultado esperado | Resultado observado |
|---|---|---|
| Crear materia y evitar duplicado | Materia visible; el duplicado se rechaza | Superado; evidencias en `docs/evidence/materia-creata.png` y `materia-duplicata-rifiutata.png`. |
| Crear actividad y ordenarla | Se guarda con fecha y queda en orden cronológico | Superado; cuatro fechas (7–10 dic), `actividades-ordenadas-espanol.png`. |
| Introducir fecha inexistente | Se rechaza y se explica el formato | Superado; `2026-02-31` rechazada en español, `fecha-imposible-rechazada-espanol.png`. |
| Título vacío | No se guarda y se muestra un error en español | Captura de la versión previa; el test actual comprueba el mensaje del validador. No se repitió la prueba visual por el bloqueo del AVD. |
| Completar, filtrar y reabrir | Cambia de lista y vuelve a pendientes al reabrir | Superado; `actividades-completadas-espanol.png` más `attivita-riaperta.png`. |
| Cerrar y abrir | Los datos siguen disponibles | Superado con force-stop y reapertura; capturas de persistencia en `docs/evidence/`. |
| Temporizador | Cuenta, se pausa y se reinicia | Superado en español; `enfoque-pausado-espanol.png` y `enfoque-reinicio-espanol.png`. |

La suite tiene 12 pruebas unitarias: cinco del validador y siete transformaciones del reducer (orden, filtros, edición/eliminación y manejo de materias). `testDebugUnitTest` pasó el 8 de diciembre de 2026 en la rama de mejora. Las funciones CRUD nuevas están verificadas por lógica unitaria y compilación; no se registran como prueba manual porque el AVD mostró de nuevo el aviso «System UI isn't responding» al intentar repetirla. No se hicieron pruebas de UI instrumentadas ni compatibilidad en varios tamaños o versiones de Android.

## 8. Proceso de desarrollo y gestión del proyecto

El trabajo se organizó en análisis, MVP, validación y preparación de entrega. Es un proyecto individual. El seguimiento del MVP se formalizó el 7 de diciembre de 2026, al cierre de esa etapa, sin retrofechar issues: [issue #1 — análisis y MVP](https://github.com/marwaalami-create/PAMN/issues/1) y [issue #2 — pruebas y UI española](https://github.com/marwaalami-create/PAMN/issues/2) están cerradas; [issue #3 — entrega final](https://github.com/marwaalami-create/PAMN/issues/3) registra la preparación de la primera versión. Las milestones iniciales son [M1](https://github.com/marwaalami-create/PAMN/milestone/1), [M2](https://github.com/marwaalami-create/PAMN/milestone/2) y [M3](https://github.com/marwaalami-create/PAMN/milestone/3). La etiqueta/release `v1.0.0` corresponde a esa entrega.

La revisión posterior se registró el 8 de diciembre de 2026, sin cambiar las fechas anteriores: [issue #4 — completar CRUD y ampliar pruebas](https://github.com/marwaalami-create/PAMN/issues/4), en [M4 — Mejora CRUD y calidad](https://github.com/marwaalami-create/PAMN/milestone/4). Los cambios se desarrollaron en la [rama improve/complete-crud-validation](https://github.com/marwaalami-create/PAMN/tree/improve/complete-crud-validation) y se integraron mediante la [PR #5](https://github.com/marwaalami-create/PAMN/pull/5). La release `v1.1.0` identifica la versión con CRUD completo y 12 pruebas unitarias.

La autora definió la idea StudyFlow, eligió Android/Kotlin debido a que trabaja en Windows sin Mac, y pidió que la interfaz final estuviera en español. ChatGPT asistió en la estructura inicial, cambios de código, traducción, pruebas, documentación y preparación de la defensa. La contribución y comprensión personal del código se deben revisar y describir con precisión antes de presentar.

## 9. Uso de herramientas de IA generativa

Se utilizó ChatGPT/Codex para explicar el enunciado, proponer y estructurar StudyFlow, preparar componentes Kotlin/Compose y la persistencia, revisar mensajes de validación, traducir la interfaz al español, formular casos de prueba y redactar documentación y guion de defensa.

Ejemplos representativos de instrucciones: «spiegami in italiano che devo fare», «aiutami a fare tutto», «StudyFlow», «Passiamo ad Android / Kotlin» y «ma l'app può essere messa in spagnolo?». Los resultados incluyeron el esqueleto funcional, la traducción, los 12 unit tests y la documentación del proyecto. La decisión de cambiar de iOS a Android respondió a la disponibilidad de Windows; la UI en español se verificó en el emulador. El código y los documentos son responsabilidad de la estudiante: debe leerlos, adaptarlos y explicar decisiones y resultados en la defensa; no se deben presentar como autoría personal cambios que no comprenda.

## 10. Conclusiones y trabajo futuro

La versión actual permite crear, editar, eliminar y organizar materias y actividades, ordenar por fecha, filtrar el progreso, conservar datos localmente y usar un temporizador. La compilación, 12 unit tests y las pruebas manuales previas ofrecen evidencia del funcionamiento; las nuevas opciones CRUD se han comprobado mediante tests unitarios, sin afirmar una prueba visual que no se ha registrado. El alcance se mantiene pequeño y disponible sin red.

Las limitaciones actuales son el timer fijo y no persistente, los textos en una única lengua y el almacenamiento SharedPreferences pese a la recomendación de DataStore. Como trabajo futuro se proponen un selector de idioma mediante recursos Android, DataStore, notificaciones de vencimiento, pruebas de UI, accesibilidad y validación en más tamaños de pantalla.

**Reflexión personal.** La IA fue un apoyo muy importante para desarrollar StudyFlow, sobre todo al escribir y revisar código y resolver dudas de Android. Tomé sus propuestas como punto de partida y las contrasté con la aplicación y las pruebas documentadas antes de incorporarlas. También tomé decisiones sobre el alcance, el paso de iOS a Android por trabajar con Windows y el idioma español de la interfaz. El proceso me ayudó a relacionar la interfaz con el estado y el almacenamiento local. Para la defensa debo explicar las decisiones y el código que presento; la responsabilidad por el resultado final sigue siendo mía.

## Fuentes

- Android Developers, [Quick start de Jetpack Compose](https://developer.android.com/develop/ui/compose/setup).
- Android Developers, [Guía de arquitectura de aplicaciones](https://developer.android.com/topic/architecture).
- Android Developers, [SharedPreferences y datos de aplicación](https://developer.android.com/training/data-storage/shared-preferences).
- Android Developers, [Kotlin integrado en AGP 9](https://developer.android.com/build/migrate-to-built-in-kotlin) y [versiones del Android Gradle Plugin](https://developer.android.com/build/releases/about-agp).
- Kotlin, [coroutines](https://kotlinlang.org/docs/coroutines-overview.html).
- Gradle, [Gradle Wrapper 9.5](https://docs.gradle.org/9.5.0/userguide/gradle_wrapper.html).
- Fechas de consulta y dependencias: 7 de diciembre de 2026; versiones exactas en `docs/DEPENDENCIAS_Y_FUENTES.md`.
