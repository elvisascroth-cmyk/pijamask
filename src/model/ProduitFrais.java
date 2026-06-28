package model;

import java.util.Date;

public class ProduitFrais extends Produit {
    private Date datePeremption;
    private double temperatureConservation;

    public ProduitFrais(int reference, String designation, double prixAchat, double prixVente,
                        int quantiteStock, Date datePeremption, double temperatureConservation) {
        super(reference, designation, prixAchat, prixVente, quantiteStock);
        this.datePeremption = datePeremption;
        this.temperatureConservation = temperatureConservation;
        this.categorie = "Frais";
    }

    public boolean estPerime() {
        return datePeremption != null && new Date().after(datePeremption);
    }

    public Date getDatePeremption() { return datePeremption; }
    public void setDatePeremption(Date datePeremption) { this.datePeremption = datePeremption; }
    public double getTemperatureConservation() { return temperatureConservation; }
    public void setTemperatureConservation(double temperatureConservation) {
        this.temperatureConservation = temperatureConservation;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | FRAIS | Temp:%.1f°C | Peremption:%s",
                temperatureConservation,
                datePeremption != null ? new java.text.SimpleDateFormat("dd/MM/yyyy").format(datePeremption) : "N/A");
    }
}
