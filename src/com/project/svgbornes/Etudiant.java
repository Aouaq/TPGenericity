package com.project.svgbornes;

public class Etudiant extends Personne{

    private String niveau;

    public Etudiant(String nom, int age, String niveau) {
        super(nom, age);
        this.niveau = niveau;
    }

    public String getNiveau() { return niveau; }

    @Override
    public String toString() {
        return super.toString() + " - Étudiant " + niveau;
    }
}
