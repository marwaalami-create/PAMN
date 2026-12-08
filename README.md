# StudyFlow

StudyFlow es una aplicación Android nativa para organizar materias y actividades de estudio, consultar las próximas fechas y usar un temporizador de concentración. La interfaz de la versión actual está en español y los datos se guardan localmente.

- **Autora:** @marwaalami-create (proyecto individual).
- **Plataforma:** Android, Kotlin y Jetpack Compose.
- **Repositorio:** https://github.com/marwaalami-create/PAMN (también en `GitHub_URL.txt`).

## Funciones

- Crear materias y rechazar nombres vacíos o duplicados.
- Añadir actividades con título, fecha y materia opcional; editarlas o eliminarlas.
- Editar y eliminar materias; al eliminar una materia, sus actividades se conservan sin materia asignada.
- Ordenar las actividades por fecha, filtrarlas y marcarlas como completadas o pendientes.
- Usar un temporizador de concentración de 25 minutos con iniciar, pausar y reiniciar.
- Conservar materias y actividades en el almacenamiento privado del dispositivo.

La aplicación no requiere cuentas, servidor ni permisos de red. La selección de idioma es fija en español; no hay un selector de idioma en esta versión.

## Capturas reales del emulador

| Hoy | Actividades pendientes y completadas | Materias | Enfoque |
|---|---|---|---|
| ![Inicio en español](docs/evidence/inicio-demo-espanol.png) | ![Filtro de actividades completadas en español](docs/evidence/completadas-demo-espanol.png) | ![Materias en español](docs/evidence/materias-demo-espanol.png) | ![Temporizador en español](docs/evidence/enfoque-demo-espanol.png) |

Más pruebas: [actividades ordenadas](docs/evidence/actividades-ordenadas-espanol.png), [fecha imposible rechazada](docs/evidence/fecha-imposible-rechazada-espanol.png), [timer pausado](docs/evidence/enfoque-pausado-espanol.png) y [timer reiniciado](docs/evidence/enfoque-reinicio-espanol.png).

## Arquitectura

```mermaid
flowchart LR
    UI[Jetpack Compose UI] --> VM[StudyFlowViewModel / StateFlow]
    VM --> Store[LocalStudyStore]
    Store --> Prefs[SharedPreferences privado / JSON]
```

La actividad principal aloja la interfaz. El ViewModel mantiene el estado observable y delega la lectura y escritura JSON al almacén local. La serialización y el acceso a datos se ejecutan en `Dispatchers.IO`.

## Herramientas y versiones

| Herramienta | Versión/configuración |
|---|---|
| Android Studio | AI-262.10968.63.2622.17032966 |
| JDK | 25.0.4.1 (JBR incluido con Android Studio) |
| Gradle Wrapper | 9.5.0 |
| Android Gradle Plugin | 9.3.1 |
| Kotlin | 2.4.10 |
| Jetpack Compose BOM | 2026.11.01 |
| compileSdk / targetSdk / minSdk | 37.1 / 36 / 26 |

Consulta [`docs/DEPENDENCIAS_Y_FUENTES.md`](docs/DEPENDENCIAS_Y_FUENTES.md) para las dependencias, fuentes y decisiones sobre almacenamiento.

## Abrir, compilar y ejecutar en Windows

1. Abre en Android Studio la carpeta raíz que contiene `settings.gradle.kts`.
2. Espera a que termine **Sync Project with Gradle Files**.
3. Inicia un emulador Android 37 desde **Device Manager** o conecta un teléfono Android con depuración USB.
4. Selecciona `app` y pulsa **Run ▶**.

En PowerShell, desde la raíz del proyecto:

```powershell
.\gradlew.bat testDebugUnitTest
.\gradlew.bat assembleDebug
```

La suite actual incluye doce pruebas unitarias del validador y del reducer. El resultado registrado y las pruebas manuales están en [`docs/MATRIZ_REQUISITI_Y_EVIDENZE.md`](docs/MATRIZ_REQUISITI_Y_EVIDENZE.md). La guía detallada de Android Studio está en [`docs/AVVIO_ANDROID_STUDIO_IT.md`](docs/AVVIO_ANDROID_STUDIO_IT.md).

El APK de demostración se genera en `app/build/outputs/apk/debug/app-debug.apk`. No es una publicación de Google Play.

## Proyecto PAMN

Seguimiento: [M1 — MVP](https://github.com/marwaalami-create/PAMN/milestone/1), [M2 — validación](https://github.com/marwaalami-create/PAMN/milestone/2), [M3 — entrega](https://github.com/marwaalami-create/PAMN/milestone/3); [issues #1–#3](https://github.com/marwaalami-create/PAMN/issues). La versión final se identifica con la [release v1.1.0](https://github.com/marwaalami-create/PAMN/releases/tag/v1.1.0), con CRUD completo y doce pruebas unitarias; la [release v1.0.0](https://github.com/marwaalami-create/PAMN/releases/tag/v1.0.0) conserva el MVP inicial.

- [Memoria del proyecto](docs/StudyFlow_memoria.pdf)
- [Presentación para la defensa](docs/StudyFlow_defensa.pptx)
- [Guion de defensa](docs/DEFENSA_ES.md)
- [Plan del proyecto](PROJECT_PLAN.md)
- [Plan de GitHub](docs/GITHUB_PLAN.md)

No se usan APIs, servicios externos ni imágenes de terceros. Los recursos visuales de `docs/evidence/` son capturas producidas por el emulador durante las pruebas.
