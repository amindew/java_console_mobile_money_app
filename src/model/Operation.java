package model;

public class Operation {
    private int id;
    private String typeOperation;
    private double montant;
    private double frais;
    private String dateOperation;
    private String compteSource;
    private String compteDestination;
    private String marchand;

    public Operation() {}

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTypeOperation() { return typeOperation; }
    public void setTypeOperation(String typeOperation) { this.typeOperation = typeOperation; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public double getFrais() { return frais; }
    public void setFrais(double frais) { this.frais = frais; }

    public String getDateOperation() { return dateOperation; }
    public void setDateOperation(String dateOperation) { this.dateOperation = dateOperation; }

    public String getCompteSource() { return compteSource; }
    public void setCompteSource(String compteSource) { this.compteSource = compteSource; }

    public String getCompteDestination() { return compteDestination; }
    public void setCompteDestination(String compteDestination) { this.compteDestination = compteDestination; }

    public String getMarchand() { return marchand; }
    public void setMarchand(String marchand) { this.marchand = marchand; }

    public String toString() {
        switch (typeOperation != null ? typeOperation : "") {
            case "DEPOT":
                return "[" + dateOperation + "] DEPOT        | +" + montant + " FCFA"
                     + " | Compte: " + compteSource;
            case "RETRAIT":
                return "[" + dateOperation + "] RETRAIT      | -" + montant + " FCFA"
                     + " | Compte: " + compteSource;
            case "TRANSFERT":
                return "[" + dateOperation + "] TRANSFERT    | " + montant + " FCFA"
                     + (frais > 0 ? " | Frais: " + frais + " FCFA" : "")
                     + " | De: " + compteSource
                     + " -> Vers: " + compteDestination;
            case "PAIEMENT":
                return "[" + dateOperation + "] PAIEMENT     | " + montant + " FCFA"
                     + (frais > 0 ? " | Frais: " + frais + " FCFA" : "")
                     + " | Client: " + compteSource
                     + " | Marchand: " + marchand;
            case "PAIEMENT_RECU":
                return "[" + dateOperation + "] PAIEMENT_RECU | +" + montant + " FCFA"
                     + " (frais " + frais + " FCFA déduits)"
                     + " | De: " + compteSource;
            default:
                return "[" + dateOperation + "] " + typeOperation + " | " + montant + " FCFA"
                     + " | " + compteSource;
        }
    }
}
