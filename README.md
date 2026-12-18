# Spring Boot GraphQL User API

Requirements: Java 17+ and Maven 3.6.3+.

Run `mvn clean test` to execute integration tests. Run `mvn spring-boot:run` to start the application. Open http://localhost:8080/graphiql for interactive testing. Endpoint: POST http://localhost:8080/graphql with JSON body containing a query string.

## Create user
```graphql
mutation { createUser(name: "Alice", email: "alice@example.com") { id name email } }
```
## Query user
```graphql
query { getUser(id: "1") { id name email } }
```
Use the ID returned by the mutation. Unknown IDs return null. Invalid names, emails and duplicate emails return GraphQL errors. H2 is an embedded in-memory database; no external database setup is needed and data resets on restart.
