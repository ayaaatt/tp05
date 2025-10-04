package com.example.tp2;

/**
 * Classe de base représentant un média générique.
 */
public class Media {
    protected String titre;

    public Media(String titre) {
        this.titre = titre;
    }

    /** Lecture générique */
    public void lire() {
        System.out.println("Lecture de : " + titre);
    }

    /** Durée en secondes ; par défaut 0 */
    public int getDuree() {
        return 0;
    }
}
