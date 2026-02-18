
# User NDJSON Writer (Maven)

Skriver en brugerdatabase som **JSON Lines (NDJSON)**, hvor adgangskoder hashes med **BCrypt**.

## Struktur

- `person_id (int)`
- `first_name (str)`
- `last_name (str)`
- `address (str)`
- `street_number (str)`
- `password (str)` — **BCrypt-hash** i output
- `enabled (bool)`

## Krav
- Java 17+
- Maven 3.8+

## Byg og kør

```bash
mvn clean package
mvn exec:java
```

Som standard skrives til `users.ndjson` i projektroden og **overskriver** eksisterende fil.

### Parametre

```bash
mvn exec:java -Dexec.args="--out my-users.ndjson --append --cost 12"
```

- `--out <sti>`: filsti til output (default: `users.ndjson`)
- `--append`: tilføj nye linjer i stedet for at overskrive
- `--cost <int>`: BCrypt work factor (default: 12)

## Eksempel på output (1 linje pr. post)

```json
{"person_id":1,"first_name":"Anna","last_name":"Jensen","address":"Nørregade","street_number":"12","password":"$2a$12$...","enabled":true}
```

## Læsning (ekstra)
Se `ReadUsersNdjson.java` for et simpelt eksempel på at læse NDJSON tilbage linje-for-linje.
