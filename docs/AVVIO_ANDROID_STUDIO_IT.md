# Avvio di StudyFlow su Windows

## 1. Completa la configurazione dell'SDK

Android Studio è già installato su questo PC. Completa il **Setup Wizard** e lascia selezionati Android SDK e Android Virtual Device. Verifica che siano installati **Android SDK Platform 36**, **Android SDK Build-Tools** e **Android SDK Platform-Tools**. Se serve installare Android Studio su un altro computer, usa la [pagina ufficiale](https://developer.android.com/studio).

## 2. Apri il progetto

1. Avvia Android Studio.
2. Nella schermata iniziale scegli **Open**.
3. Seleziona la cartella `StudyFlow` (quella che contiene `settings.gradle.kts`), non la cartella `app`.
4. Attendi **Sync Project with Gradle Files**. Al primo avvio, Gradle scarica il pacchetto indicato dal wrapper; serve una connessione Internet.

## 3. Avvia l'app

- Per usare un emulatore: apri **Device Manager**, crea un dispositivo Pixel con un'immagine Android installata, avvialo e premi **Run**.
- Per usare un telefono: abilita le Opzioni sviluppatore e il Debug USB sul telefono, collegalo al PC, autorizza il computer sul telefono e selezionalo nel menu dispositivo di Android Studio.

## 4. Esegui le verifiche

Da PowerShell, nella cartella del progetto:

```powershell
.\gradlew.bat testDebugUnitTest
.\gradlew.bat assembleDebug
```

Oppure in Android Studio apri la finestra Gradle e lancia `app > Tasks > verification > testDebugUnitTest`, poi `app > Tasks > build > assembleDebug`.

Registra nella memoria il risultato vero, l'emulatore/telefono e la versione Android. Se Gradle mostra un errore, copia il messaggio completo e condividilo per correggere la configurazione.

## Nota

Questa guida non sostituisce le prove. Il progetto non è considerato verificato finché build, test e demo non sono stati eseguiti.
