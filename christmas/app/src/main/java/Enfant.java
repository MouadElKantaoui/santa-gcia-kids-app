public class Enfant {
    private String nom;
    private String prenom;
    private int age;
    private String pays;
    private String ville;
    private String nomUtilisateur;
    private String motDePasse;

    public Enfant(String nom, String prenom, int age, String pays, String ville, String nomUtilisateur, String motDePasse) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.pays = pays;
        this.ville = ville;
        this.nomUtilisateur = nomUtilisateur;
        this.motDePasse = motDePasse;
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getPays() { return pays; }
    public void setPays(String pays) { this.pays = pays; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getNomUtilisateur() { return nomUtilisateur; }
    public void setNomUtilisateur(String nomUtilisateur) { this.nomUtilisateur = nomUtilisateur; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
}
