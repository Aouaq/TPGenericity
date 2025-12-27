package com.project.svgbornes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestBornesExtends {

    public static void main(String[] args) {
//        List<Etudiant> etudiants = Arrays.asList(
//                new Etudiant("Ali", 20, "L3"),
//                new Etudiant("Sara", 22, "M1")
//        );
//
//        List<Employe> employes = Arrays.asList(
//                new Employe("Karim", 35, 5000),
//                new Employe("Leila", 28, 3800)
//        );
//
//        List<Personne> mixte = Arrays.asList(
//                new Etudiant("Omar", 19, "L2"),
//                new Employe("Nadia", 40, 6000),
//                new Personne("Anonyme", 50) { // classe anonyme juste pour test
//                    @Override public String toString() { return "Anonyme"; }
//                }
//        );
//
//        PersonneUtils.afficherPersonnes(etudiants);
//        PersonneUtils.afficherPersonnes(employes);
//        PersonneUtils.afficherPersonnes(mixte);


        List<Personne> listePersonnes = new ArrayList<>();
        List<Object> listeObjets = new ArrayList<>();

        PersonneUtils.ajouterPersonnes(listePersonnes,
                new Etudiant("Youssef", 21, "M2"),
                new Employe("Fatima", 32, 4500)
        );

        PersonneUtils.ajouterPersonnes(listeObjets,
                new Personne("Inconnu", 99)
        );

        System.out.println("\nListePersonnes après ajout :");
        PersonneUtils.afficherPersonnes(listePersonnes);

        System.out.println(PersonneUtils.ageMoyen(listePersonnes));
        System.out.println(PersonneUtils.ageMoyen(listeObjets));
    }

}
