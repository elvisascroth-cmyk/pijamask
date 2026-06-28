package model;

public class ProduitArtisanal extends Produit {
    public enum TypeArtisanal { BOULANGERIE, POISSONNERIE, BOUCHERIE }
    private TypeArtisanal typeArtisanal;
    private String artisan;

    public ProduitArtisanal(int reference, String designation, double prixAchat, double prixVente,
                             int quantiteStock, TypeArtisanal typeArtisanal, String artisan) {
        super(reference, designation, prixAchat, prixVente, quantiteStock);
        this.typeArtisanal = typeArtisanal;
        this.artisan = artisan;
        this.categorie = "Artisanal";
    }

    public TypeArtisanal getTypeArtisanal() { return typeArtisanal; }
    public void setTypeArtisanal(TypeArtisanal typeArtisanal) { this.typeArtisanal = typeArtisanal; }
    public String getArtisan() { return artisan; }
    public void setArtisan(String artisan) { this.artisan = artisan; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | ARTISANAL | Type:%s | Artisan:%s",
                typeArtisanal.name(), artisan);
    }
}
