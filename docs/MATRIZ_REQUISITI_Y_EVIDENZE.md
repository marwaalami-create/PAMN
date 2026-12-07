# Matrice di requisiti ed evidenze

La presenza del codice dimostra l'implementazione; gli esiti qui sotto sono basati su test o schermate realmente osservati il 7 dicembre 2026.

| Requisito | Implementazione | Esito / evidenza |
|---|---|---|
| RF1 - attività ordinate per scadenza | `StudyFlowViewModel.addTask`, `HomeScreen`, `TaskScreen` | **Superato.** Date 7, 8, 9 e 10 dicembre mostrate in ordine; attività inserite fuori sequenza. `evidence/actividades-ordenadas-espanol.png`. |
| RF2 - creare materie e rifiutare duplicati | `addSubject`, `AddSubjectDialog` | **Superato in emulatore.** `evidence/materia-creata.png`, `evidence/materia-duplicata-rifiutata.png`. |
| RF3 - creare attività con titolo/data validi e materia facoltativa | `AddTaskDialog`, `StudyInputValidator` | **Superato.** Titolo e date validi salvati; una attività senza materia salvata; `2026-02-31` rifiutata con messaggio spagnolo in `evidence/fecha-imposible-rechazada-espanol.png`. |
| RF4 - completare e riaprire attività | `StudyFlowViewModel.toggle`, `TaskScreen` | **Superato.** Stato completato visibile nella schermata spagnola `evidence/actividades-completadas-espanol.png`; flusso di riapertura osservato e documentato in `evidence/attivita-riaperta.png`. |
| RF5 - filtrare pendenti/completate | `TaskScreen` | **Superato.** Filtro completate con due attività: `evidence/actividades-completadas-espanol.png`; lista pendenti ordinata: `evidence/actividades-ordenadas-espanol.png`. |
| RF6 - timer avvio/pausa/reset | `FocusScreen` | **Superato anche nella UI spagnola.** 25:00 → 24:53; pausa a 24:47; reset a 25:00. `evidence/enfoque-pausado-espanol.png`, `evidence/enfoque-reinicio-espanol.png`. |
| RF7 - persistenza dopo riapertura | `LocalStudyStore` | **Superato** dopo force-stop e riapertura; `evidence/attivita-persistita.png`, `evidence/materie-persistite.png`. |
| RNF1 - navigazione/leggibilità | Compose e `StudyFlowTheme` | Quattro sezioni osservate su AVD telefonico API 37; UI spagnola in `inicio-espanol.png`, `materias-espanol.png`, `enfoque-espanol.png`. Altri form factor e TalkBack non testati. |
| RNF2 - non bloccare la UI con l'I/O | `LocalStudyStore`, `Dispatchers.IO` | Il codice invia caricamento/salvataggio a IO; non è stato fatto un test prestazionale strumentale. |
| RNF3 - dati locali senza account/rete | Manifest senza `INTERNET`, `SharedPreferences` privati | La struttura del progetto è offline e non usa servizi remoti; non è stata eseguita una prova dedicata in modalità aereo. |
| RNF4 - validare i campi e mostrare errori | `StudyInputValidator` e dialoghi | **Superato.** Cinque test unitari; titolo vuoto e duplicato materia osservati; data impossibile osservata nella UI spagnola. |

## Prove automatiche

`StudyInputValidatorTest` copre titolo vuoto, titolo valido, data valida, data impossibile e testo aggiuntivo dopo la data. Il 7 dicembre 2026 `testDebugUnitTest` è terminato con 5 successi e 0 errori; `assembleDebug` ha creato `app/build/outputs/apk/debug/app-debug.apk`.

## Ambiente

- Emulatore: `Medium_Phone_API_37.0` (`emulator-5554`), Android API 37.
- Build: Gradle 9.5.0, Android Gradle Plugin 9.3.1, JDK 25.0.4.1, compileSdk 37.1 e targetSdk 36.
- Interfaccia della versione esaminata: spagnolo (`es-ES` per la formattazione delle date).

In una sessione l'emulatore ha mostrato un avviso di Android System UI; dopo il riavvio è stato possibile completare le prove. Il progetto è rimasto eseguibile. Non si attribuisce quell'avviso all'app senza evidenze.
