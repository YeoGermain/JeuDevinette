# Jeu de Devinette en Java

## Description

Ce programme est un mini-jeu en console développé en Java.

L’ordinateur choisit un nombre aléatoire entre 1 et 100, et le joueur doit deviner ce nombre en un maximum de 10 tentatives.

Après chaque proposition, le programme indique si le nombre recherché est :
- plus grand
- ou plus petit

Le jeu se termine lorsque :
- le joueur trouve le bon nombre
- ou lorsque toutes les tentatives sont épuisées

---

## Fonctionnalités

- Génération aléatoire d’un nombre entre 1 et 100
- Gestion des erreurs de saisie utilisateur
- Limitation du nombre de tentatives
- Messages d’aide après chaque proposition
- Affichage du nombre correct en cas d’échec

---

## Technologies utilisées

- Java
- Classe `Scanner`
- Méthode `Math.random()`

---

## Structure du programme

### Variables principales

| Variable | Rôle |
|----------|------|
| `nombre` | Nombre aléatoire à deviner |
| `choix` | Nombre proposé par le joueur |
| `i` | Nombre de tentatives restantes |
| `gagner` | Indique si le joueur a gagné |

---

## Exécution du programme

### Compilation

```bash
javac Main.java
```

### Exécution

```bash
java Main
```

---

## Exemple d’exécution

```txt
Je pense à un nombre entre 1 et 100
10 chances restantes.
Entrez un nombre : 50
Nombre proposé plus petit

9 chances restantes.
Entrez un nombre : 25
Nombre proposé plus grand
```

---

## Auteur
Germain Yeo