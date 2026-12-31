# Documentazione di spesucce

Un solo repository con il backend (`spesucce-be/`) e il frontend (`spesucce-fe/`).

| Documento | Contenuto |
|---|---|
| [CONTEXT.md](CONTEXT.md) | Contesto complessivo del progetto: decisioni, stato, convenzioni, indicazioni per le sessioni |
| [data-model.md](data-model.md) | Backend: modello dati, relazioni, vincoli, convenzioni |
| [flows.md](flows.md) | Backend: flussi attesi (autenticazione, board, inviti, anagrafiche, movimenti) |
| [access-control.md](access-control.md) | Backend: chi può fare cosa, codici di errore |
| [architecture.md](architecture.md) | Frontend: livelli, rotte, viste, componenti, store, flussi, uso offline |
| [testing.md](testing.md) | Frontend: come sono organizzati i test e gli helper disponibili |
| [dependencies.md](dependencies.md) | Aggiornamento delle dipendenze: script `bump-deps.mjs` dei due moduli, criteri e verifiche |
| [release.md](release.md) | Rilascio: bump della versione (BE e FE insieme), tag, release e immagini Docker |

Regola: ogni funzionalità nuova o modificata aggiorna questi documenti nello stesso commit.
