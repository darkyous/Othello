import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Jeu {
    Plateau plateau;
    boolean jeuTermine;
    Joueurs j1; //joueur noir
    boolean humain1;
    Joueurs j2; //joueur blanc
    boolean humain2;

    public Jeu(boolean j1humain,boolean j2humain){

        this.plateau=new Plateau();
        Scanner scanner=new Scanner(System.in);
        String nom = "";

        while(nom.length()<1 || nom.length()>10 ){
            System.out.println("Entrer nom joueur1 (max 10 charactères)");
            nom = scanner.next();
        }
        Joueurs j1 = new Joueurs(nom,1);//noir
        nom = "";

        while(nom.length()<1 || nom.length()>10){
            System.out.println("Entrer nom joueur2 (max 10 charactères)");
            nom = scanner.next();
        }

        Joueurs j2 = new Joueurs(nom,0); //blanc
        this.j1 = j1;
        this.j2=j2;
        this.humain1=j1humain;
        this.humain2=j2humain;
        jeuTermine = false;
    }

    public void jouer(){
        int[] coup1 = {-1,-1,-1}; //ligne, colonne, coup
        int[] coup2 = {-1,-1,-1};
        Scanner scanner=new Scanner(System.in);
        while(!jeuTermine){
            if(humain1){
                this.plateau.afficherPlateau();
                while(coup1[0] <0 || coup1[0] > 7){
                    System.out.println("Entrer ligne du pion a deplacer");
                    coup1[0] = scanner.nextInt();
                }
                while(coup1[1] <0 || coup1[0] > 7){
                    System.out.println("Entrer colonne du pion a deplacer");
                    coup1[1] = scanner.nextInt();
                }
                while(coup1[2] <0 || coup1[2] > 7){
                    System.out.println("Entrer coup a jouer:\n0: haut\n1: haut droite\n2: droite\n3: bas droite\n4: bas\n5: bas gauche\n6: gauche\n7:haut gauche");
                    coup1[2] = scanner.nextInt();
                }
                this.plateau = this.plateau.calculerSuccesseur(j1,coup1[0],coup1[1],coup1[2]);
                this.jeuTermine = this.plateau.getEchec();
            }

            if(humain2 && !this.jeuTermine){
                this.plateau.afficherPlateau();
                while(coup2[0] <0 || coup2[0] > 7){
                    System.out.println("Entrer ligne du pion a deplacer");
                    coup2[0] = scanner.nextInt();
                }
                while(coup2[1] <0 || coup2[0] > 7){
                    System.out.println("Entrer colonne du pion a deplacer");
                    coup2[1] = scanner.nextInt();
                }
                while(coup2[2] <0 || coup2[2] > 7){
                    System.out.println("Entrer coup a jouer:\n0: haut\n1: haut droite\n2: droite\n3: bas droite\n4: bas\n5: bas gauche\n6: gauche\n7:haut gauche");
                    coup2[2] = scanner.nextInt();
                }
                this.plateau = this.plateau.calculerSuccesseur(j1,coup2[0],coup2[1],coup2[2]);
                this.jeuTermine = this.plateau.getEchec();
            }
        }
        this.affichetGagnant();

    }

    public void affichetGagnant(){
        this.plateau.afficherPlateau();
        if(this.plateau.getGagnant()==1){ //noir qui gagne
            System.out.println(this.j1.getNom()+" a gagne avec "+this.plateau.getNbpnoirs()+" pions!");
        } else if(this.plateau.getGagnant()==0){
            System.out.println(this.j2.getNom()+" a gagne avec "+this.plateau.getNbpblancs()+" pions!");
        } else {
            System.out.println("Egalite!");
        }
    }

}























/*
public int eval0(Plateau plateau, int couleur) {
    int score = 0;

    Compter le nombre de pions pour chaque joueur
    int nbNoirs = plateau.getNbpnoirs();  // Pions noirs (IA)
    int nbBlancs = plateau.getNbpblancs(); // Pions blancs (adversaire)

    if (couleur == 1) { // L'IA joue les noirs
        score = nbNoirs - nbBlancs; // Plus l'IA a de pions, mieux c'est
    } else { // L'IA joue les blancs
        score = nbBlancs - nbNoirs; // Plus l'IA a de pions, mieux c'est
    }
    return score;
}





 */
