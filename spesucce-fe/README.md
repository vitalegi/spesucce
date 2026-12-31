# spesucce-fe

Frontend Vue 3 + Nuxt UI di Spesucce (PWA).

## Sviluppo

```shell
pnpm install
pnpm dev
```

Le chiamate a `/api` vengono inoltrate al backend su `http://localhost:8080`.

I pacchetti `@vitalegi/*` (vue-kit) arrivano da npmjs.com (registry pubblico): nessun `.npmrc`, token o permesso
particolare, né sul PC né nella CI né nella build dell'immagine.

Dettagli nel README di `vitalegi/vue-kit`.

## Test e qualita'

```shell
pnpm exec vitest run
pnpm lint
pnpm build
```

## Immagine

```shell
# compila nell'immagine (dominio e client Cognito si leggono a runtime, ../docs/release.md)
docker build -f docker/Dockerfile .   # da questa cartella
```

Rilascio (versione, tag, release, immagine `linux/arm64` su GHCR costruita da GitHub Actions): [`docs/release.md`](../docs/release.md).
