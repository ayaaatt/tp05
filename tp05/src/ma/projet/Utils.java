package ma.projet;

import java.util.List;

/**
 * Classe utilitaire contenant des méthodes génériques.
 */
public class Utils {
    /**
     * Liste toute liste d'objets Personne ou sous‐classe.
     */
    public static void listerPersonnes(List<? extends Personne> personnes) {
        for (Personne p : personnes) {
            p.affiche();
        }
    }
}
