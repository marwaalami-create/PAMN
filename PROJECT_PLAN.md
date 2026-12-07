# Piano del progetto StudyFlow

## Problema e obiettivo

Aiutare uno studente a tenere in un unico posto le materie, le attività da completare e le relative scadenze, con un timer per le sessioni di studio.

## Attori

- Studente: gestisce le proprie materie, pianifica attività, aggiorna lo stato e avvia sessioni di studio.

## Requisiti funzionali

- RF1: visualizzare le attività in ordine di scadenza.
- RF2: aggiungere una materia con nome e colore.
- RF3: aggiungere un'attività con titolo, materia e scadenza.
- RF4: segnare un'attività come completata e riaprirla.
- RF5: visualizzare le materie registrate.
- RF6: avviare, mettere in pausa e azzerare un timer di studio.
- RF7: conservare materie e attività dopo la chiusura dell'app.

## Requisiti non funzionali

- RNF1: interfaccia leggibile su schermi Android comuni.
- RNF2: la UI resta reattiva durante l'accesso ai dati.
- RNF3: i dati dello studente restano sul dispositivo e non richiedono un account.
- RNF4: validare i campi obbligatori e mostrare errori comprensibili.

## Schermate

1. Dashboard: attività in arrivo e accesso rapido al timer.
2. Attività: elenco, filtro completate/in corso e azione di completamento.
3. Materie: elenco e creazione.
4. Nuova attività: form con titolo, materia, data e durata.
5. Timer: avvio, pausa e reset.

## Architettura proposta

Compose UI -> ViewModel (stato e validazione) -> Repository (lettura/scrittura) -> archivio locale Android. La persistenza locale è sufficiente per un'agenda personale offline; l'assenza di server e autenticazione va motivata nella memoria.

```mermaid
flowchart LR
  UI[Jetpack Compose UI] --> VM[StudyFlowViewModel]
  VM --> Store[LocalStudyStore]
  Store --> Prefs[SharedPreferences JSON]
```

## Piano di lavoro GitHub

1. Analisi e design: requisiti, wireframe, issue e milestone.
2. Implementazione: scheletro UI, materie, attività, persistenza, timer.
3. Verifica: casi normali, input errati, riavvio app e casi limite del timer.
4. Consegna: correzioni, README, memoria, tag/release e demo.

Registrare contributi individuali reali; non inventare commit, prove, risultati o uso di IA.

## Casi di prova da eseguire e documentare

| ID | Azione | Risultato atteso | Risultato osservato |
|---|---|---|---|
| T1 | Creare una materia valida | La materia appare nell'elenco | Da compilare dopo la prova |
| T2 | Salvare un'attività completa | Appare nell'elenco ordinata per scadenza | Da compilare dopo la prova |
| T3 | Salvare senza titolo | Il form segnala il campo obbligatorio | Da compilare dopo la prova |
| T4 | Completare e riaprire un'attività | Lo stato cambia correttamente | Da compilare dopo la prova |
| T5 | Chiudere e riaprire l'app | Materie e attività restano salvate | Da compilare dopo la prova |
| T6 | Avviare, mettere in pausa e resettare il timer | Il conto alla rovescia segue i comandi | Da compilare dopo la prova |
| T7 | Creare una materia con nome già presente | L'app segnala il duplicato e non lo salva | Da compilare dopo la prova |
| T8 | Creare un'attività senza materia | L'attività appare con “Senza materia” | Da compilare dopo la prova |
| T9 | Inserire due date e consultare l'elenco | Le attività sono ordinate dalla più vicina | Da compilare dopo la prova |

## Nota per la memoria

Questo piano è una bozza. Aggiornare schermate, architettura, strumenti, prove, contributi e risultati affinché descrivano l'app realmente realizzata.
