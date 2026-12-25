# TP4 – Service Web REST avec Spring Boot (Employee, JPA, H2)

Projet Maven `spring-boot-Rest-ws` (Spring Boot 3.5.7, Java 21, port 8080, base H2 en mémoire).

## Lancement
```
cd spring-boot-Rest-ws
mvn spring-boot:run
```

## API (base : http://localhost:8080/api/v1)
| Méthode | URI | Action |
|---|---|---|
| GET | /employees | liste des employés |
| GET | /employees/{id} | un employé |
| POST | /employees | création |
| PUT | /employees/{id} | mise à jour |
| DELETE | /employees/{id} | suppression (`{"deleted": true}`) |

Exemple POST (Body raw / JSON) :
```json
{ "firstName": "John", "lastName": "Cena", "emailId": "johncena@gmail.com" }
```
Un identifiant inexistant renvoie un 404 avec un corps `{timestamp, message, details}`.
