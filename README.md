# Quartz Performance Test

Projeto de teste de performance com Quartz + PostgreSQL + Prometheus + Grafana. O objetivo é criar múltiplos jobs Quartz, executar em cluster (app-1, app-2, app-3) e visualizar métricas e dashboards no Grafana.

## Stack

- Java 25 + Spring Boot
- Quartz com persistência em PostgreSQL
- Prometheus para métricas
- Grafana para dashboards

## Como executar

1. Suba toda a stack:

```bash
docker compose up -d --build
```

2. Verifique se tudo está em execução:

```bash
docker compose ps
```

## Acesso aos serviços

- Aplicação (via Nginx): http://localhost:8080
- App 1: http://localhost:8081
- App 2: http://localhost:8082
- App 3: http://localhost:8083
- Swagger UI: http://localhost:8081/swagger-ui.html
- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000

Credenciais do Grafana:

- Usuário: admin
- Senha: admin

Dashboard principal:

- Quartz Jobs: http://localhost:3000/d/quartz-jobs/quartz-jobs

## Criar jobs via Swagger

1. Abra o Swagger:

```
http://localhost:8081/swagger-ui.html
```

2. Use o endpoint `POST /schedules/populate` com o payload abaixo:

```json
[
  {
    "jobName": "job_teste",
    "minute": 1,
    "quantity": 10
  }
]
```

Isso cria 10 jobs com execução a cada 1 minuto.

## Endpoints úteis

- Pausar jobs: `POST /schedules/pause`
- Retomar jobs: `POST /schedules/resume`
- Limpar todos os jobs: `POST /schedules/clear`

## Métricas

- Actuator Prometheus (por instância):
  - http://localhost:8081/actuator/prometheus
  - http://localhost:8082/actuator/prometheus
  - http://localhost:8083/actuator/prometheus

Principais métricas:

- `quartz_jobs_executed_total`
- `process_cpu_usage`
- `jvm_memory_used_bytes`
