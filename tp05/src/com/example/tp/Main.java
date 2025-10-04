package com.example.tp;

public class Main {
    public static void main(String[] args) {
        // 1. Création d’un tableau hétérogène de Forme
        Forme[] formes = new Forme[] {
            new Cercle("Rouge", 5.0),
            new Rectangle("Bleu", 4.0, 3.0),
            new Triangle("Vert", 6.0, 2.5),
            new Forme("Noir")
        };

        // 2. Polymorphisme en action
        for (Forme f : formes) {
            f.dessiner(); // Liaison dynamique selon le type réel
        }
    }
}
