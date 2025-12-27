package com.project.svgbornes;

import java.util.List;

public class PersonneUtils {

    public static void afficherPersonnes(List<? extends Personne> liste) {
        System.out.println("=== Liste des personnes ===");
        for (Personne p : liste){
            System.out.println(p);
        }
    }

    public static void ajouterPersonnes(List<? super Personne> liste, Personne... personnes) {
        for (Personne p : personnes) {
            liste.add(p);
        }
        System.out.println("Ajout de " + personnes.length + " personne(s) effectué.");
    }

    public static double ageMoyen(List<? extends Personne> liste) {
        if (liste.isEmpty()) return 0;
        double somme = 0;
        for (Personne p : liste) {
            somme += p.getAge();
        }
        return somme / liste.size();
    }
}
