package service;

public class GestionProduit {
	private int reference;
	private String designation;
	private double prixAchat;
	private double prixVente;
	private int quantiteStock ;
	
	Produit(int pReference,String pDesignation,double pPrixAchat,double pPrixVente,int pQuantiteStock ){
		reference = pReference;
		designation = pDesignation;
		prixAchat = pPrixAchat;
	    prixVente = 	pPrixVente;
		quantiteStock = pQuantiteStock;
		
	}

	public void ajouterStock( int n) {
		System.out.println("Veuillez saisir le nom du produit dont vous voulez ajouter du stock : ");
		designation = clavier.nextLine();
	
		for (int i = 0; i < produits.length; i++) {
			if (produits[i].getDesignation().equals(designation)) {
				System.out.println("Veuillez saisir la quantité à ajouter au stock : ");
				n = clavier.nextInt();
				produits[i].setQuantiteStock(produits[i].getQuantiteStock() + n);
				return;
			} else
			{System.out.println("Produit non trouvé.");}
		}
	}

	public void retirerStock() {
		System.out.println("Veuillez saisir le nom du produit dont vous voulez retirer du stock : ");
		designation = clavier.nextLine();
	
		for (int i = 0; i < produits.length; i++) {
			if (produits[i].getDesignation().equals(designation)) {
				System.out.println("Veuillez saisir la quantité à retirer du stock : ");
				n = clavier.nextInt();
				produits[i].setQuantiteStock(produits[i].getQuantiteStock() - n);
				return;
			} else
			{System.out.println("Produit non trouvé.");}
		}
	}

	public void modifierPrix() {
		System.out.println("Veuillez saisir le nom du produit dont vous voulez modifier le prix : ");
		designation = clavier.nextLine();
	
		for (int i = 0; i < produits.length; i++) {
			if (produits[i].getDesignation().equals(designation)) {
				System.out.println("Veuillez saisir le nouveau prix de vente : ");
				double nouveauPrixVente = clavier.nextDouble();
				produits[i].setPrixVente(nouveauPrixVente);
				return;
			} else
			{System.out.println("Produit non trouvé.");}
		}
	}

	public double calculerMarge() {
		double marge = prixVente - prixAchat;
		System.out.println("Veuillez saisir le nom du produit dont vous voulez modifier le prix : ");
		designation = clavier.nextLine();
		for(int i = 0; i < produits.length; i++) {
			if (produits[i].getDesignation().equals(designation)) {
				marge = produits[i].getPrixVente() - produits[i].getPrixAchat();
				return marge;
			} else
			{System.out.println("Produit non trouvé.");}
		}
		return marge;
	}

	public String toString() {
		return " reference:" + reference + " designation:" + designation + ", prixAchat:" + prixAchat
				+ ", prixVente:" + prixVente + ", quantiteStock:" + quantiteStock ;
	}


}
