# StudyFlow

App Android nativa per organizzare materie, attività e sessioni di studio. Il progetto usa Kotlin e Jetpack Compose. I dati restano sul dispositivo.

## Stato del progetto

Android Studio e Android SDK sono installati. Il 7 dicembre 2026 `testDebugUnitTest` è passato (5 test, 0 errori) e `assembleDebug` ha creato l'APK. La configurazione usa AGP 9.3.1 e compile SDK 37.1; targetSdk resta 36. I flussi principali sono stati provati sull'emulatore `Medium_Phone_API_37.0` (API 37); le schermate sono raccolte in [docs/evidence](docs/evidence/). Restano da verificare visivamente l'ordine con più scadenze e, nell'interfaccia, una data impossibile.

## Avvio

Segui `docs/AVVIO_ANDROID_STUDIO_IT.md` per aprire il progetto, avviare un emulatore, provare l'app e completare le verifiche manuali.

Da PowerShell, con JDK e Android SDK installati:

```powershell
.\gradlew.bat testDebugUnitTest
.\gradlew.bat assembleDebug
```

## Funzioni previste

- Creazione delle materie.
- Creazione di attività con materia facoltativa e scadenza.
- Elenco delle attività e marcatura come completate.
- Timer di studio.
- Salvataggio locale dei dati.

## Scelte tecniche

UI in Jetpack Compose; stato e logica in un ViewModel; repository locale per i dati. Per il piccolo volume previsto, l'archiviazione locale delle attività è sufficiente; non sono previsti login, server o API esterne. La serializzazione e la scrittura vengono eseguite su `Dispatchers.IO`.

## Consegna PAMN da completare

- La bozza impaginata della memoria è in `docs/StudyFlow_memoria_borrador.pdf`; usarla come struttura e sostituire i segnaposto dopo compilazione e prove.
- Il guion della difesa è in `docs/DEFENSA_BORRADOR_ES.md`.
- Inserire il link del repository GitHub in un file `.txt` separato.
- Preparare la memoria PDF con i dieci punti dell'enunciato.
- Registrare issue, milestone, commit e revisioni durante lo sviluppo.
- Usare `docs/MATRIZ_REQUISITI_Y_EVIDENZE.md` per raccogliere prove reali dei requisiti funzionali e non funzionali.
- Creare una release/tag collegata al commit finale.
- Compilare e provare l'app su dispositivi o emulatori reali, registrando i risultati effettivi.
- Modalità individuale confermata dal docente; indicare nella memoria il numero del gruppo assegnato dal corso, se esiste. L'enunciato prevede normalmente gruppi di due o tre.

## Repository e APK

- Repository: <https://github.com/marwaalami-create/PAMN>
- URL separato per la consegna: GitHub_URL.txt
- APK debug locale: app/build/outputs/apk/debug/app-debug.apk (non sostituisce le prove manuali).
