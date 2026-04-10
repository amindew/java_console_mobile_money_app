package model;

public class Marchand {
    private int id;
    private String nom, telephone, adresse, motDePasse;

    public Marchand() {}

    public Marchand(String nom, String telephone, String adresse, String motDePasse) {
        this.nom = nom;
        this.telephone = telephone;
        this.adresse = adresse;
        this.motDePasse = motDePasse;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public String toString() {
        return "Marchand [" + id + "] " + nom + " | Tel: " + telephone + " | " + adresse;
    }
}