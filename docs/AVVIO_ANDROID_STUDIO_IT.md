# Avvio di StudyFlow su Windows

## 1. Completa la configurazione dell'SDK

Android Studio e Android SDK 37.1 sono installati su questo PC. Se si apre il Setup Wizard, lascia selezionati Android SDK e Android Virtual Device e completa la configurazione. Il progetto usa compile SDK 37.1; Gradle ha installato automaticamente la piattaforma richiesta. Per installare Android Studio su un altro computer, usa la [pagina ufficiale](https://developer.android.com/studio).

## 2. Apri il progetto

1. Avvia Android Studio.
2. Nella schermata iniziale scegli **Open**.
3. Seleziona `C:\Users\alami\Documents\GitHub\PAMN` (la cartella che contiene `settings.gradle.kts`), non la cartella `app`.
4. Attendi **Sync Project with Gradle Files**. Al primo avvio, Gradle scarica il pacchetto indicato dal wrapper; serve una connessione Internet.

## 3. Avvia l'app

- Per usare un emulatore: apri **Device Manager** e avvia `Medium_Phone_API_37.0`, già presente. Se resta offline, crea un nuovo dispositivo Pixel scegliendo un'immagine Android 37.0 e avvialo prima di premere **Run**.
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

Build APK e test unitari sono già stati eseguiti; questa guida accompagna la prova manuale ancora da completare su un emulatore avviato o su un telefono collegato.
