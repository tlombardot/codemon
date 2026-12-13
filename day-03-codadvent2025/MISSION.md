# Mission

## Trouver le problème

On utilise la commande dans le dossier courant :
```shell
ls -l
```
Grâce à cette commande, on peut lister les fichiers courants et dossiers.
Avec le paramètre `-l` on obtient les détails comme les permissions qui nous intéressent.

```shell
.rw-r--r--
```

Cette permission nous dit que le propriétaire du fichier peut lire et écrire dans le fichier, les autres utilisateurs peuvent seulement lire le fichier.

## Résolution du problème

Donc pour remédier à ça on utilise la commande `chmod` pour changer les permissions du fichier.

```shell
chmod 700 nom_du_fichier
```

Cela va donner les permissions suivantes au fichier :

```shell
.rwx------
```

Donc maintenant le propriétaire peut lire, écrire et exécuter le fichier, les autres utilisateurs n'ont aucun accès au fichier.