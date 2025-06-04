import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Plateau {
    private final int taille = 8;
    private int[][] plateau;
    private int nbpblancs; //nb pions blancs
    private int nbpnoirs; //nb pions noirs
    private boolean echec;
    private Joueurs joueurcourant;


    public Plateau() { //initialise le plateau avec 4 pions au milieu
        this.plateau = new int[taille][taille];
        // -1 vide 0 blanc 1 noir
        for (int i = 0; i < this.taille; i++) {
            for (int j = 0; j < this.taille; j++) {
                this.modifcase(i, j, -1);
            }
        }

        this.plateau[3][3] = 0; //Initialisation pieces de depart (etat initial)
        this.plateau[4][4] = 0;
        this.plateau[4][3] = 1;
        this.plateau[3][4] = 1;

        this.nbpblancs = 2;
        this.nbpnoirs = 2;
        this.echec = false;
        this.joueurcourant = null;
    }


    public void setEchec(boolean b) {
        this.echec = b;
    }
    
    public boolean getEchec() {
        return this.echec;
    }

    public void modifcase(int longueur, int largeur, int v) { //modifie la case ligne i colonne j
        this.plateau[longueur][largeur] = v;
    }

    public int getCase(int longueur, int largeur) {
        return this.plateau[longueur][largeur];
    }

    public void afficherPlateau() { //affiche le plateau en remplaçant les -1 par des . 0 par B et 1 par N
        System.out.print("   ");
        for (int k = 0; k < this.taille; k++) {
            System.out.print(k + "  ");
        }
        System.out.println("");
        for (int i = 0; i < this.taille; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < this.taille; j++) {
                if (this.getCase(i, j) == -1) {
                    System.out.print(" . ");
                } else if (this.getCase(i, j) == 0) {
                    System.out.print(" B ");
                } else {
                    System.out.print(" N ");
                }
            }
            System.out.print("\n");
        }
        System.out.print("\n");
        System.out.print("\n");
    }


    public int autreCouleur(int couleur) { //renvoie l'autre couleur de celle en param
        if (couleur == 0) {
            return 1;
        } else if (couleur == 1) {
            return 0;
        } else {
            return -1;
        }
    }

    public boolean sauterhaut(int longueur, int largeur, int couleur) { //renvoie true si peut sauter vers le haut depuis pos donnee
        int cases;
        if (largeur <= 7 && largeur >= 0 && longueur >= 0 && longueur <= 7) {
            cases = this.getCase(longueur, largeur);
            if (cases == -1) {
                return true;
            }
            if (longueur > 7 || largeur > 7 || largeur < 0 || longueur < 0 || cases == couleur) {
                return false;
            } else {
                return sauterhaut(longueur - 1, largeur, couleur);
            }
        }
        return false;
    }

    public boolean sauterhautdroite(int longueur, int largeur, int couleur) { //renvoie true si peut sauter vers le haut droite depuis pos donnee
        int cases;
        if (largeur <= 7 && largeur >= 0 && longueur >= 0 && longueur <= 7) {
            cases = this.getCase(longueur, largeur);
            if (cases == -1) {
                return true;
            }
            if (longueur > 7 || largeur > 7 || largeur < 0 || longueur < 0 || cases == couleur) {
                return false;
            } else {
                return sauterhautdroite(longueur - 1, largeur + 1, couleur);
            }
        }
        return false;
    }

    public boolean sauterdroite(int longueur, int largeur, int couleur) { //renvoie true si peut sauter vers la droite depuis pos donnee
        int cases;
        if (largeur <= 7 && largeur >= 0 && longueur >= 0 && longueur <= 7) {
            cases = this.getCase(longueur, largeur);
            if (cases == -1) {
                return true;
            }
            if (longueur > 7 || largeur > 7 || largeur < 0 || longueur < 0 || cases == couleur) {
                return false;
            } else {
                return sauterdroite(longueur, largeur + 1, couleur);
            }
        }
        return false;
    }

    public boolean sauterbasdroite(int longueur, int largeur, int couleur) { //renvoie true si peut sauter vers le bas droite depuis pos donnee
        int cases;
        if (largeur <= 7 && largeur >= 0 && longueur >= 0 && longueur <= 7) {
            cases = this.getCase(longueur, largeur);
            if (cases == -1) {
                return true;
            }
            if (longueur > 7 || largeur > 7 || largeur < 0 || longueur < 0 || cases == couleur) {
                return false;
            } else {
                return sauterbasdroite(longueur + 1, largeur + 1, couleur);
            }
        }
        return false;
    }

    public boolean sauterbas(int longueur, int largeur, int couleur) { //renvoie true si peut sauter vers bas depuis pos donnee
        int cases;
        if (largeur <= 7 && largeur >= 0 && longueur >= 0 && longueur <= 7) {
            cases = this.getCase(longueur, largeur);
            if (cases == -1) {
                return true;
            }
            if (longueur > 7 || largeur > 7 || largeur < 0 || longueur < 0 || cases == couleur) {
                return false;
            } else {
                return sauterbas(longueur + 1, largeur, couleur);
            }
        }
        return false;
    }

    public boolean sauterbasgauche(int longueur, int largeur, int couleur) { //renvoie true si peut sauter vers bas gauche depuis pos donnee
        int cases;
        if (largeur <= 7 && largeur >= 0 && longueur >= 0 && longueur <= 7) {
            cases = this.getCase(longueur, largeur);
            if (cases == -1) {
                return true;
            }
            if (longueur > 7 || largeur > 7 || largeur < 0 || longueur < 0 || cases == couleur) {
                return false;
            } else {
                return sauterbasgauche(longueur + 1, largeur - 1, couleur);
            }
        }
        return false;
    }

    public boolean sautergauche(int longueur, int largeur, int couleur) { //renvoie true si peut sauter vers gauche depuis pos donnee
        int cases;
        if (largeur <= 7 && largeur >= 0 && longueur >= 0 && longueur <= 7) {
            cases = this.getCase(longueur, largeur);
            if (cases == -1) {
                return true;
            }
            if (longueur > 7 || largeur > 7 || largeur < 0 || longueur < 0 || cases == couleur) {
                return false;
            } else {
                return sautergauche(longueur, largeur - 1, couleur);
            }
        }
        return false;
    }

    public boolean sauterhautgauche(int longueur, int largeur, int couleur) { //renvoie true si peut sauter vers haut gauche depuis pos donnee
        int cases;
        if (largeur <= 7 && largeur >= 0 && longueur >= 0 && longueur <= 7) {
            cases = this.getCase(longueur, largeur);
            if (cases == -1) {
                return true;
            }
            if (longueur > 7 || largeur > 7 || largeur < 0 || longueur < 0 || cases == couleur) {
                return false;
            } else {
                return sauterhautgauche(longueur - 1, largeur - 1, couleur);
            }
        }
        return false;
    }




    public Plateau(Plateau autre) { //copie le plateau en param
        this.plateau = new int[this.taille][this.taille];
        for (int i = 0; i < this.taille; i++) {
            for (int j = 0; j < this.taille; j++) {
                this.plateau[i][j] = autre.getCase(i, j);
            }
        }

        this.nbpblancs = autre.nbpblancs;
        this.nbpnoirs = autre.nbpnoirs;
        this.echec = autre.echec;
    }

    public void setnbblanc(int i){ //set le nb de pions blancs
        this.nbpblancs = i;
    }

    public void setnbboirs(int i){//set le nb de pions noirs
        this.nbpnoirs = i;
    }

    public int getNbpblancs(){
        return this.nbpblancs;
    }

    public int getNbpnoirs(){
        return this.nbpnoirs;
    }

    public int getnbpcouleur(int couleur){
        if(couleur==1){
            return getNbpnoirs();
        } else {
            return getNbpblancs();
        }
    }

    public void setpiontcouleur(int couleur, int i){
        if(couleur==1){
            this.setnbboirs(i);
        } else {
            this.setnbblanc(i);
        }
    }



    public int eval0(Plateau plateau, int couleur) { //evaluation selon la difference de pts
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



    public Plateau calculerSuccesseur(Joueurs joueur, int ligne, int colonne, int coup) { //coup sens horaire
        //System.out.println("cOUP " + coup);
        this.joueurcourant = joueur;
        Plateau nouveau = new Plateau(this);
        nouveau.setEchec(true);
        int couleur = joueur.getCouleur();
        int nbpions = 0;
        switch (coup) {
            case 0: // haut
                if (ligne>0 && sauterhaut(ligne - 1, colonne, couleur) && getCase(ligne - 1, colonne) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1); //enleve le pion qu on veut bouger
                    ligne--;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) { //mange les pions adverses
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne--;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur); //met le pion derriere tous ceux qu on a mange
                }
                break;
            case 1: // haut droite
                if (ligne>0 && colonne<7 && sauterhautdroite(ligne - 1, colonne + 1, couleur) && getCase(ligne - 1, colonne + 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    ligne--;
                    colonne++;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne--;
                        colonne++;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 2: // droite
                if (colonne<7 && sauterdroite(ligne, colonne + 1, couleur) && getCase(ligne, colonne + 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    colonne++;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        colonne++;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 3: // bas droite
                if (colonne<7 && ligne<7 && sauterbasdroite(ligne + 1, colonne + 1, couleur) && getCase(ligne + 1, colonne + 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    ligne++;
                    colonne++;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne++;
                        colonne++;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 4: // bas
                if (ligne<7 && sauterbas(ligne + 1, colonne, couleur) && getCase(ligne + 1, colonne) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    ligne++;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne++;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 5: // bas gauche
                if (ligne<7 && colonne>0 && sauterbasgauche(ligne + 1, colonne - 1, couleur) && getCase(ligne + 1, colonne - 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    ligne++;
                    colonne--;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne++;
                        colonne--;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 6: // gauche
                if (colonne>0 && sautergauche(ligne, colonne - 1, couleur) && getCase(ligne, colonne - 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    colonne--;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        colonne--;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 7: // haut gauche
                if (colonne>0 && ligne > 0 && sauterhautgauche(ligne - 1, colonne - 1, couleur) && getCase(ligne - 1, colonne - 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    ligne--;
                    colonne--;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne--;
                        colonne--;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 8: // passer
                //System.out.println("passer");
                nouveau.setEchec(false);
                return nouveau;
        }

        if (nbpions > 0) {
            nouveau.setEchec(false); //si pion mange etat pas echec
            nouveau.setpiontcouleur(couleur, nouveau.getnbpcouleur(couleur) + nbpions + 1); //update le nombre de pions de chaque joueur (le plus 1 pour le nouveau pion ajoute)
            nouveau.setpiontcouleur(autreCouleur(couleur), nouveau.getnbpcouleur(autreCouleur(couleur)) - nbpions);
            //System.out.println("Cas : " + coup);
        }

        return nouveau;
    }

    public Plateau calculerSuccesseur(int couleur, int ligne, int colonne, int coup) { //coup sens horaire
        //System.out.println("cOUP " + coup);
        Plateau nouveau = new Plateau(this);
        nouveau.setEchec(true);
        int nbpions = 0;
        switch (coup) {
            case 0: // haut
                if (ligne>0 && sauterhaut(ligne - 1, colonne, couleur) && getCase(ligne - 1, colonne) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1); //enleve le pion qu on veut bouger
                    ligne--;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) { //mange les pions adverses
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne--;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur); //met le pion derriere tous ceux qu on a mange
                }
                break;
            case 1: // haut droite
                if (ligne>0 && colonne<7 && sauterhautdroite(ligne - 1, colonne + 1, couleur) && getCase(ligne - 1, colonne + 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    ligne--;
                    colonne++;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne--;
                        colonne++;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 2: // droite
                if (colonne<7 && sauterdroite(ligne, colonne + 1, couleur) && getCase(ligne, colonne + 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    colonne++;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        colonne++;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 3: // bas droite
                if (colonne<7 && ligne<7 && sauterbasdroite(ligne + 1, colonne + 1, couleur) && getCase(ligne + 1, colonne + 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    ligne++;
                    colonne++;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne++;
                        colonne++;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 4: // bas
                if (ligne<7 && sauterbas(ligne + 1, colonne, couleur) && getCase(ligne + 1, colonne) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    ligne++;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne++;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 5: // bas gauche
                if (ligne<7 && colonne>0 && sauterbasgauche(ligne + 1, colonne - 1, couleur) && getCase(ligne + 1, colonne - 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    ligne++;
                    colonne--;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne++;
                        colonne--;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 6: // gauche
                if (colonne>0 && sautergauche(ligne, colonne - 1, couleur) && getCase(ligne, colonne - 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    colonne--;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        colonne--;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 7: // haut gauche
                if (colonne>0 && ligne > 0 && sauterhautgauche(ligne - 1, colonne - 1, couleur) && getCase(ligne - 1, colonne - 1) == autreCouleur(couleur)) {
                    //nouveau.modifcase(ligne, colonne, -1);
                    ligne--;
                    colonne--;
                    while (getCase(ligne, colonne) == autreCouleur(couleur)) {
                        nouveau.modifcase(ligne, colonne, couleur);
                        ligne--;
                        colonne--;
                        nbpions++;
                    }
                    nouveau.modifcase(ligne, colonne, couleur);
                }
                break;
            case 8: // passer
                //System.out.println("passer");
                nouveau.setEchec(false);
                return nouveau;
        }

        if (nbpions > 0) {
            nouveau.setEchec(false); //si pion mange etat pas echec
            nouveau.setpiontcouleur(couleur, nouveau.getnbpcouleur(couleur) + nbpions + 1); //update le nombre de pions de chaque joueur (le plus 1 pour le nouveau pion ajoute)
            nouveau.setpiontcouleur(autreCouleur(couleur), nouveau.getnbpcouleur(autreCouleur(couleur)) - nbpions);
            //System.out.println("Cas : " + coup);
        }

        return nouveau;
    }

    public ArrayList<Plateau> genererSuccesseurs(Joueurs joueur) {
        //this.joueurcourant = joueur;
        ArrayList<Plateau> successeurs = new ArrayList<>();
        Plateau resultat = this;
        Plateau tmp;
        for (int ligne = 0; ligne < this.taille; ligne++) {
            for (int colonne = 0; colonne < this.taille; colonne++) {
                ////System.out.println("a");
               if(this.getCase(ligne,colonne)== joueur.getCouleur()){
                   for(int i=0;i<8;i++) {
                       tmp = calculerSuccesseur(joueur,ligne,colonne,i);
                       if(!tmp.getEchec()){
                           successeurs.add(tmp);
                       }
                   }
                   //resultat.afficherPlateau();

               }
            }
        }
        return successeurs;

    }

    public ArrayList<Integer> coupsPossibles(int couleur,int ligne, int colonne) {
        ArrayList<Integer> coupsPossibles = new ArrayList<>();

        if (ligne>0 && sauterhaut(ligne - 1, colonne, couleur) && getCase(ligne - 1, colonne) == autreCouleur(couleur)) {
           coupsPossibles.add(0);
        }
        if (ligne>0 && colonne<7 && sauterhautdroite(ligne - 1, colonne + 1, couleur) && getCase(ligne - 1, colonne + 1) == autreCouleur(couleur)) {
          coupsPossibles.add(1);
        }
        if (colonne<7 && sauterdroite(ligne, colonne + 1, couleur) && getCase(ligne, colonne + 1) == autreCouleur(couleur)) {
            coupsPossibles.add(2);
        }
        if (colonne<7 && ligne<7 && sauterbasdroite(ligne + 1, colonne + 1, couleur) && getCase(ligne + 1, colonne + 1) == autreCouleur(couleur)) {
        coupsPossibles.add(3);}
        if (ligne<7 && sauterbas(ligne + 1, colonne, couleur) && getCase(ligne + 1, colonne) == autreCouleur(couleur)) {
        coupsPossibles.add(4);}
        if (ligne<7 && colonne>0 && sauterbasgauche(ligne + 1, colonne - 1, couleur) && getCase(ligne + 1, colonne - 1) == autreCouleur(couleur)) {
        coupsPossibles.add(5);}
        if (colonne>0 && sautergauche(ligne, colonne - 1, couleur) && getCase(ligne, colonne - 1) == autreCouleur(couleur)) {
        coupsPossibles.add(6);}
        if (colonne>0 && ligne > 0 && sauterhautgauche(ligne - 1, colonne - 1, couleur) && getCase(ligne - 1, colonne - 1) == autreCouleur(couleur)) {
        coupsPossibles.add(7);}

        coupsPossibles.add(8);
        return coupsPossibles;
    }

    public Joueurs getJoueurcourant(){
        return this.joueurcourant;
    }

    public int jeuAleatoire(int joueur,int max){
        Random rand = new Random();
         //arrete les parties au tour max, juste la pour ne pas faire exploser mon PC
        int ligne=-1; int colonne=-1; int coup; ArrayList<Integer> coupsPossibles; int gagnant;
        rand.setSeed(System.currentTimeMillis());
        while(ligne<0 || colonne<0 || colonne>7 || ligne>7 || this.getCase(ligne,colonne)!=joueur){ //choisi case aleatoire jusqu a ce qu on tombe sur une a nous
            ligne=rand.nextInt(7);
            //System.out.println("ligne " + ligne);
            colonne=rand.nextInt(7);

        }
        //System.out.println("ligne, colonne "+ ligne + "" + colonne);
        //System.out.println("joueur " + joueur);
        coupsPossibles = this.coupsPossibles(joueur,ligne,colonne);
        coup=rand.nextInt(coupsPossibles.size());
        coup = coupsPossibles.get(coup);
        //System.out.println("coup choisi"+coup);
        Plateau nouveau = this.calculerSuccesseur(joueur,ligne,colonne,coup);
        //nouveau.afficherPlateau();
        //System.out.println(max);

        if(nouveau.getEchec() || nouveau.jeuTermine() || max==0){
            gagnant = nouveau.getGagnant();
            //System.out.println("noirs "+ nouveau.getNbpnoirs());
            //System.out.println("blanc "+ nouveau.getNbpblancs());
            //System.out.println("gagnant " + gagnant);
            return gagnant;
        } else {
            return nouveau.jeuAleatoire(nouveau.autreCouleur(joueur),max-1);
        }
    }

    public int getGagnant(){
        if(nbpblancs>nbpnoirs){
            return 0;
        }
        if(nbpnoirs>nbpblancs){
            return 1;
        }
        return -1; //egalite
    }

    public boolean jeuTermine(){
        boolean res = true; int c;
        for(int i=0;i<7;i++){ //parcours toutes les cases
            for(int j=0;j<7;j++){
                c = this.getCase(i,j);
                if(c!= -1){
                    for(int k=0;k<=7;k++){ //toutes les directions
                            res = calculerSuccesseur(c,i,j,k).getEchec();
                            if(!res){
                                return false;
                            }
                    }
                }
            }
        }
        return true;
    }
}














 


