# Dependencias, herramientas y fuentes

## Versiones declaradas y probadas

| Componente | Versión | Uso |
|---|---:|---|
| Android Studio | AI-262.10968.63.2622.17032966 | IDE y emulador |
| JDK | 25.0.4.1 | Ejecución de Gradle |
| Android Gradle Plugin | 9.3.1 | Compilación Android |
| Gradle Wrapper | 9.5.0 | Construcción reproducible |
| Kotlin | 2.4.10 | Lenguaje |
| Jetpack Compose BOM | 2026.11.01 | Versiones coordinadas de Compose |
| AndroidX Activity Compose | 1.13.0 | Integración de Compose con Activity |
| AndroidX Lifecycle | 2.11.1 | ViewModel y estado consciente del ciclo de vida |
| JUnit | 4.13.2 | Pruebas unitarias |
| SDK | compileSdk 37.1; targetSdk 36; minSdk 26 | Plataforma Android |

Las versiones se declaran en `gradle/libs.versions.toml` y `app/build.gradle.kts`. El 7 de diciembre de 2026 `testDebugUnitTest` pasó con cinco pruebas y `assembleDebug` generó el APK. El 8 de diciembre de 2026 la suite ampliada pasó 12 pruebas y se generó la versión 1.1.0. Las pruebas manuales documentadas se realizaron en `Medium_Phone_API_37.0` (API 37). El registro actualizado está en `docs/MATRIZ_REQUISITI_Y_EVIDENZE.md`.

## Decisiones sobre datos y servicios

La versión almacena listas JSON pequeñas en SharedPreferences privado y hace el acceso en `Dispatchers.IO`. La aplicación funciona sin cuenta, backend, API externa ni permiso de Internet. SharedPreferences se eligió por la sencillez del MVP; Android Developers recomienda DataStore para nuevos desarrollos, por lo que la migración es una mejora futura si la aplicación evoluciona. La limitación se explica en la memoria.

No se añaden recursos gráficos de terceros. Las imágenes de `docs/evidence/` son capturas del emulador de la propia aplicación.

## Fuentes oficiales consultadas (7 de diciembre de 2026)

- Android Developers, [Quick start de Jetpack Compose](https://developer.android.com/develop/ui/compose/setup).
- Android Developers, [Guía de arquitectura de aplicaciones](https://developer.android.com/topic/architecture).
- Android Developers, [SharedPreferences y datos de aplicación](https://developer.android.com/training/data-storage/shared-preferences) (incluye la recomendación de DataStore para nuevos proyectos).
- Android Developers, [Kotlin integrado en AGP 9](https://developer.android.com/build/migrate-to-built-in-kotlin).
- Android Developers, [compatibilidad y versiones de Android Gradle Plugin](https://developer.android.com/build/releases/about-agp).
- Kotlin, [coroutines](https://kotlinlang.org/docs/coroutines-overview.html).
- Gradle 9.5, [Gradle Wrapper](https://docs.gradle.org/9.5.0/userguide/gradle_wrapper.html) y [código fuente del wrapper](https://github.com/gradle/gradle/tree/v9.5.0/gradle/wrapper) (Apache License 2.0).

Las librerías de AndroidX, Compose, Kotlin y JUnit usan las licencias publicadas por sus respectivos proyectos. El repositorio incluye el Gradle Wrapper estándar; no se incluyen credenciales.