/*
public Plateau minimax(Plateau plateau, int profondeur, int couleur) {
    // Si profondeur 0 ou plus aucun coup possible, on retourne l'état courant
    if (profondeur == 0 || plateau.genererSuccesseurs(couleur).isEmpty()) {
        return plateau;
    }

    List<Plateau> successeurs = plateau.genererSuccesseurs(couleur);
    Plateau meilleurEtat = null;

    if (couleur == 1) { // IA (maximiseur)
        int meilleurScore = Integer.MIN_VALUE;
        for (Plateau successeur : successeurs) {
            int score = eval0(successeur, couleur);
            if (score > meilleurScore) {
                meilleurScore  = score;
                meilleurEtat   = successeur;
            }
        }
    } else {          // Adversaire (minimiseur)
        int meilleurScore = Integer.MAX_VALUE;  // <-- initialisation corrigée !
        for (Plateau successeur : successeurs) {
            int score = eval0(successeur, couleur);
            if (score < meilleurScore) {
                meilleurScore  = score;
                meilleurEtat   = successeur;
            }
        }
    }

    return meilleurEtat;
}


/*public Plateau minimaxAlphaBeta(Plateau plateau, int profondeur, int couleur, int alpha, int beta) {
    // Vérification de la fin de la partie : profondeur atteinte ou aucun coup valide
    if (profondeur == 0 || plateau.genererSuccesseurs(couleur).isEmpty()) {
        return plateau; // Retourner l'état actuel si la profondeur est atteinte ou si la partie est terminée
    }

    List<Plateau> successeurs = plateau.genererSuccesseurs(couleur);
    Plateau meilleurEtat = null;

    if (couleur == 1) {  // C'est au tour de l'IA (maximisateur)
        int meilleurScore = Integer.MIN_VALUE;
        for (Plateau successeur : successeurs) {
            // Appel récursif de minimax pour l'adversaire (minimisateur)
            Plateau successeurEval = minimaxAlphaBeta(successeur, profondeur - 1, 0, alpha, beta);
            int score = eval0(successeurEval, couleur);  // Évaluation du successeur
            if (score > meilleurScore) {
                meilleurScore = score;
                meilleurEtat = successeur;  // Choisir le successeur avec le meilleur score
            }
            alpha = Math.max(alpha, meilleurScore);  // Mettre à jour alpha
            if (beta <= alpha) {
                break;  // Élagage (si beta <= alpha, on arrête l'exploration)
            }
        }
    } else {  // C'est au tour de l'adversaire (minimisateur)
        int meilleurScore = Integer.MAX_VALUE;
        for (Plateau successeur : successeurs) {
            // Appel récursif de minimax pour l'IA (maximisateur)
            Plateau successeurEval = minimaxAlphaBeta(successeur, profondeur - 1, 1, alpha, beta);
            int score = eval0(successeurEval, couleur);  // Évaluation du successeur
            if (score < meilleurScore) {
                meilleurScore = score;
                meilleurEtat = successeur;  // Choisir le successeur avec le meilleur score
            }
            beta = Math.min(beta, meilleurScore);  // Mettre à jour beta
            if (beta <= alpha) {
                break;  // Élagage (si beta <= alpha, on arrête l'exploration)
            }
        }
    }

    return meilleurEtat;  // Retourner l'état avec le meilleur score choisi
}





public void mesurerTempsCalculAlphaBeta(int profondeur) {
    long debut = System.nanoTime();

    // Appel de la fonction minimax avec élagage alpha-bêta pour calculer le meilleur coup
    Plateau meilleurCoup = minimaxAlphaBeta(plateau, profondeur, 1, Integer.MIN_VALUE, Integer.MAX_VALUE);

    long fin = System.nanoTime();
    long tempsExecution = fin - debut;

    System.out.println("Temps de calcul pour la profondeur " + profondeur + " avec élagage alpha-bêta : " + tempsExecution + " nanosecondes.");
}









public static void main(String[] args) {
    // Test du temps de calcul avec élagage alpha-bêta pour différentes profondeurs
    Jeu jeu = new Jeu(1, 0);  // IA joue les noirs
    for (int profondeur = 1; profondeur <= 4; profondeur++) {
        System.out.println("Mesure du temps pour profondeur " + profondeur + " :");
        jeu.mesurerTempsCalculAlphaBeta(profondeur);
    }
}


 */







