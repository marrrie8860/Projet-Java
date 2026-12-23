/* TDTP1 Exercice 4
 * POUQUET Marie
 * Septembre 2026
 */
package exo4;

import java.util.Scanner;

/**
 *
 * @author mrgoncalves
 */
public class Exo4 {

    public static int menu() {
        //choix d'une opération
        Scanner sc;
        int rep;
        sc = new Scanner(System.in);
        System.out.println("Que voulez vous faire ?");
        System.out.println("1 : Afficher les intervalles");
        System.out.println("2 : Ajouter un intervalle");
        System.out.println("3 : Calculer la longueur totale");
        System.out.println("4 : Quitter");
        rep = sc.nextInt();
        return rep;
    }
    /**
     * Saisit un intervalle [a,b] à l'emplacement ind du tableau.
     * Redemande la saisie tant que a est supérieur à b.
     */
    public static void saisirIntervalle(int tabl[][], int ind) {
        //saisie d'un intervalle
        Scanner sc;
        sc = new Scanner(System.in);
        tabl[ind][0] = sc.nextInt();
        tabl[ind][1] = sc.nextInt();
        while (tabl[ind][0] > tabl[ind][1])
        {
            System.out.println("Erreur. Recommencer :");
            tabl[ind][0] = sc.nextInt();
            tabl[ind][1] = sc.nextInt();
        }
    }
    /**
     * Remplit tout le tableau en demandant à l'utilisateur de saisir chacun des intervalles, l'un après l'autre.
     */
    public static void remplirTableau(int tabl[][]) {
        //remplissage du tableau        
        int i;
        for (i = 1; i <= tabl.length; i++) {
            System.out.println("Quel est le " + i + "eme intervalle ?");
            saisirIntervalle(tabl, i-1);
        }
    }
    /**
     * Affiche tous les intervalles du tableau, numérotés, sous la forme [début,fin].
     */
    public static void afficherTableau(int tabl[][]) {
        //affichage du tableau
        int i;
        System.out.println("Voici les intervalles :");
        for (i = 0; i < tabl.length; i++) {
            System.out.println((i + 1) + " - [" + tabl[i][0] + "," + tabl[i][1] + "]");
        }
        System.out.println();
    }
    /**
     * Ajoute un intervalle au tableau : crée un nouveau tableau d'une ligne de plus, recopie les anciens intervalles,
     * puis saisit le nouvel intervalle et affiche le résultat.
     */
    public static int[][] ajouterIntervalle(int tabl[][]) {
        //ajout d'un intervalle  
        int[][] tabTemp;
        int nb1 = tabl.length + 1;
        tabTemp=tabl;
        tabl = new int[nb1][2];
        
        System.out.println("Vous avez choisi d'ajouter un intervalle");
        for (int i = 0; i < nb1 - 1; i++) {
            tabl[i] = tabTemp[i];
        }
        System.out.println("Quel est le nouvel intervalle ?");
        saisirIntervalle(tabl, nb1 - 1);
        afficherTableau(tabl);
        return tabl;
    }
    
    public static int longueurTotale(int tabl[][]) {
        //somme des longueurs de tous les intervalles
        int total = 0;
        for (int i = 0; i < tabl.length; i++) {
            total = total + (tabl[i][1] - tabl[i][0]);
        }
        return total;
    }

    public static void main(String[] args) {
        int nb;
        int tab[][];
        int rep;
        Scanner sc;
        sc = new Scanner(System.in);

        System.out.println("Combien d'intervalles voulez-vous saisir ?");
        nb = sc.nextInt();
        while (nb <= 0) {
            System.out.println("Erreur. Il faut au moins 1 intervalle. Recommencer :");
            nb = sc.nextInt();
        }
        tab = new int[nb][2];
        remplirTableau(tab);
        rep=-1;
        while (rep != 4) {
            rep = menu();
            switch (rep) {
                case 1:
                    afficherTableau(tab);
                    break;
                case 2:
                    tab = ajouterIntervalle(tab);
                    break;
                case 3:
                    System.out.println("Longueur totale : " + longueurTotale(tab));
                    break;
                case 4:
                    System.out.println("Au revoir");
                    break;
                default:
                    System.out.println("Choix non valide");
            }
        } 
    }  
}
