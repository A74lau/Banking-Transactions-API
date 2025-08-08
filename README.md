## Banking Transactions API

Simple Spring Boot API for creating accounts, transferring funds, and viewing transactions.

### Prerequisites
- Java 17+
- Maven 3.8+

### Build
Run from the project root:

```powershell
cd "Banking-Transactions-API"
mvn clean package
mvn spring-boot:run
```

### Run (Jar)
After building, run the packaged jar:

```powershell
java -jar target/banking-api-1.0.0.jar
```

The server starts on `http://localhost:8080`.

### API Quick Start
- Create account
  - POST `/api/account?ownerName=Alice&balance=1000`
  - Example:
    ```powershell
    curl -X POST "http://localhost:8080/api/account?ownerName=Alice&balance=1000"
    ```
- Transfer funds
  - POST `/api/transfers?fromAccountId={id1}&toAccountId={id2}&amount=50`
- Get account by id
  - GET `/api/account/{id}`
- Get transactions for account
  - GET `/api/account/{id}/transactions`

### Notes
- IDs are returned when you create an account; use them for transfers.
- Simple validation errors return messages via exceptions. 