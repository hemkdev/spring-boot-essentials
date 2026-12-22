# spring-boot-essentials

My Spring Boot study repo. I'm following the Spring course from souzadev and rebuilding each lesson
my own way, so this is practice code, not a finished project.

## Lesson 1

- `HelloWorldController`: path variables, query params and request bodies.
- `ProductController`: a product CRUD under `/v1/products`. The data lives in a static list inside
  `ProductService`, so it resets on every restart. There's no database yet.
- `GlobalExceptionHandler`: errors come back as `ProblemDetail` (RFC 9457), with a 404 for a
  missing product and a generic 500 for everything else.

The commented-out code is on purpose. It's the "before" of each lesson: `ErrorResponse` before
`ProblemDetail`, `@Autowired` on a field before constructor injection, and the different ways of
returning a response in the hello controller. I kept it so I can see what changed and why.

The domain fields are in Portuguese (`nome`, `preco`, `quantidade`). They'll move to English when
lesson 2 starts.

## Running it

Java 21 is required. Maven comes with the wrapper.

```bash
./mvnw spring-boot:run
```

The API runs on `http://localhost:8080`. Swagger UI is at `/swagger-ui.html` and the OpenAPI
description at `/v3/api-docs`.

## What's next

Lesson 2 adds a database. I'm holding it until I've learned JDBC and JPA in plain Java first, in
another project, so the Spring data layer isn't
magic to me when I get here.
