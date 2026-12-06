# MaBanque Étudiante

Application Java en console pour aider un étudiant à gérer son budget : **un compte pour vivre, des cagnottes pour ses projets**, et des garde fous qui le protègent avant de passer dans le rouge.

Projet de groupe (3 étudiants) réalisé en décembre 2026 dans le cadre du cours de Programmation Orientée Objet, Licence 2 MIASHS, Université Paris 1 Panthéon Sorbonne.

## Fonctionnalités

* Créer des clients et leur ouvrir **un compte courant** (avec un découvert autorisé) et **plusieurs cagnottes** (5 comptes au maximum par client).
* Déposer, payer (retirer) avec un libellé, et verser de l'argent d'un compte à un autre.
* **Cagnottes avec objectif** : barre de progression et message de félicitation à 100 %. Une cagnotte ne peut jamais passer dans le rouge.
* **Alertes** : « solde bas » sous 50 euros ; à découvert, la somme exacte qui reste avant la limite.
* Un paiement qui dépasse le découvert autorisé est **refusé avant d'être fait**.
* **Historique** des opérations de chaque compte.
* **Total dépensé** d'un compte : l'argent mis de côté dans une cagnotte n'est pas compté comme une dépense.
* **Saisie protégée** : une lettre tapée à la place d'un nombre ne fait pas planter le programme, il redemande.

## Notions de POO utilisées

| Notion | Dans le code |
| --- | --- |
| Classe abstraite et méthodes abstraites | `Compte`, `peutRetirer()`, `alerte()` |
| Héritage | `CompteCourant` et `Cagnotte` héritent de `Compte` |
| Redéfinition (`@Override`) et polymorphisme | `retirer()` est écrite une fois dans `Compte` et se comporte différemment selon le vrai type du compte |
| Surcharge | `deposer(montant)` et `deposer(montant, libelle)` |
| Composition | un `Client` crée ses comptes, un `Compte` crée ses opérations |
| Agrégation | la `Banque` reçoit des clients créés ailleurs |
| Association | `virement(Compte destination, montant)` |
| Encapsulation | tous les attributs sont `private` |

## Structure

| Fichier | Rôle |
| --- | --- |
| `Operation.java` | Une ligne de l'historique |
| `Compte.java` | Classe abstraite : solde, dépôt, retrait, virement, historique |
| `CompteCourant.java` | Compte avec découvert autorisé et alertes |
| `Cagnotte.java` | Compte d'épargne avec objectif et barre de progression |
| `Client.java` | Un client et ses comptes |
| `Banque.java` | La liste des clients |
| `Main.java` | Le menu et la saisie au clavier |

## Lancer le programme

Il faut un JDK (Java 21 ou plus récent). Dans le dossier du projet :

```
javac -encoding UTF-8 *.java
java Main
```

## Exemple d'utilisation

1. Sara ouvre un compte courant avec 300 euros et un découvert autorisé de 100 euros.
2. Elle paie 150 euros de courses : il lui reste 150 euros.
3. Elle essaie de payer 400 euros : refusé, car 150 + 100 = 250 euros au maximum.
4. Elle ouvre une cagnotte « Voyage » de 500 euros et y verse 50 euros : `[##..................] 10 %`.
5. Son total dépensé reste de 150 euros : mettre de côté n'est pas dépenser.

## Limites

C'est une simulation : aucune vraie banque n'est reliée, les données ne sont pas sauvegardées à la fermeture, et il n'y a ni mot de passe ni dates réelles.
