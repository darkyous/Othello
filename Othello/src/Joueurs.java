import javax.swing.*;
import java.util.ArrayList;

import static java.lang.Math.max;
import static java.lang.Math.min;

public class Joueurs {
    private String nom;
    private int couleur;

    public Joueurs(String nom, int couleur) {
        this.nom = nom;
        this.couleur = couleur;
    }

    public int getCouleur(){
        return this.couleur;
    }

    public String getNom(){
        return this.nom;
    }

    public int evaluation(int profondeur, Plateau plateau){
        int max; int min;
        if(plateau.getEchec()){
            if(plateau.getGagnant()==this.getCouleur()){
                return 65; //65 pour plus infini
            } else {
                return -65;
            }
        }
        if(profondeur==0){
            return plateau.eval0(plateau,this.getCouleur());
        }
        ArrayList<Plateau> succ = plateau.genererSuccesseurs(this);
        if(plateau.getJoueurcourant()==this){
            max = -65;
            for(Plateau p:succ){
                max = max(max,evaluation(profondeur-1,p));
            }
            return max;
        } else {
            min = 65;
            for(Plateau p:succ){
                min = min(min,evaluation(profondeur-1,p));
            }
            return min;
        }
    }

    public Plateau minimax(Plateau plateau, int profondeur) {
        Plateau meilleurEtat = plateau; int max = -65; int min = 65;
        int score;
        ArrayList<Plateau> succ= plateau.genererSuccesseurs(this);
        meilleurEtat.setEchec(true);
        for(Plateau p:succ){
            score = evaluation(profondeur,p);
            if(score>=max){
                meilleurEtat=p;
                max = score;
            }
        }
        return meilleurEtat;

    }

}
