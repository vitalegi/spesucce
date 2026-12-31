# syntax=docker/dockerfile:1
#
# Immagine del frontend, costruita in GitHub Actions (release.yml) con il workflow condiviso di platform-3-workflows e
# pubblicata su GHCR come ghcr.io/vitalegi/spesucce-fe:X.Y.Z. Contesto di build: la radice del repository.
#  - build: pnpm. Gira sulla piattaforma nativa del runner (BUILDPLATFORM): il risultato sono file statici,
#    indipendenti dall'architettura, quindi per un'immagine arm64 non serve emulare la compilazione;
#  - runtime: nginx non-root con i file statici.

# --- STAGE 1: build ---
FROM --platform=$BUILDPLATFORM node:26-alpine AS build

# Stessa versione di pnpm della CI (ci.yml)
RUN npm install -g pnpm@12.31.0

WORKDIR /app

# Prima solo le dipendenze, cosi' il layer resta in cache finche' non cambiano
COPY package.json pnpm-lock.yaml pnpm-workspace.yaml ./

RUN pnpm install --frozen-lockfile

COPY . .

# Il login simulato non deve finire in produzione
RUN if [ -n "$VITE_SANDBOX_USER" ]; then echo "VITE_SANDBOX_USER e' valorizzata: il login simulato non va in produzione" >&2; exit 1; fi

# Compila (con type-check) in dist/
RUN pnpm build

# --- STAGE 2: runtime ---
FROM nginx/nginx-unprivileged:1.31-alpine AS runtime

# Template: l'immagine lo compila all'avvio con envsubst (solo le variabili definite, quindi $uri resta com'e')
COPY --chown=nginx:nginx docker/nginx.conf.template /etc/nginx/templates/default.conf.template
COPY --chown=nginx:nginx --from=build /app/dist/ /usr/share/nginx/html/

USER nginx
EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
  CMD wget -q --spider http://127.0.0.1:8080/ || exit 1

CMD ["nginx", "-g", "daemon off;"]
