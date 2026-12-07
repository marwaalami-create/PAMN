# Dependencias, herramientas y fuentes

## Herramientas y versiones declaradas

Verificar las versiones reales que Gradle resuelva y las instaladas en Android Studio antes de cerrar la memoria.

| Componente | Versión del proyecto | Uso |
|---|---:|---|
| Android Gradle Plugin | 9.3.1 | Compilación Android |
| Gradle Wrapper | 9.5.0 | Construcción reproducible en Windows |
| Kotlin | 2.4.10 | Lenguaje |
| Jetpack Compose BOM | 2026.11.01 | Versiones coordinadas de Compose |
| AndroidX Activity Compose | 1.13.0 | Integración de Compose con Activity |
| AndroidX Lifecycle | 2.11.1 | ViewModel y estado consciente del ciclo de vida |
| JUnit | 4.13.2 | Pruebas unitarias |

Compilación configurada con API 37.1 (compileSdk 37, minor API 1) y targetSdk 36. El 7 de diciembre de 2026, testDebugUnitTest pasó con 5 pruebas y assembleDebug generó el APK. Los flujos manuales principales se verificaron en `Medium_Phone_API_37.0` (API 37); la evidencia está en `docs/evidence/`. Queda pendiente comprobar visualmente el orden con varias fechas y validar manualmente una fecha imposible.

## Fuentes

- Android Developers, [configuración de Jetpack Compose](https://developer.android.com/develop/ui/compose/setup).
- Android Developers, [migración a Kotlin integrado en AGP 9](https://developer.android.com/build/migrate-to-built-in-kotlin): se elimina el plugin `org.jetbrains.kotlin.android` y se configura el destino JVM con `kotlin.compilerOptions`.
- Android Developers, [versiones mínimas de Android Studio y AGP para API 37.1](https://developer.android.com/build/releases/about-agp) y [sintaxis de versión menor de compile SDK](https://developer.android.com/reference/tools/gradle-api/9.3/com/android/build/api/dsl/CompileSdkSpec).
- Android Developers, [versiones y compatibilidad del Android Gradle Plugin](https://developer.android.com/build/releases/about-agp).
- Kotlin, [notas de versiones](https://kotlinlang.org/docs/releases.html).
- Android Developers, [Compose BOM](https://developer.android.com/develop/ui/compose/bom).
- Android Developers, [versiones de Activity](https://developer.android.com/jetpack/androidx/releases/activity) y [Lifecycle](https://developer.android.com/jetpack/androidx/releases/lifecycle).
- Gradle, [repositorio fuente del wrapper](https://github.com/gradle/gradle/tree/v9.5.0/gradle/wrapper), Apache License 2.0.

No se han añadido imágenes ni recursos gráficos externos al prototipo inicial.
