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

    public int evaluation(int profondeur, Plateau plateau, MethodeEvaluations eval0){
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

    public int evaluation_alpha_beta(int p, Plateau plateau, int alpha, int beta){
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

    public int evaluation_monte_carlo(Plateau plateau, int nbsim){
        int proba = -65;
        int min; int max=-65;
            proba = Evaluations.eval0_monte_carlo(plateau,this.getCouleur(),nbsim);
            if(proba > max){
                max = proba;
            }
        return max;
    }



    public Plateau minimax(Plateau plateau, int profondeur) {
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

    public Plateau minimax(Plateau plateau, int profondeur, MethodeEvaluations eval) {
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

    public Plateau minimax_monte_carlo(Plateau plateau, int nb_sim) {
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

    public Plateau minimax_alpha_beta(Plateau plateau, int profondeur) {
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

    public void mesurerTempsCalculAlphaBeta(int profondeur, Plateau plateau) { //fait par youssef
        long debut = System.nanoTime();

        // Appel de la fonction minimax avec élagage alpha-bêta pour calculer le meilleur coup
        Plateau meilleurCoup = this.minimax_alpha_beta(plateau, profondeur);

        long fin = System.nanoTime();
        long tempsExecution = fin - debut;

        System.out.println("Temps de calcul pour la profondeur " + profondeur + " avec elagage alpha-bêta : " + tempsExecution + " nanosecondes.");
    }


}
