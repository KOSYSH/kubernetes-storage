# Lab 19 — Persistance des données avec Kubernetes

## Stockage éphémère et volume persistant

![Perte du fichier après recréation du Pod](captures/l19-01-emptydir.png)

Le fichier témoin écrit dans le volume `emptyDir` disparaît après la recréation du Pod. Les commandes `k19` ciblent le namespace `lab19`.

![Liaison du PV et du PVC statiques de 10 Gi](captures/l19-02-pv-pvc.png)

Le PV passe de l’état `Available` à `Bound` quand le PVC demande le volume de 10 Gi.

![Base testdb retrouvée après recréation du Pod](captures/l19-03-mysql-test.png)

MariaDB retrouve la base `testdb` après la suppression du premier Pod. Le nouveau Pod monte le même PVC dans `/var/lib/mysql`.

## MariaDB et Spring Boot

![Déploiement de MariaDB avec un Secret et un PVC](captures/l19-04-db-secret.png)

Le Deployment MariaDB utilise le PVC et lit ses identifiants depuis le Secret `mysql-pass`. Le Service interne `mysql-service` expose le port 3306.

![Construction et déploiement de Spring Boot](captures/l19-05-spring.png)

Maven prépare l’application JPA. L’image construite avec Podman est chargée dans kind et le Service expose l’API Spring Boot.

![Création d’Alice et remplacement du Pod Spring Boot](captures/l19-06-users.png)

Un appel à `/users` enregistre Alice dans MariaDB. Kubernetes remplace ensuite le Pod Spring Boot.

![Alice retrouvée dans Chrome](captures/l19-07-users-browser.png)

Après le remplacement du Pod Spring Boot, `/users` renvoie toujours Alice via la redirection du Service.

## Provisionnement dynamique et nettoyage

![Création automatique d’un PV au démarrage du Pod](captures/l19-08-dynamic.png)

Le PVC de la StorageClass `lab19-local` attend son premier Pod, puis passe à `Bound`. Les événements affichés par `describe` confirment le provisionnement local.

![Libération du PV statique et nettoyage des ressources](captures/l19-09-clean.png)

La suppression du PVC fait passer le PV statique à l’état `Released`. Les ressources du lab sont ensuite supprimées avant l’exercice final.

## Exercice final

![Déploiement de MariaDB et Spring Boot avec un PVC de 3 Gi](captures/l19-10-final.png)

Le PVC de 3 Gi utilise la StorageClass `standard` déjà fournie par kind. MariaDB et Spring Boot démarrent avec les identifiants du Secret.

![Deux produits conservés après remplacement du Pod MariaDB](captures/l19-11-final-persist.png)

Après la création de Clavier et Souris et la suppression du Pod MariaDB, le Pod de remplacement monte le même PVC. La requête SQL retrouve les deux produits.

![API des produits dans Chrome après redéploiement](captures/l19-12-final-browser.png)

L’API `/products` affiche les deux enregistrements conservés après le remplacement du Pod MariaDB.
