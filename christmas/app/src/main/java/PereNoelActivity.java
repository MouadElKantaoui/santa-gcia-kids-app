import java.util.ArrayList;
import java.util.List;

public class PereNoelActivity {
    private List<Enfant> enfants;

    public PereNoelActivity() {
        enfants = new ArrayList<>();
    }

    public void ajouterEnfant(Enfant enfant) {
        enfants.add(enfant);
    }

    public List<Enfant> getEnfants() {
        return enfants;
    }

    public Enfant trouverEnfantParNomUtilisateur(String nomUtilisateur) {
        for (Enfant enfant : enfants) {
            if (enfant.getNomUtilisateur().equals(nomUtilisateur)) {
                return enfant;
            }
        }
        return null;
    }
}
