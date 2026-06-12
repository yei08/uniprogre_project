# UNIPROGE

Microservicio educativo para gestion de proyectos de investigacion con arquitectura hexagonal.

## Ejecutar

```bash
mvn spring-boot:run
```

## Ejecutar con Docker y PostgreSQL

```bash
docker compose up --build
```

## Endpoints principales

- `POST /api/v1/proyectos`
- `GET /api/v1/proyectos`
- `GET /api/v1/proyectos/{id}`
- `PUT /api/v1/proyectos/{id}`
- `DELETE /api/v1/proyectos/{id}`
- `POST /api/v1/proyectos/{proyectoId}/investigadores/{investigadorId}`
- `POST /api/v1/investigadores`
- `GET /api/v1/investigadores`
- `POST /api/v1/proyectos/{proyectoId}/avances`
- `GET /api/v1/proyectos/{proyectoId}/avances`

Swagger: `/swagger-ui.html`
