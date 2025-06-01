public class Evaluations {

    public static int eval0(Plateau plateau, int couleur) { //evaluation selon la difference de pts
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

    public static int eval1(Plateau plateau, int couleur) { //Les coins comptent +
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

}
