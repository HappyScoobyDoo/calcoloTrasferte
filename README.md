# calcoloTrasferte

Applicazione usata per calcolare le trasferte aziendali.

## Struttura

- `backend/` — API REST Spring Boot 3 (Java 21), Maven multi-modulo:
  `common`, `entity`, `repository`, `service`, `configurations`, `controller`
- `frontend/`, `infra/`, `docs/` — in fase di definizione

## Avvio del backend (profilo dev, H2 in-memory)

Prerequisiti: JDK 21 (`C:\Program Files\Java\jdk-21.0.12.1`) e Maven (`C:\Users\peppu\tools\apache-maven-3.9.16`).

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21.0.12.1'

# Build completa
& 'C:\Users\peppu\tools\apache-maven-3.9.16\bin\mvn.cmd' -f backend\pom.xml clean install

# Avvio con Spring Boot (modalità sviluppo)
& 'C:\Users\peppu\tools\apache-maven-3.9.16\bin\mvn.cmd' -f backend\pom.xml -pl controller spring-boot:run
```

L'applicazione parte su `http://localhost:8080`:

| Endpoint | Descrizione |
|---|---|
| `GET /actuator/health` | Stato (UP) |
| `GET /actuator/info` | Info app |
| `GET /api/trasferte` | Elenco trasferte |
| `POST /api/trasferte` | Crea trasferta (`{"codice":"TR-001","importo":150.5,"valuta":"EUR"}`) |
| `GET /api/trasferte/{id}` | Dettaglio |
| `DELETE /api/trasferte/{id}` | Elimina |
| `/h2-console` | Console H2 (profilo dev) |

## Configurazione

- `application.properties` — configurazione base (attiva il profilo `dev`)
- `application-dev.properties` — H2 in-memory, `create-drop`, log DEBUG
- `application-prod.properties` — PostgreSQL via `DB_URL` / `DB_USER` / `DB_PASSWORD`, `validate`, log INFO
