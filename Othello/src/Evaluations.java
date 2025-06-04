public class Evaluations {

    public static int eval0(Plateau plateau, int couleur) { //evaluation selon la difference de pts avec adversaire
        int score = 0;
        int nbNoirs = plateau.getNbpnoirs();
        int nbBlancs = plateau.getNbpblancs();
        //System.out.println("nb noirs " + nbNoirs +"nb blancs" + nbBlancs);
        if (couleur == 1) {
            score = nbNoirs - nbBlancs;
        } else {
            score = nbBlancs - nbNoirs; //difference de score
        }
        return score;
    }

    public static int eval1(Plateau plateau, int couleur) { //evalue un etat selon la differnce de point avec l adversaire et Les cases coins comptent +
        int score = 0;
        int nbNoirs = plateau.getNbpnoirs();
        int nbBlancs = plateau.getNbpblancs();
        //System.out.println("nb noirs " + nbNoirs +"nb blancs" + nbBlancs);
        if (couleur == 1) {
            score = nbNoirs - nbBlancs;
        } else {
            score = nbBlancs - nbNoirs;
        }
        if(plateau.getCase(0,0)==couleur) {
            score = score + 5;
        }
        if(plateau.getCase(0,7)==couleur) {
            score = score + 5;
        }
        if(plateau.getCase(7,0)==couleur) {
            score = score + 5;
        }
        if(plateau.getCase(7,7)==couleur) {
            score = score + 5;
        }
        return score;
    }

    public static int eval0_monte_carlo(Plateau plateau, int couleur, int nbsim) { //lance nbsim parties aléatoires et renvoie le pourcentage de victoire

        int score = 0; double proba;
            for(int i =0; i<nbsim; i++) { //genere nbsim partir aleatoire et augmente le socre si le joueur gagne
                if (plateau.jeuAleatoire(couleur,124) == couleur) {
                    score++;
                }
            }

        proba = ((double) score / nbsim) * 100; //pourcentage por eviter de devoir renvoyer un flat
        return (int)(proba * 2 - 1);//formule dans le cours

    }

}
