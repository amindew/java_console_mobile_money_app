package model;

public class Compte {
    private int id;
    private String numeroCompte;
    private double solde;
    private int clientId;
    private int marchandId;


    public Compte() {}

    public Compte(String numeroCompte, double solde, int clientId) {
        this.numeroCompte = numeroCompte;
        this.solde = solde;
        this.clientId = clientId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNumeroCompte() { return numeroCompte; }
    public void setNumeroCompte(String numeroCompte) { this.numeroCompte = numeroCompte; }

    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public int getMarchandId() { return marchandId; }
    public void setMarchandId(int marchandId) { this.marchandId = marchandId; }

    public String toString() {
        return "Compte N°" + numeroCompte + " | Solde: " + solde + " FCFA";
    }
}