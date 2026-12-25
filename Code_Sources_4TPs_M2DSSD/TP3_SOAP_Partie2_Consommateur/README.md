# TP3 – Consommer un service SOAP avec Spring Boot

Projet Maven `spring-boot-soap-ws-client1` (Spring Boot 3.5.7, Java 17, port **8081**).
Le service SOAP du TP2 doit être démarré (port 8080).

## Lancement
```
cd spring-boot-soap-ws-client1
mvn spring-boot:run
```

## Test (Postman)
`POST http://127.0.0.1:8081/getLoanStatus` – Body : raw / JSON
```json
{
    "customerName" : "John",
    "age" : 50,
    "yearlyIncome" : 300000,
    "cibilScore" : 50000,
    "employmentMode" : "GOVT"
}
```
Réponse attendue (200 OK) : `{"isEligible": true, "approvedAmount": 500000, "criteriaMismatch": []}`

## Note
Le WSDL du service est dans `src/main/resources/wsdl/loanEligibility.wsdl`. Les classes du package `stub`
(`CustomerRequest`, `Acknowledgement`, `ObjectFactory`) sont les classes que génère le plugin JAXB à partir
de ce WSDL ; elles sont fournies déjà générées (annotations `jakarta.xml.bind`).
