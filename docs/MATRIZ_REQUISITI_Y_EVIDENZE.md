# Matrice di requisiti ed evidenze

Usare questa matrice per preparare la difesa e completare la memoria. La presenza del codice dimostra l'implementazione, non il suo funzionamento verificato: registrare risultati solo dopo aver eseguito l'app.

| Requisito | Implementazione attuale | Evidenza da raccogliere |
|---|---|---|
| RF1 - mostrare attività ordinate per scadenza | `StudyFlowViewModel.addTask`, `HomeScreen`, `TaskScreen` | Creare attività con date diverse e catturare l'ordine osservato |
| RF2 - creare materie ed evitare duplicati | `StudyFlowViewModel.addSubject`, `AddSubjectDialog` | Provare una materia valida e un duplicato; annotare il risultato |
| RF3 - creare attività con titolo/data validi e materia facoltativa | `AddTaskDialog`, `StudyInputValidator`, selettore materia | Provare titolo vuoto, data impossibile e “Senza materia” |
| RF4 - completare e riaprire attività | `StudyFlowViewModel.toggle`, `TaskScreen` | Catturare entrambe le liste prima e dopo il cambio |
| RF5 - filtrare attività pendenti/completate | `TaskScreen` | Cattura di ciascun filtro con dati di prova |
| RF6 - avviare, mettere in pausa e azzerare il timer | `FocusScreen` | Catturare il timer in esecuzione, in pausa e dopo il reset |
| RF7 - conservare i dati fra aperture | `LocalStudyStore`, SharedPreferences | Chiudere l'app, riaprirla e dimostrare la persistenza |
| RNF1 - interfaccia leggibile e navigazione coerente | `StudyFlowApp`, `StudyFlowTheme` | Catture sul dispositivo/emulatore scelto e verifica leggibilità |
| RNF2 - non bloccare l'interfaccia durante il salvataggio | `LocalStudyStore` con `Dispatchers.IO` | Confermare in esecuzione e descrivere il meccanismo nella difesa |
| RNF3 - uso locale senza account/server | `LocalStudyStore`, nessun servizio remoto | Verificare permessi e uso senza rete |
| RNF4 - validare i campi e mostrare errori | `StudyInputValidator`, moduli di inserimento | Eseguire i test unitari e provare i messaggi nell'interfaccia |

## Prove automatiche preparate

`StudyInputValidatorTest` contiene cinque casi: titolo vuoto, titolo valido, data valida, data impossibile e testo aggiuntivo dopo la data. Il 7 dicembre 2026 `testDebugUnitTest` è terminato con 5 test superati e 0 errori. `assembleDebug` è terminato correttamente e ha generato `app/build/outputs/apk/debug/app-debug.apk`.

## Informazioni da annotare durante le prove

- Android Studio, JDK, Gradle risolto e versione Android SDK.
- Modello del telefono oppure nome e immagine dell'emulatore.
- Versione Android/API.
- Data, esito di ciascun caso, problemi riscontrati e correzioni.

## Stato della prova manuale

L'AVD `Medium_Phone_API_37.0` è installato, ma all'avvio da riga di comando ADB lo ha segnalato come `offline`; per questo non si dichiarano ancora risultati dell'interfaccia. Aprire il progetto in Android Studio, avviare l'AVD da Device Manager e completare le prove RF1-RF7 prima di chiudere la memoria.
