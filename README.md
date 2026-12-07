# StudyFlow

App Android nativa per organizzare materie, attività e sessioni di studio. Il progetto usa Kotlin e Jetpack Compose. I dati restano sul dispositivo.

## Stato del progetto

Android Studio e il suo JDK risultano installati. Il 7 dicembre 2026 `.\gradlew.bat tasks --all` è terminato con successo dopo l'adeguamento alla versione di AGP usata dal progetto. La cartella Android SDK è presente, ma non contiene ancora piattaforme, build-tools o platform-tools; test, APK ed esecuzione dell'app sono ancora da verificare. Non consegnare finché non sono state completate le prove e documentati i risultati reali.

## Avvio

Segui `docs/AVVIO_ANDROID_STUDIO_IT.md` per completare la configurazione dell'SDK, aprire la cartella giusta, avviare l'app e lanciare le verifiche.

Da PowerShell, dopo aver completato l'installazione dell'Android SDK:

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
- Chiarire con il docente se è ammessa la consegna individuale: l'enunciato parla di gruppi di due o tre.

