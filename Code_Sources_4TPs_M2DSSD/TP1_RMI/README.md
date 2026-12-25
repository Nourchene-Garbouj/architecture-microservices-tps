# TP1 – RMI (serveur de conversion)

Deux projets Java (JavaSE 21) : `serveur_RMI` et `client_RMI` (package `service`).

## Compilation et exécution (ligne de commande)
```
cd serveur_RMI
javac -d bin src/service/*.java
java -cp bin service.ServeurRMI        # laisser ce terminal ouvert

cd client_RMI
javac -d bin src/service/*.java
java -cp bin service.ClientRMI         # affiche 3000.0 puis la date du serveur
```
Sous Eclipse : File > Import > Existing Projects into Workspace, puis Run As > Java Application
(d'abord `ServeurRMI`, ensuite `ClientRMI`).

Objet distant publié : `rmi://localhost:1099/BK` (registre sur le port 1099).
