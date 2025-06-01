import java.util.Scanner;

import static java.lang.Math.abs;
import static java.lang.Thread.sleep;

public class Jeu {
    Plateau plateau;
    boolean jeuTermine;
    Joueurs j1; //joueur noir
    boolean humain1;
    Joueurs j2; //joueur blanc
    boolean humain2;
    int difficulteIA1;
    int difficulteIA2;
    boolean delai;

    public Jeu(){
        this.setJoueurHumain();
        boolean j1humain = this.humain1;
        boolean j2humain = this.humain2;

        this.plateau=new Plateau();
        Scanner scanner=new Scanner(System.in);
        String nom = "";
        int difficulte1 = -1; int difficulte2 = -1;
        if(!j1humain){
            while(difficulte1>3 || difficulte1<1){
                System.out.println("Dificulte de l IA 1: 1, 2 ou 3");
                difficulte1 = scanner.nextInt();
            }
            this.difficulteIA1=difficulte1;
        }
        if(!j2humain){
            while(difficulte2>3 || difficulte2<1){
                System.out.println("Diificulte de l IA 2: 1, 2 ou 3");
                difficulte2 = scanner.nextInt();
            }
            this.difficulteIA2=difficulte2;
        }

        if(!j1humain || !j2humain){
            int num=-1;
            while(num<0 || num>1){
                System.out.println("AJouter des delais pendant les tours des IA ? (1: oui, 0:non)");
                num= scanner.nextInt();
            }
            if(num==1){
                this.delai=true;
            } else {
                this.delai=false;
            }
        }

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

    public Jeu(int i){
        //vide juste pour tests
    }

    public int getDifficulteIA1(){
        return difficulteIA1;
    }

    public int getDifficulteIA2(){
        return difficulteIA2;
    }

    public void jouer(){
        int[] coup1 = {-1,-1,-1}; //ligne, colonne, coup
        int[] coup2 = {-1,-1,-1};
        Scanner scanner=new Scanner(System.in);
        while(!jeuTermine){
            coup1[0] = -1;coup2[0] = -1;coup1[1] = -1;coup2[1] = -1;coup1[2] = -1;coup2[2] = -1;
            this.plateau.afficherPlateau();
            System.out.println(j1.getNom() + " joue(noir)");
            if(humain1){
                while(coup1[0] <0 || coup1[0] > 7){
                    System.out.println("Entrer ligne du pion a deplacer");
                    coup1[0] = scanner.nextInt();
                }
                while(coup1[1] <0 || coup1[0] > 7){
                    System.out.println("Entrer colonne du pion a deplacer");
                    coup1[1] = scanner.nextInt();
                }
                while(coup1[2] <0 || coup1[2] > 8){
                    System.out.println("Entrer coup a jouer:\n0: haut\n1: haut droite\n2: droite\n3: bas droite\n4: bas\n5: bas gauche\n6: gauche\n7:haut gauche\n8: passer");
                    coup1[2] = scanner.nextInt();
                }
                this.plateau = this.plateau.calculerSuccesseur(j1,coup1[0],coup1[1],coup1[2]);
                this.jeuTermine = this.plateau.getEchec();
                this.plateau.afficherPlateau();
                this.affichercoup(j1.getNom(),coup1[0],coup1[1],coup1[2]);

            } else { //IA qui joue
                if(this.delai){
                    try {
                        sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                this.plateau = this.j1.minimax(this.plateau,this.difficulteIA1);
                this.plateau.afficherPlateau();
            }



            System.out.println(j2.getNom()+" joue (blanc)");

            if(!jeuTermine){
                if(humain2){
                    this.plateau.afficherPlateau();
                    while(coup2[0] <0 || coup2[0] > 7){
                        System.out.println("Entrer ligne du pion a deplacer");
                        coup2[0] = scanner.nextInt();
                    }
                    while(coup2[1] <0 || coup2[1] > 7){
                        System.out.println("Entrer colonne du pion a deplacer");
                        coup2[1] = scanner.nextInt();
                    }
                    while(coup2[2] <0 || coup2[2] > 8){
                        System.out.println("Entrer coup a jouer:\n0: haut\n1: haut droite\n2: droite\n3: bas droite\n4: bas\n5: bas gauche\n6: gauche\n7:haut gauche");
                        coup2[2] = scanner.nextInt();
                    }
                    this.plateau = this.plateau.calculerSuccesseur(j2,coup2[0],coup2[1],coup2[2]);
                    this.jeuTermine = this.plateau.getEchec();
                    this.plateau.afficherPlateau();
                    this.affichercoup(j2.getNom(),coup1[0],coup1[1],coup1[2]);
                } else {
                    if(this.delai){
                        try {
                            sleep(5000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    this.plateau = this.j2.minimax(this.plateau,this.difficulteIA2);
                    this.plateau.afficherPlateau();
                }
            }
            if(!this.jeuTermine){ //verifie qu il reste des coups possibles sinon fini jeu
                this.jeuTermine= plateau.jeuTermine();
            }
        }
        this.afficherGagnant();

    }

    public void afficherGagnant(){
        this.plateau.afficherPlateau();
        if(this.plateau.getGagnant()==1){ //noir qui gagne
            System.out.println(this.j1.getNom()+" a gagne avec "+this.plateau.getNbpnoirs()+" pions!");
        } else if(this.plateau.getGagnant()==0){
            System.out.println(this.j2.getNom()+" a gagne avec "+this.plateau.getNbpblancs()+" pions!");
        } else {
            System.out.println("Egalite!");
        }
    }

    public void affichercoup(String nom,int ligne, int colonne, int coup){
        StringBuilder msg = new StringBuilder();
        msg.append(nom + " a joue ");
        switch(coup){
            case 0:
                msg.append("sauter haut depuis depuis");
                break;
            case 1:
                msg.append("sauter haut droite depuis");
                 break;
            case 2:
                msg.append("sauter droite depuis");
                break;
            case 3:
                msg.append("sauter bas droite depuis");
                break;
            case 4:
                msg.append("sauter bas depuis");
                break;
            case 5:
                msg.append("sauter bas gauche depuis");
                break;
            case 6:
                msg.append("sauter gauche depuis");
                break;
            case 7:
                msg.append("sauter haut gauche depuis");
                break;
            case 8:
                msg.append("passer depuis");
                break;
        }
        msg.append(" "+ligne + ";" + colonne);
    }

    public void setJoueurHumain(){

        Scanner scanner=new Scanner(System.in);
        int num = -1;
        while(num<0 || num>1){
            System.out.println("Joueur 1 humain ? (1: oui, 0:non)");
            num= scanner.nextInt();
        }
        if(num==1){
            this.humain1 = true;
        } else{
            this.humain1 = false;
        }

        num = -1;

        while(num<0 || num>1){
            System.out.println("Joueur 2 humain ? (1: oui, 0:non)");
            num= scanner.nextInt();
        }
        if(num==1){
            this.humain2 = true;
        } else{
            this.humain2 = false;
        }


    }

    public Joueurs getJ1(){
        return this.j1;
    }

    public Joueurs getJ2(){
        return this.j2;
    }



    public Joueurs autreJoueur(Joueurs j){
        if(j.equals(j1)){
            return j2;
        } else {
            return j1;
        }
    }

    public int comparerEvals(MethodeEvaluations eval1, MethodeEvaluations eval2, int profondeur) {
        Joueurs j1 = new Joueurs("j1", 1);
        Joueurs j2 = new Joueurs("j2", 0);
        Plateau plateau = new Plateau();


        int joueurcourant = -1; //-1 pour joueur 1 et 1 pour j2
        boolean jeuTermine = false;
        while (!jeuTermine) {
            if (joueurcourant == 0) {
                plateau = j1.minimax(plateau, profondeur, eval1);
            } else {
                plateau = j2.minimax(plateau, profondeur, eval2);
            }
            jeuTermine = plateau.jeuTermine();
            joueurcourant = plateau.autreCouleur(joueurcourant);
        }

        int gagnant = plateau.getGagnant();
        if (gagnant == 1) {
            //System.out.println("eval1 gagne");
            return 1;
        } else if (gagnant == 0) {
            //System.out.println("eval2 gagne");
            return 2;
        } else {
            //System.out.println("equivalent");
            return 0;
        }
    }

    public int comparerEvals_monte_carlo(MethodeEvaluations eval1, int profondeur, int nbsim) {
        Joueurs j1 = new Joueurs("j1", 1);
        Joueurs j2 = new Joueurs("j2", 0);
        Plateau plateau = new Plateau();


        int joueurcourant = -1; //-1 pour joueur 1 et 1 pour j2
        boolean jeuTermine = false;
        while (!jeuTermine) {
            if (joueurcourant == 0) {
                plateau = j1.minimax(plateau, profondeur, eval1);
            } else {
                plateau = j2.minimax_monte_carlo(plateau, nbsim);
            }
            jeuTermine = plateau.jeuTermine();
            joueurcourant = plateau.autreCouleur(joueurcourant);
        }

        int gagnant = plateau.getGagnant();
        if (gagnant == 1) {
            //System.out.println("eval1 gagne");
            return 1;
        } else if (gagnant == 0) {
            //System.out.println("eval2 gagne");
            return 2;
        } else {
            //System.out.println("equivalent");
            return 0;
        }
    }

    public void meilleureEval(MethodeEvaluations eval1, MethodeEvaluations eval2) {
        int scoree1 = 0;
        int scoree2 = 0;
        int profondeur = 1;
        int gagnant;
        while(abs(scoree2-scoree1)<2 && profondeur<10){ //tant que pas au moins 2 pts de difference, continue a tester, verifier aussi la profondeur
            System.out.println(profondeur);
                gagnant = comparerEvals(eval1, eval2, profondeur);
                if(gagnant==1){ //partie 1
                    scoree1++;
                } else if(gagnant==2){
                    scoree2++;
                }
                gagnant = comparerEvals(eval2, eval1, profondeur);
                if(gagnant==2){ //partie 2 (on invrse l ordre des joeurs)
                    scoree1++;
                } else if(gagnant==1){
                    scoree2++;
                }
            profondeur++;
        }
        System.out.println("score 1 "+scoree1);
        System.out.println("score 2 "+scoree2);
        if(profondeur==10){
            System.out.println("eval equivalentes");
        } else if(scoree1>scoree2){
            System.out.println("eval1 meilleure");
        } else {
            System.out.println("eval2 meilleure");
        }
    }

    public void meilleureEval_monteCarlo(MethodeEvaluations eval1, int nbsim, int profondeur) {
        int scoree1 = 0;
        int scoree2 = 0;
        int gagnant;
        while(abs(scoree2-scoree1)<2 && profondeur<10){ //tant que pas au moins 2 pts de difference, continue a tester, verifier aussi la profondeur
            gagnant = comparerEvals_monte_carlo(eval1, profondeur, nbsim);
            if(gagnant==1){ //partie 1
                scoree1++;
            } else if(gagnant==2){
                scoree2++;
            }
            gagnant = comparerEvals_monte_carlo(eval1, profondeur, nbsim);
            if(gagnant==1){ //partie 2 (on inverse pas l ordre des joueurs ici)
                scoree1++;
            } else if(gagnant==2){
                scoree2++;
            }
            profondeur++;
        }
        System.out.println("score 1 "+scoree1);
        System.out.println("score 2 "+scoree2);
        if(profondeur==10){
            System.out.println("eval equivalentes");
        } else if(scoree1>scoree2){
            System.out.println("eval1 meilleure");
        } else {
            System.out.println("monte carlo meilleure");
        }
    }




}























/*






 */
/*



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














public static void main(String[] args) {
    // Test du temps de calcul avec élagage alpha-bêta pour différentes profondeurs
    Jeu jeu = new Jeu(1, 0);  // IA joue les noirs
    for (int profondeur = 1; profondeur <= 4; profondeur++) {
        System.out.println("Mesure du temps pour profondeur " + profondeur + " :");
        jeu.mesurerTempsCalculAlphaBeta(profondeur);
    }
}


 */







