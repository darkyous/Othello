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

    public int evaluation(int profondeur, Plateau plateau){ //evaluation qui renvoie le score max de tous les succs de l etat en param
        int max; int min;
        if(plateau.getEchec()){
            if(plateau.getGagnant()==this.getCouleur()){
                return 65; //65 pour plus infini
            } else {
                return -65;
            }
        }
        if(profondeur==0){
            //System.out.println("eval0 " + plateau.eval0(plateau,this.getCouleur()));
            return plateau.eval0(plateau,this.getCouleur());
        }
        ArrayList<Plateau> succ = plateau.genererSuccesseurs(this);
        if(plateau.getJoueurcourant()==this){
            max = -65;
            for(Plateau p:succ){
                //System.out.println("max " + max);
                max = max(max,evaluation(profondeur-1,p));
            }
            return max;
        } else {
            min = 65;
            for(Plateau p:succ){
                //System.out.println("min " + min);
                min = min(min,evaluation(profondeur-1,p));
            }
            return min;
        }
    }

    public int evaluation(int profondeur, Plateau plateau, MethodeEvaluations eval0){  //evaluation qui renvoie le score max de tous les succs de l etat en param avec eval0 personnalisee
        int max; int min;
        if(plateau.getEchec()){
            if(plateau.getGagnant()==this.getCouleur()){
                return 65; //65 pour plus infini
            } else {
                return -65;
            }
        }
        if(profondeur==0){
            //System.out.println("eval0 " + plateau.eval0(plateau,this.getCouleur()));
            return eval0.eval0(plateau,this.getCouleur());
        }
        ArrayList<Plateau> succ = plateau.genererSuccesseurs(this);
        if(plateau.getJoueurcourant()==this){
            max = -65;
            for(Plateau p:succ){
                //System.out.println("max " + max);
                max = max(max,evaluation(profondeur-1,p));
            }
            return max;
        } else {
            min = 65;
            for(Plateau p:succ){
                //System.out.println("min " + min);
                min = min(min,evaluation(profondeur-1,p));
            }
            return min;
        }
    }

    public int evaluation_alpha_beta(int p, Plateau plateau, int alpha, int beta){ //evaluation qui renvoie le score max de tous les succs de l etat en param avec elagage alpha beta
        ArrayList<Plateau> succ = plateau.genererSuccesseurs(this);
        int score; int min; int max;
        if(plateau.getEchec()){
            if(plateau.getGagnant()==this.getCouleur()){
                return 65; //65 pour plus infini
            } else {
                return -65;
            }
        }
        if(p==0){
            return plateau.eval0(plateau,this.getCouleur());
        }
        if(plateau.getJoueurcourant()==this){
            max = -65;
            for(Plateau pl:succ){
                max=max(max,evaluation_alpha_beta(p-1,pl,alpha,beta));
                if(max>=beta){
                    return max;
                }
                alpha = max(alpha,max);
            }
            return max;
        } else {
            min = 65;
            for(Plateau pl:succ){
                min = min(min,evaluation_alpha_beta(p-1,pl,alpha,beta));
                if(min<=alpha){
                    return min;
                }
                beta = min(beta,min);
            }
            return min;
        }
    }

    public int evaluation_monte_carlo(Plateau plateau, int nbsim){ //evaluation qui utilise eval0 de monte carlo
       /*  int proba = -65;
        int max=-65;
            proba = Evaluations.eval0_monte_carlo(plateau,this.getCouleur(),nbsim);
            if(proba > max){
                max = proba;
            } */
        return Evaluations.eval0_monte_carlo(plateau,this.getCouleur(),nbsim);
    }



    public Plateau minimax(Plateau plateau, int profondeur) { // algorithme minimax (du cours)
        Plateau meilleurEtat = plateau; int max = -65; int min = 65;
        int score;
        ArrayList<Plateau> succ= plateau.genererSuccesseurs(this);
        meilleurEtat.setEchec(true);
        for(Plateau p:succ){
            score = evaluation(profondeur,p);
            //System.out.println("score :"+score);
            if(score>=max){

                meilleurEtat=p;
                max = score;
            }
        }
        return meilleurEtat;

    }

    public Plateau minimax(Plateau plateau, int profondeur, MethodeEvaluations eval) { // algorithme minimax (du cours) avec eval0 personnalise
        Plateau meilleurEtat = plateau; int max = -65; int min = 65;
        int score;
        ArrayList<Plateau> succ= plateau.genererSuccesseurs(this);
        meilleurEtat.setEchec(true);
        for(Plateau p:succ){
            score = evaluation(profondeur, plateau,eval);
            //System.out.println("score :"+score);
            if(score>=max){

                meilleurEtat=p;
                max = score;
            }
        }
        return meilleurEtat;

    }

    public Plateau minimax_monte_carlo(Plateau plateau, int nb_sim) { //minimax qui utilise la methode de monte carlo, renvoie le meilleur successeur de l'etat e en param
        Plateau meilleurEtat = plateau; int max = -65; int min = 65;
        int score;
        ArrayList<Plateau> succ= plateau.genererSuccesseurs(this);
        meilleurEtat.setEchec(true);
        for(Plateau p:succ){
            score = evaluation_monte_carlo(p,nb_sim);
            //System.out.println("score :"+score);
            if(score>=max){

                meilleurEtat=p;
                max = score;
            }
        }
        return meilleurEtat;

    }

    public Plateau minimax_alpha_beta(Plateau plateau, int profondeur) { //minimax avec elagage apha beta, renvoie le meilleur successeur de l'etat e en param
        Plateau meilleurEtat = plateau; int max = -65; int min = 65;
        int score;
        ArrayList<Plateau> succ= plateau.genererSuccesseurs(this);
        meilleurEtat.setEchec(true);
        for(Plateau p:succ){
            score = evaluation_alpha_beta(profondeur,p,-65,+65);
            //System.out.println("score :"+score);
            if(score>=max){
                meilleurEtat=p;
                max = score;
            }
        }
        return meilleurEtat;

    }

    public void mesurerTempsCalculAlphaBeta(int profondeur, Plateau plateau) { //fait par youssef, renvoie le temps pris par la fonction minimax_alpha_beta
        long debut = System.nanoTime();
        Plateau meilleurCoup = this.minimax_alpha_beta(plateau, profondeur);
        long fin = System.nanoTime();
        long tempsExecution = fin - debut;

        System.out.println("Temps de calcul pour la profondeur " + profondeur + " avec elagage alpha-bêta : " + tempsExecution + " nanosecondes.");
    }


}
