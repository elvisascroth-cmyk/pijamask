# Projet_Gestion_Supermarche
**Application Java de Gestion de Supermarché**

## Structure du projet

```
Projet_Gestion_Supermarche/
├── src/
│   ├── main/
│   │   └── Application.java          [Point de démarrage]
│   ├── interfaceGraphique/           [IHM et design des fenêtres]
│   │   ├── ThemeTerminal.java        [Thème sombre rétro commun]
│   │   ├── FenetreConnexion.java     [Écran de connexion]
│   │   ├── Accueil.java              [Menu principal]
│   │   ├── FenetreProduit.java       [Gestion des produits]
│   │   ├── FenetreStock.java         [Gestion du stock]
│   │   ├── FenetreCaisse.java        [Module de vente en caisse]
│   │   ├── FenetreClient.java        [Gestion des clients]
│   │   ├── FenetreEmploye.java       [Gestion du personnel]
│   │   ├── FenetreFournisseur.java   [Fournisseurs & commandes]
│   │   ├── FenetreRayon.java         [Gestion des rayons]
│   │   ├── FenetreFacture.java       [Affichage des factures]
│   │   └── Dashboard.java            [Tableau de bord direction]
│   ├── service/
│   │   └── SupermarcheService.java   [Règles de gestion et calculs]
│   └── model/                        [Modèles de données et entités]
│       ├── Produit.java
│       ├── ProduitFrais.java
│       ├── ProduitElectronique.java
│       ├── ProduitArtisanal.java
│       ├── Employe.java
│       ├── Caissier.java
│       ├── Magasinier.java
│       ├── ChefRayon.java
│       ├── Comptable.java
│       ├── Directeur.java
│       ├── Client.java
│       ├── Vente.java
│       ├── Rayon.java
│       ├── Fournisseur.java
│       ├── CommandeFournisseur.java
│       ├── Paiement.java
│       ├── Facture.java
│       ├── Supermarche.java
│       └── Utilisateur.java
├── bin/                              [Fichiers compilés - généré]
├── compile.sh                        [Script de compilation]
└── run.sh                            [Script de lancement]
```

## Compilation & Lancement

```bash
cd Projet_Gestion_Supermarche
chmod +x compile.sh run.sh
./compile.sh
./run.sh
```

Ou manuellement :
```bash
mkdir -p bin
find src -name "*.java" > sources.txt
javac -encoding UTF-8 -d bin -sourcepath src @sources.txt
java -cp bin main.Application
```

## Comptes de connexion (données de test)

| Login      | Mot de passe | Rôle          |
|------------|--------------|---------------|
| admin      | admin        | Directeur     |
| kofi       | 1234         | Directeur     |
| ama        | 1234         | Caissier      |
| yao        | 1234         | Caissier      |
| remi       | 1234         | Magasinier    |
| sena       | 1234         | Chef de Rayon |
| kafui      | 1234         | Chef de Rayon |
| mawuena    | 1234         | Comptable     |

## Fonctionnalités

- ✅ Gestion des produits (CRUD + catégories héritées)
- ✅ Gestion du stock (entrée/sortie/alertes)
- ✅ Gestion des fournisseurs & commandes
- ✅ Gestion des rayons & affectation produits
- ✅ Gestion du personnel (hiérarchie d'héritage)
- ✅ Gestion des clients & fidélité
- ✅ Module Caisse (vente complète)
- ✅ Paiement (Espèces / Carte / Mobile Money)
- ✅ Génération & impression de factures
- ✅ Tableau de bord direction
- ✅ Connexion avec contrôle des accès

## Technologies

- Java 8+ (Swing, AWT)
- Programmation Orientée Objet (héritage, polymorphisme, encapsulation)
- Collections Java (ArrayList, HashMap)
- Interface graphique thème terminal rétro sombre
