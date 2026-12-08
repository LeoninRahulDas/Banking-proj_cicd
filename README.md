# Banking microservices (educational demo)
Java 21, Maven, PostgreSQL 16, Spring Boot. Each folder builds independently with `mvn clean verify` and produces target/app.jar. From root:

```sh
for s in user account transaction loan notification; do (cd "$s-service" && mvn clean verify) || exit 1; done
cp .env.example .env
# edit .env password
docker compose up --build -d
```

POST /users {"name":"Demo","email":"demo@example.com"} on 8081. POST /accounts {"userId":1} on 8082 twice. POST /accounts/1/deposit {"amount":1000}. POST /transactions {"fromAccount":1,"toAccount":2,"amount":100} on 8083, then POST /transactions/1/execute. POST /loans {"userId":1,"amount":500} on 8084, PATCH /loans/1/status {"status":"APPROVED"}. GET /notifications on 8085. Each service supports GET collection and GET by ID. IDs assume empty databases. Health: /actuator/health/readiness.

AKS: use previous Jenkins pipeline, Dockerfile and manifests. Set SPRING_CONFIG_IMPORT=configtree:/mnt/secrets-store/ with spring.datasource.url, username, password files. Use separate database users and TLS verify-full with CA trust. DDL_AUTO=validate after schema migrations are provisioned; demo defaults to update. Local Compose uses one shared privileged database user for convenience only. Internal service DNS defaults match Kubernetes service names.

Limitations: unauthenticated educational API; do not expose publicly or use real money/customer data. No production ledger, authorization, idempotency for deposits/withdrawals, durable notifications, reconciliation worker, migration scripts, or comprehensive integration tests. Transfer debit and credit occur in one account database transaction; retrying the same transaction ID is supported, but transaction history is eventually consistent. Loan notifications are best effort; transaction notifications are not implemented. Unit tests cover invalid requests only. Build and runtime not verified in authoring environment (Maven unavailable). Pin and scan dependencies/base images before use.
