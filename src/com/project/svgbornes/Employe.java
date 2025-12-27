package com.project.svgbornes;

public class Employe extends Personne{

    private double salaire;

    public Employe(String nom, int age, double salaire) {
        super(nom, age);
        this.salaire=salaire;
    }

    public double getSalaire() { return salaire; }

    @Override
    public String toString() {
        return super.toString() + " - Employé, salaire: " + salaire + " €";
    }
}
