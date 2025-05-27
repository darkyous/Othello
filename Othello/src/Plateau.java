import java.util.ArrayList;
import java.util.List;

public class Plateau {
    private final int taille = 8;
    private int[][] plateau;
    private int nbpblancs; //nb pions blancs
    private int nbpnoirs; //nb pions noirs
    private boolean echec;
    private Joueurs joueurcourant;


    public Plateau() {
        this.plateau = new int[taille][taille];
        // -1 vide 0 blanc 1 noir
        for (int i = 0; i < this.taille; i++) {
            for (int j = 0; j < this.taille; j++) {
                this.modifcase(i, j, -1);
            }
        }
        //Initialisation pièces de depart (etat initial)
        this.plateau[3][3] = 0;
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

    public void modifcase(int longueur, int largeur, int v) {
        this.plateau[longueur][largeur] = v;
    }

    public int getCase(int longueur, int largeur) {
        return this.plateau[longueur][largeur];
    }

    public void afficherPlateau() {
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
    }


    public int autreCouleur(int couleur) {
        if (couleur == 0) {
            return 1;
        } else if (couleur == 1) {
            return 0;
        } else {
            return -1;
        }
    }

    public boolean sauterhautdroite(int longueur, int largeur, int couleur) {

        int cases =  this.getCase(longueur, largeur);
        if(longueur>7 || largeur >7 || largeur<0 || longueur<0 ||cases==couleur){
            return false;
        }
        if(cases==-1){
            return true;
        } else {
            return sauterhautdroite(longueur-1,largeur+1,couleur);
        }
    }

    public boolean sauterdroite(int longueur, int largeur, int couleur) {//droite

        int cases =  this.getCase(longueur, largeur);
        if(longueur>7 || largeur >7 || largeur<0 || longueur<0 ||cases==couleur){
            return false;
        }
        if(cases==-1){
            return true;
        } else {
            return sauterdroite(longueur,largeur+1,couleur);
        }
    }

    public boolean sauterbasdroite(int longueur, int largeur, int couleur) {//bas droite

        int cases =  this.getCase(longueur, largeur);
        if(longueur>7 || largeur >7 || largeur<0 || longueur<0 ||cases==couleur){
            return false;
        }
        if(cases==-1){
            return true;
        } else {
            return sauterbasdroite(longueur+1,largeur+1,couleur);
        }
    }

    public boolean sauterbas(int longueur, int largeur, int couleur) {//bas

        int cases =  this.getCase(longueur, largeur);
        if(longueur>7 || largeur >7 || largeur<0 || longueur<0 ||cases==couleur){
            return false;
        }
        if(cases==-1){
            return true;
        } else {
            return sauterbas(longueur+1,largeur,couleur);
        }
    }

    public boolean sauterbasgauche(int longueur, int largeur, int couleur) {//bas gauche

        int cases =  this.getCase(longueur, largeur);
        if(longueur>7 || largeur >7 || largeur<0 || longueur<0 ||cases==couleur){
            return false;
        }
        if(cases==-1){
            return true;
        } else {
            return sauterbasgauche(longueur+1,largeur-1,couleur);
        }
    }

    public boolean sautergauche(int longueur, int largeur, int couleur) {
        int cases =  this.getCase(longueur, largeur);
        if(longueur>7 || largeur >7 || largeur<0 || longueur<0 ||cases==couleur){
            return false;
        }
        if(cases==-1){
            return true;
        } else {
            return sautergauche(longueur,largeur-1,couleur);
        }
    }

    public boolean sauterhautgauche(int longueur, int largeur, int couleur) {
        int cases =  this.getCase(longueur, largeur);
        if(longueur>7 || largeur >7 || largeur<0 || longueur<0 ||cases==couleur){
            return false;
        }
        if(cases==-1){
            return true;
        } else {
            return sauterhautgauche(longueur-1,largeur-1,couleur);
        }
    }


    public boolean sauterhaut(int longueur, int largeur, int couleur) {
        System.out.println("sauter haut");
        int cases =  this.getCase(longueur, largeur);
        System.out.println(1);
        if(longueur>7 || largeur >7 || largeur<0 || longueur<0 ||cases==couleur){
            System.out.println(2);
            return false;
        }
        if(cases==-1){
            System.out.println(3);
            return true;
        } else {
            System.out.println(4);
            return sauterhaut(longueur-1,largeur,couleur);
        }
    }


// etape 3:
//un constructeur de copie pour dupliquer un etat existant et pas réinitialiser

    public Plateau(Plateau autre) {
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

    public void setnbblanc(int i){
        this.nbpblancs = i;
    }

    public void setnbboirs(int i){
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

    public int getGagnant(){
        if(this.getNbpnoirs()>this.getNbpblancs()){
            return 1;
        } else if(this.getNbpnoirs()<this.getNbpblancs()){
            return 0;
        } else {
            return -1;
        }
    }

    public int eval0(Plateau plateau, int couleur) {
        int score = 0;
        int nbNoirs = plateau.getNbpnoirs();
        int nbBlancs = plateau.getNbpblancs();

        if (couleur == 1) {
            score = nbNoirs - nbBlancs;
        } else {
            score = nbBlancs - nbNoirs; //difference de score
        }
        return score;
    }


    public Plateau calculerSuccesseur(Joueurs joueur, int ligne, int colonne, int coup) { //coup sens horaire
        System.out.println("cOUP "+coup);
        this.joueurcourant=joueur;
        Plateau nouveau = new Plateau(this);
        nouveau.setEchec(true);
        int couleur = joueur.getCouleur();
        switch (coup) { //Modification case mangee
            case 0:
                if(sauterhaut(ligne-1,colonne,couleur)  && getCase(ligne-1,colonne)==autreCouleur(couleur)) {
                    nouveau.modifcase(ligne - 1, colonne, couleur);
                    nouveau.modifcase(ligne - 2, colonne, couleur);
                    nouveau.modifcase(ligne,colonne,-1);
                    nouveau.setEchec(false);
                    nouveau.setpiontcouleur(joueur.getCouleur(), nouveau.getnbpcouleur(joueur.getCouleur())+1);
                    nouveau.setpiontcouleur(autreCouleur(joueur.getCouleur()), nouveau.getnbpcouleur(autreCouleur(joueur.getCouleur())-1));
                    System.out.println("Cas :"+ coup);
                }
                break;
            case 1:
                if(sauterhautdroite(ligne-1,colonne+1,couleur) && getCase(ligne-1,colonne+1)==autreCouleur(couleur)) {
                    nouveau.modifcase(ligne - 1, colonne  +  1, couleur);
                    nouveau.modifcase(ligne - 2, colonne  +  2, couleur);
                    nouveau.modifcase(ligne,colonne,-1);
                    nouveau.setEchec(false);
                    nouveau.setpiontcouleur(joueur.getCouleur(), nouveau.getnbpcouleur(joueur.getCouleur())+1);
                    nouveau.setpiontcouleur(autreCouleur(joueur.getCouleur()), nouveau.getnbpcouleur(autreCouleur(joueur.getCouleur())-1));
                    System.out.println("Cas :"+ coup);
                }
                break;
            case 2:
                if (sauterdroite(ligne,colonne+1,couleur) && getCase(ligne,colonne+1)==autreCouleur(couleur)){
                nouveau.modifcase(ligne, colonne + 1, couleur);
                nouveau.modifcase(ligne, colonne + 2, couleur);
                nouveau.modifcase(ligne,colonne,-1);
                nouveau.setEchec(false);
                nouveau.setpiontcouleur(joueur.getCouleur(), nouveau.getnbpcouleur(joueur.getCouleur())+1);
                nouveau.setpiontcouleur(autreCouleur(joueur.getCouleur()), nouveau.getnbpcouleur(autreCouleur(joueur.getCouleur())-1));
                    System.out.println("Cas :"+ coup);
                }

                break;
            case 3:
                if(sauterbasdroite(ligne+1,colonne+1,couleur) && getCase(ligne+1,colonne+1)==autreCouleur(couleur)){
                    nouveau.modifcase(ligne + 1, colonne + 1, couleur);
                    nouveau.modifcase(ligne + 2, colonne + 2, couleur);
                    nouveau.modifcase(ligne,colonne,-1);
                    nouveau.setEchec(false);
                    nouveau.setpiontcouleur(joueur.getCouleur(), nouveau.getnbpcouleur(joueur.getCouleur())+1);
                    nouveau.setpiontcouleur(autreCouleur(joueur.getCouleur()), nouveau.getnbpcouleur(autreCouleur(joueur.getCouleur())-1));
                    System.out.println("Cas :"+ coup);
                }
                break;
            case 4:
                if(sauterbas(ligne+1,colonne,couleur) && getCase(ligne+1,colonne)==autreCouleur(couleur)){
                    System.out.println(ligne + "," + colonne);
                    nouveau.modifcase(ligne + 1, colonne, couleur);
                    nouveau.modifcase(ligne + 2, colonne, couleur);
                    nouveau.modifcase(ligne,colonne,-1);
                    nouveau.setEchec(false);
                    nouveau.setpiontcouleur(joueur.getCouleur(), nouveau.getnbpcouleur(joueur.getCouleur())+1);
                    nouveau.setpiontcouleur(autreCouleur(joueur.getCouleur()), nouveau.getnbpcouleur(autreCouleur(joueur.getCouleur())-1));
                    System.out.println("Cas :"+ coup);
                }
                break;
            case 5:
                if(sauterbasgauche(ligne+1,colonne-1,couleur) && getCase(ligne+1,colonne-1)==autreCouleur(couleur)){
                    nouveau.modifcase(ligne  +  1, colonne - 1, couleur);
                    nouveau.modifcase(ligne  +  2, colonne - 2, couleur);
                    nouveau.modifcase(ligne,colonne,-1);
                    nouveau.setEchec(false);
                    nouveau.setpiontcouleur(joueur.getCouleur(), nouveau.getnbpcouleur(joueur.getCouleur())+1);
                    nouveau.setpiontcouleur(autreCouleur(joueur.getCouleur()), nouveau.getnbpcouleur(autreCouleur(joueur.getCouleur())-1));
                    System.out.println("Cas :"+ coup);
                }
                break;
            case 6:
                if(sautergauche(ligne,colonne-1,couleur) && getCase(ligne,colonne-1)==autreCouleur(couleur)){
                    nouveau.modifcase(ligne, colonne - 1, couleur);
                    nouveau.modifcase(ligne, colonne - 2, couleur);
                    nouveau.modifcase(ligne,colonne,-1);
                    nouveau.setEchec(false);
                    nouveau.setpiontcouleur(joueur.getCouleur(), nouveau.getnbpcouleur(joueur.getCouleur())+1);
                    nouveau.setpiontcouleur(autreCouleur(joueur.getCouleur()), nouveau.getnbpcouleur(autreCouleur(joueur.getCouleur())-1));
                    System.out.println("Cas :"+ coup);
                }
                break;
            case 7:
                if(sauterhautgauche(ligne-1,colonne-1,couleur) && getCase(ligne-1,colonne-1)==autreCouleur(couleur)){
                    nouveau.modifcase(ligne  -  1, colonne  -  1, couleur);
                    nouveau.modifcase(ligne  -  2, colonne  -  2, couleur);
                    nouveau.modifcase(ligne,colonne,-1);
                    nouveau.setEchec(false);
                    nouveau.setpiontcouleur(joueur.getCouleur(), nouveau.getnbpcouleur(joueur.getCouleur())+1);
                    nouveau.setpiontcouleur(autreCouleur(joueur.getCouleur()), nouveau.getnbpcouleur(autreCouleur(joueur.getCouleur())-1));
                    System.out.println("Cas :"+ coup);
                }
                break;
            case 8:
                System.out.println("passer");
                nouveau.setEchec(false);

        }
        //System.out.println("COUP" + coup + "\n");
        return nouveau;

    }
    public ArrayList<Plateau> genererSuccesseurs(Joueurs joueur) {
        //this.joueurcourant = joueur;
        ArrayList<Plateau> successeurs = new ArrayList<>();
        Plateau resultat = this;
        Plateau tmp;
        for (int ligne = 0; ligne < this.taille; ligne++) {
            for (int colonne = 0; colonne < this.taille; colonne++) {
                //System.out.println("a");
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

    public Joueurs getJoueurcourant(){
        return this.joueurcourant;
    }
}

/*
* HEURISTIQUES:
*
*_différence entre couleurs de pions
* _difference pions - pions isoles
* _difference pions avec les 4 coins qui comptent plus
* _
*
* */











 


