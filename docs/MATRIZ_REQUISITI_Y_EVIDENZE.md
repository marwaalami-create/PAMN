# Matrice di requisiti ed evidenze

Usare questa matrice per preparare la difesa e completare la memoria. La presenza del codice dimostra l'implementazione, non il suo funzionamento verificato: registrare risultati solo dopo aver eseguito l'app.

| Requisito | Implementazione attuale | Evidenza da raccogliere |
|---|---|---|
| RF1 - mostrare attività ordinate per scadenza | `StudyFlowViewModel.addTask`, `HomeScreen`, `TaskScreen` | Superato: inserite date 10, 09 e 08 dicembre dopo una del 07; visualizzate in ordine 07, 08, 09, 10. Vedi `evidence/actividades-ordenadas-espanol.png` |
| RF2 - creare materie ed evitare duplicati | `StudyFlowViewModel.addSubject`, `AddSubjectDialog` | Superato in emulatore: materia aggiunta; duplicato rifiutato. Vedi `evidence/materia-creata.png` e `evidence/materia-duplicata-rifiutata.png` |
| RF3 - crear actividades con título/fecha válidos y materia opcional | `AddTaskDialog`, `StudyInputValidator`, selector de materia | Superado: en la interfaz española se rechazó `2026-02-31` con el mensaje «Introduce una fecha válida con el formato AAAA-MM-DD». Ver `evidence/fecha-imposible-rechazada-espanol.png`, `evidence/titolo-vuoto-rifiutato.png` y `evidence/attivita-senza-materia.png` |
| RF4 - completare e riaprire attività | `StudyFlowViewModel.toggle`, `TaskScreen` | Le due transizioni sono state osservate durante la prova manuale. La cattura `evidence/filtro-completate-vuoto.png` è stata acquisita dopo aver riaperto l'attività, quindi non mostra lo stato completato; rifare quella cattura prima della consegna. |
| RF5 - filtrar actividades pendientes/completadas | `TaskScreen` | La lista de pendientes está en `evidence/attivita-riaperta.png`. La captura del filtro de completadas está vacía porque se tomó después de reabrir la actividad; guardar otra captura con una actividad completada. |
| RF6 - avviare, mettere in pausa e azzerare il timer | `FocusScreen` | Superato in emulatore: il timer è sceso da 25:00 a 24:58, si è fermato in pausa e Reset ha ripristinato 25:00. Vedi `evidence/focus-in-pausa.png` e `evidence/focus-reset.png` |
| RF7 - conservare i dati fra aperture | `LocalStudyStore`, SharedPreferences | Superato in emulatore dopo force-stop e riapertura: attività visibile nella schermata Oggi e materia ancora presente. Vedi `evidence/attivita-persistita.png` e `evidence/materie-persistite.png` |
| RNF1 - interfaccia leggibile e navigazione coerente | `StudyFlowApp`, `StudyFlowTheme` | Navigazione e schermate principali osservate su `Medium_Phone_API_37.0` (emulator-5554, API 37); vedere le catture in `evidence/` |
| RNF2 - non bloccare l'interfaccia durante il salvataggio | `LocalStudyStore` con `Dispatchers.IO` | Confermare in esecuzione e descrivere il meccanismo nella difesa |
| RNF3 - uso locale senza account/server | `LocalStudyStore`, nessun servizio remoto | Verificare permessi e uso senza rete |
| RNF4 - validare i campi e mostrare errori | `StudyInputValidator`, moduli di inserimento | Test unitari superati; errore titolo vuoto e duplicato materia osservati nell'interfaccia. Errore data non valida ancora da osservare manualmente |

## Prove automatiche preparate

`StudyInputValidatorTest` contiene cinque casi: titolo vuoto, titolo valido, data valida, data impossibile e testo aggiuntivo dopo la data. Il 7 dicembre 2026 `testDebugUnitTest` è terminato con 5 test superati e 0 errori. `assembleDebug` è terminato correttamente e ha generato `app/build/outputs/apk/debug/app-debug.apk`.

## Informazioni da annotare durante le prove

- Android Studio, JDK, Gradle risolto e versione Android SDK.
- Modello del telefono oppure nome e immagine dell'emulatore.
- Versione Android/API.
- Data, esito di ciascun caso, problemi riscontrati e correzioni.

## Stato della prova manuale

Il 7 dicembre 2026 l'app è stata eseguita nell'AVD `Medium_Phone_API_37.0` (emulator-5554, API 37). Sono stati verificati i flussi RF2-RF7 descritti sopra. Restano da verificare manualmente l'ordinamento con più scadenze e il rifiuto di una data impossibile; quest'ultimo è coperto dal test unitario. Le immagini in `evidence/` sono catture dell'emulatore durante queste prove.
