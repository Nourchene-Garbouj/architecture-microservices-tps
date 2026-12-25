# TP2 – Service Web SOAP (producteur) avec Spring Boot

Projet Maven `spring-boot-soap-ws` (Spring Boot 3.5.7, Java 17, Spring Web Services), approche *contract-first*.

## Lancement
```
cd spring-boot-soap-ws
mvn spring-boot:run
```
Sous Eclipse : Import > Existing Maven Projects, puis Run As > Spring Boot App.

- Endpoint SOAP : `http://localhost:8080/ws`
- WSDL : `http://localhost:8080/ws/loanEligibility.wsdl`

## Test (SoapUI : New SOAP Project avec l'URL du WSDL)
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:loan="http://www.example.com/soap/ws/loanEligibility">
   <soapenv:Header/>
   <soapenv:Body>
      <loan:CustomerRequest>
         <loan:customerName>John</loan:customerName>
         <loan:age>50</loan:age>
         <loan:yearlyIncome>300000</loan:yearlyIncome>
         <loan:cibilScore>50000</loan:cibilScore>
         <loan:employmentMode>GOVT</loan:employmentMode>
      </loan:CustomerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```
Réponse attendue : `isEligible = true`, `approvedAmount = 500000`.

## Note
Les classes `CustomerRequest`, `Acknowledgement`, `ObjectFactory` (package `loaneligibility`) correspondent à ce que
génère `xjc` à partir de `loaneligibility.xsd`. Elles sont fournies déjà générées, avec les annotations
`jakarta.xml.bind` requises par Spring Boot 3, afin que le projet compile sans étape de génération.
