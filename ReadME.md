![Diagramme de classe](src/assets/dgrmClass.png)



---
# Pour lancer le projet :

### Installation de json-server si nécessaire
```npm install -g json-server```

### Lancement du service Menus sur le port 3004
```json-server --watch menus.json --port 3004```

### Compilation du projet : 
``` mvn clean package ```

Déploiement sur GlassFish (via IntelliJ ou ligne de commande)
L'application sera accessible sur :
http://localhost:8080/app/api/commandes

---
Vous pouvez vérifier que l'API répond via un GET dans le navigateur, ou 
tester la création d'une commande avec curl :

```
curl -X POST http://localhost:8080/app/api/commandes \
-H "Content-Type: application/json" \
-d '{
"abonneId": 10,
"adresseLivraison": "13 Rue de l IUT, Aix",
"dateLivraison": "2026-04-10",
"lignes": [
{"menuId": 1, "quantite": 2}
]
}'
```