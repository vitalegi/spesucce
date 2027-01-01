# spesucce-be

Backend Quarkus di Spesucce.

## Sviluppo

```shell
./mvnw quarkus:dev
```

Richiede un PostgreSQL 18 raggiungibile (variabili `QUARKUS_DATASOURCE_*`) e la configurazione Cognito per validare i token
(`QUARKUS_OIDC_AUTH_SERVER_URL`, `QUARKUS_OIDC_CLIENT_ID`). Login, refresh e logout sono del
servizio condiviso `auth`.

### Variabili

| Variabile | Uso |
|---|---|
| `QUARKUS_DATASOURCE_JDBC_URL`, `QUARKUS_DATASOURCE_USERNAME`, `QUARKUS_DATASOURCE_PASSWORD` | database; lo schema si sceglie nell'URL (`?currentSchema=...`) |
| `QUARKUS_HTTP_CORS_ORIGINS` | origine ammessa, in produzione quella dell'app (in sviluppo `http://localhost:5173`) |
| `QUARKUS_OIDC_AUTH_SERVER_URL`, `QUARKUS_OIDC_CLIENT_ID` | validazione access token: issuer (URL del pool) e client id |
| `QUARKUS_OIDC_JWKS_PATH` | URL delle chiavi pubbliche, servite da `auth` (non serve in sviluppo) |

## Test

```shell
./mvnw test
```

Serve Docker: Postgres viene avviato automaticamente da Quarkus Dev Services.

## Immagine

```shell
docker build -f docker/Dockerfile .   # da questa cartella: contesto = il modulo, compila nell'immagine (docker/Dockerfile.dockerignore)
```

Rilascio (versione, tag, release, immagini `linux/arm64` su GHCR costruite da GitHub Actions): [`docs/release.md`](../docs/release.md).
