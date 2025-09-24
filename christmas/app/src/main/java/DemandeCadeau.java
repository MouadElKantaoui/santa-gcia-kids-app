public class DemandeCadeau {
    private String type;
    private String nom;
    private String description;
    private double prix;

    public DemandeCadeau(String type, String nom, String description, double prix) {
        this.type = type;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
}
