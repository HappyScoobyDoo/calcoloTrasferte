# =============================================================================
# mvn-test-docker.ps1 — esegue i test Maven del backend in un container
# maven:3.9-eclipse-temurin-21 con accesso al Docker daemon host, in modo
# che Testcontainers possa avviare i container (es. PostgreSQL 16).
#
# Chiave: TESTCONTAINERS_HOST_OVERRIDE=host.docker.internal fa si' che i
# JDBC URL generati da Testcontainers puntino a un host raggiungibile dai
# container Maven (in bridge) verso le porte publishate del daemon.
# =============================================================================
param(
    [string]$Goal = "test"
)

# ATTENZIONE: PowerShell tratta lo stderr dei programmi nativi (docker, mvn)
# come errore ("NativeCommandError"). Non usare $ErrorActionPreference = "Stop":
# causerebbe l'abort del loop anche quando la build finisce con SUCCESS.
$ErrorActionPreference = "Continue"
$backend = $PSScriptRoot

docker run --rm `
    -v "${backend}:/app" -w /app `
    -v calcolo_m2:/root/.m2 `
    -e DOCKER_HOST=unix:///var/run/docker.sock `
    -v //var/run/docker.sock:/var/run/docker.sock `
    -e TESTCONTAINERS_RYUK_DISABLED=true `
    -e TESTCONTAINERS_HOST_OVERRIDE=host.docker.internal `
    maven:3.9-eclipse-temurin-21 mvn -B $Goal

# Nota: PowerShell segnala stderr di Docker come errore (exit code fuorviante);
# verificare il successo da "BUILD SUCCESS" nell'output.