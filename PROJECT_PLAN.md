# Piano del progetto StudyFlow

## Problema, utenti e obiettivo

StudyFlow aiuta una studentessa a tenere in un unico posto materie, attività da completare e scadenze, con un timer di studio da 25 minuti. Il progetto è individuale, con autorizzazione della docente. L'app è per Android e la sua interfaccia è in spagnolo.

## Perimetro effettivamente realizzato

- Quattro sezioni: Hoy, Actividades, Materias ed Enfoque.
- Creazione di materie senza duplicati.
- Creazione di attività con titolo, scadenza e materia facoltativa.
- Ordinamento cronologico, filtro pendenti/completate e riapertura di un'attività.
- Timer iniziale di 25 minuti con avvio, pausa e reset.
- Persistenza locale delle materie e delle attività.

Decisioni di perimetro: il colore delle materie e la durata personalizzata dell'attività, presenti nell'idea iniziale, non sono entrati nell'MVP. La materia è testuale, il timer ha durata fissa e non ci sono account, server, notifiche o sincronizzazione. La selezione della lingua non è configurabile: i testi sono in spagnolo.

## Requisiti verificati

| ID | Requisito | Esito osservato |
|---|---|---|
| RF1 | Ordinare le attività per scadenza | Superato: le date 7, 8, 9 e 10 dicembre appaiono in ordine anche se inserite fuori sequenza. |
| RF2 | Creare materie e rifiutare i duplicati | Superato in emulatore; evidenze in `docs/evidence/materia-creata.png` e `materia-duplicata-rifiutata.png`. |
| RF3 | Creare attività con titolo/data validi, materia facoltativa | Superato; data impossibile `2026-02-31` rifiutata con messaggio in spagnolo. |
| RF4 | Completare e riaprire un'attività | Superato: le attività di prova sono visibili nel filtro completate; il flusso di riapertura è stato osservato. |
| RF5 | Filtrare attività pendenti/completate | Superato; schermata spagnola del filtro completate archiviata. |
| RF6 | Avviare, mettere in pausa e azzerare il timer | Superato: avvio, conto alla rovescia (25:00 → 24:53), pausa e reset a 25:00. |
| RF7 | Conservare i dati dopo aver chiuso/riaperto l'app | Superato con force-stop e riapertura; vedi `docs/evidence/attivita-persistita.png` e `materie-persistite.png`. |

## Requisiti non funzionali e limiti di verifica

- RNF1: layout e navigazione osservati su un emulatore telefonico API 37; non è stata verificata la resa su tablet, TalkBack o altre dimensioni.
- RNF2: serializzazione e lettura/scrittura passano da `Dispatchers.IO`; il progetto non include una prova strumentale dei tempi di risposta.
- RNF3: nessuna API di rete o permesso INTERNET nel manifest; i dati rimangono in SharedPreferences private. Non è stato eseguito un test dedicato in modalità aereo.
- RNF4: validatore con cinque unit test e messaggi d'errore verificati nell'interfaccia.

## Architettura e dati

`MainActivity` ospita Jetpack Compose. `StudyFlowViewModel` espone `StudyFlowState` via `StateFlow`, applica le modifiche e delega la persistenza a `LocalStudyStore`. Quest'ultimo conserva array JSON di `StudyTask` e `StudySubject` in SharedPreferences private; le operazioni avvengono in `Dispatchers.IO`. Il timer è stato UI e si resetta a 25 minuti; non viene salvato.

## Test automatici

`StudyInputValidatorTest`: 5 casi superati (titolo vuoto, titolo valido, data valida, data impossibile e suffisso non ammesso). `testDebugUnitTest` e `assembleDebug` sono passati il 7 dicembre 2026.

## Piano di sviluppo e cambiamenti

1. Analisi e definizione del perimetro StudyFlow.
2. Implementazione dell'MVP Android/Kotlin e persistenza.
3. Prove manuali e automatiche nell'emulatore.
4. Traduzione della UI in spagnolo su richiesta dell'autrice.
5. Memoria, difesa, revisione finale e release v1.0.0 completate (issue #3).

Le milestone e le issue GitHub sono state formalizzate alla chiusura del MVP il 7 dicembre 2026, senza retrodatazione; M1, M2 e M3 organizzano l’analisi, la validazione e la consegna. Il numero di gruppo è P27, con autorizzazione della docente per il lavoro individuale.

Le fasi 1-4 hanno evidenze nel repository e nella cronologia Git. Le issue #1-#3 e le milestone M1-M3 documentano il percorso fino alla consegna finale. Non si sono usati branch o pull request perché il lavoro è individuale. Le date del registro di prova corrispondono al 7 dicembre 2026.
