# Dependencias, herramientas y fuentes

## Herramientas y versiones declaradas

Verificar las versiones reales que Gradle resuelva y las instaladas en Android Studio antes de cerrar la memoria.

| Componente | Versión del proyecto | Uso |
|---|---:|---|
| Android Gradle Plugin | 9.3.0 | Compilación Android |
| Gradle Wrapper | 9.5.0 | Construcción reproducible en Windows |
| Kotlin | 2.4.10 | Lenguaje |
| Jetpack Compose BOM | 2026.11.01 | Versiones coordinadas de Compose |
| AndroidX Activity Compose | 1.13.0 | Integración de Compose con Activity |
| AndroidX Lifecycle | 2.11.1 | ViewModel y estado consciente del ciclo de vida |
| JUnit | 4.13.2 | Pruebas unitarias |

## Fuentes

- Android Developers, [configuración de Jetpack Compose](https://developer.android.com/develop/ui/compose/setup).
- Android Developers, [migración a Kotlin integrado en AGP 9](https://developer.android.com/build/migrate-to-built-in-kotlin); se elimina il plugin `org.jetbrains.kotlin.android`, il target JVM si configura con `kotlin.compilerOptions`.
- Android Developers, [versiones y compatibilidad del Android Gradle Plugin](https://developer.android.com/build/releases/about-agp).
- Kotlin, [notas de versiones](https://kotlinlang.org/docs/releases.html).
- Android Developers, [Compose BOM](https://developer.android.com/develop/ui/compose/bom).
- Android Developers, [versiones de Activity](https://developer.android.com/jetpack/androidx/releases/activity) y [Lifecycle](https://developer.android.com/jetpack/androidx/releases/lifecycle).
- Gradle, [repositorio fuente del wrapper](https://github.com/gradle/gradle/tree/v9.5.0/gradle/wrapper), Apache License 2.0.

No se han añadido imágenes ni recursos gráficos externos al prototipo inicial.
