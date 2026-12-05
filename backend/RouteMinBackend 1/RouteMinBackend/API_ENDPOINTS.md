# API Endpoints

This file lists the active API endpoints discovered from the Spring controller mappings in the project.

## Authentication
- POST /auth/register
- POST /auth/login
- POST /auth/forgot-password
- POST /auth/verify-otp
- POST /auth/reset-password
- GET /auth/users
- GET /auth/users/{id}
- PUT /auth/users/{id}
- DELETE /auth/users/{id}

## Factories
- POST /factories
- GET /factories
- GET /factories/my
- GET /factories/{id}
- PUT /factories/{id}
- DELETE /factories/{id}

## Warehouses
- POST /warehouses
- GET /warehouses
- GET /warehouses/{id}
- GET /warehouses/my
- PUT /warehouses/{id}
- DELETE /warehouses/{id}

## Audit Logs
- GET /auditlogs/{id}
- GET /auditlogs/user/{userId}
- GET /auditlogs/action/{actionType}
- GET /auditlogs/entity/{entityName}

## Import History
- POST /api/import-history
- GET /api/import-history
- GET /api/import-history/{id}
- DELETE /api/import-history/{id}

## Optimization
- POST /optimization/generate
- GET /optimization
- GET /optimization/{optimizationRunId}
- DELETE /optimization/{optimizationRunId}
- GET /optimization/{optimizationRunId}/matrix

## Reports
- POST /reports/generate
- GET /reports
- GET /reports/run/{optimizationRunId}
- GET /reports/download/run/{optimizationRunId}
- DELETE /reports/run/{optimizationRunId}
