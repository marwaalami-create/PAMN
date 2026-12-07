# StudyFlow

App Android nativa per organizzare materie, attività e sessioni di studio. Il progetto usa Kotlin e Jetpack Compose. I dati restano sul dispositivo.

## Stato del progetto

Questo è un prototipo iniziale da completare e provare in Android Studio. Al momento della preparazione non risultavano installati Java, Gradle o Android SDK, quindi non è stato possibile compilare né eseguire l'app. Non consegnare finché non sono state completate le prove e documentati i risultati reali.

## Avvio

1. Installa Android Studio dal sito ufficiale Android Developers e completa il Setup Wizard, includendo Android SDK e almeno un emulatore.
2. Apri questa cartella in Android Studio e attendi la sincronizzazione Gradle; il wrapper è incluso e scaricherà Gradle 9.5.0 al primo avvio.
3. Premi Run ▶ per avviare l'app su un emulatore o su un telefono Android con debug USB.

Da PowerShell, una volta installato JDK/Android SDK:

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
- Creare una release/tag collegata al commit finale.
- Compilare e provare l'app su dispositivi o emulatori reali, registrando i risultati effettivi.
- Chiarire con il docente se è ammessa la consegna individuale: l'enunciato parla di gruppi di due o tre.

