# Avvio di StudyFlow su Windows

## Apri il progetto

1. Avvia Android Studio e scegli **Open**.
2. Seleziona `C:\Users\alami\Documents\GitHub\PAMN`, la cartella che contiene `settings.gradle.kts` (non `app`).
3. Attendi **Sync Project with Gradle Files**. Al primo avvio Gradle può scaricare strumenti e dipendenze; lascia completare la sincronizzazione.

Android Studio e Android SDK sono installati su questo PC. Se si apre il Setup Wizard, mantieni Android SDK e Android Virtual Device selezionati.

## Avvia l'app

1. Da **Device Manager**, avvia l'AVD `Medium_Phone_API_37.0` oppure crea un telefono virtuale con Android 37.
2. Attendi che l'emulatore termini l'avvio.
3. Seleziona la configurazione `app` e premi **Run ▶**. StudyFlow si aprirà nell'emulatore.

Per eseguire su un telefono, attiva Opzioni sviluppatore e Debug USB, collega il dispositivo, autorizza il PC e selezionalo nel menu dispositivo.

## Esegui le verifiche

Da PowerShell, nella cartella del progetto:

```powershell
.\gradlew.bat testDebugUnitTest
.\gradlew.bat assembleDebug
```

Oppure in Android Studio apri la finestra Gradle e lancia `app > Tasks > verification > testDebugUnitTest` e `app > Tasks > build > assembleDebug`. L'APK si trova in `app/build/outputs/apk/debug/app-debug.apk`.

Le cinque prove unit test e i flussi manuali principali sono già stati eseguiti il 7 dicembre 2026; vedi la matrice in `docs/MATRIZ_REQUISITI_Y_EVIDENZE.md`. Se Gradle mostra un errore, conserva e condividi il messaggio completo prima di cambiare versione o configurazione.
