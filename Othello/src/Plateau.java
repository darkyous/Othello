
public class Plateau {
    private final int taille=8;
    private int[][] plateau;
    private int nbpblancs; //nb pions blancs
    private int nbpnoirs; //nb pions noirs
    private boolean echec;


    public Plateau(){
        this.plateau=new int[taille][taille];
        // -1 vide 0 blanc 1 noir
        for(int i=0;i<this.taille;i++){
            for(int j=0;j<this.taille;j++){
                this.modifcase(i,j,-1);
            }
        }
        //Initialisation pièces de depart (etat initial)
        this.plateau[3][3]=0;
        this.plateau[4][4]=0;
        this.plateau[4][3]=1;
        this.plateau[3][4]=1;

        this.nbpblancs=2;
        this.nbpnoirs=2;
        this.echec=false;
    }

    public void modifcase(int longueur, int largeur, int v){
        this.plateau[longueur][largeur]=v;
    }

    public int getCase(int longueur, int largeur){
        return this.plateau[longueur][largeur];
    }

    public void afficherPlateau(){
        System.out.print("   ");
        for(int k=0;k<this.taille;k++){
            System.out.print(k+"  ");
        }
        System.out.println("");
        for(int i=0;i<this.taille;i++){
            System.out.print(i+" ");
            for(int j=0;j<this.taille;j++){
                if(this.getCase(i,j)==-1){
                    System.out.print(" . ");
                } else if (this.getCase(i,j)==0){
                    System.out.print(" B ");
                } else {
                    System.out.print(" N ");
                }
            }
            System.out.print("\n");
        }
    }

    public boolean etatEchec(){
        for(int i=0;i<this.taille;i++){
            for(int j=0;j<this.taille;j++){

            }
        }
        return false;
    }

    public int autreCouleur(int couleur){
        if(couleur==0){
            return 1;
        } else if(couleur==1){
            return 0;
        } else {
            return -1;
        }
    }

    public boolean sauterhautdroite(int longueur, int largeur, int couleur){if((this.getCase(longueur+1,largeur-1)!=autreCouleur(couleur) && (this.getCase(longueur+2,largeur-2)==-1))) {//haut droite
        return true;
    }
    return false;}

    public boolean sauterdroite(int longueur, int largeur, int couleur){//droite
        if((this.getCase(longueur+1,largeur)!=autreCouleur(couleur) && (this.getCase(longueur+1,largeur)==-1))) {
            return true;
        }
        return false;}

    public boolean sauterbasdroite(int longueur, int largeur, int couleur){//bas droite
        if((this.getCase(longueur+1,largeur+1)!=autreCouleur(couleur) && (this.getCase(longueur+2,largeur+2)==-1))) {
            return true;
        }
        return false;}

    public boolean sauterbas(int longueur, int largeur, int couleur){//bas
        if((this.getCase(longueur,largeur+1)!=autreCouleur(couleur) && (this.getCase(longueur,largeur+2)==-1))) {
            return true;
        }
        return false;}

    public boolean sauterbasgauche(int longueur, int largeur, int couleur) {//bas gauche
        if ((this.getCase(longueur - 1, largeur + 1) != autreCouleur(couleur) && (this.getCase(longueur - 2, largeur + 2) == -1))) {
            return true;
        }
        return false;
    }
    public boolean sautergauche(int longueur, int largeur, int couleur){if((this.getCase(longueur-1,largeur)!=autreCouleur(couleur) && (this.getCase(longueur-2,largeur)==-1))) {
            return true;
        }
        return false;}

    public boolean sauterhautgauche(int longueur, int largeur, int couleur){
            if((this.getCase(longueur-1,largeur-1)!=autreCouleur(couleur) && (this.getCase(longueur-2,largeur-2)==-1))) {
                return true;
            }
        return false;}


    public boolean sauterhaut(int longueur, int largeur, int couleur){
        if((this.getCase(longueur,largeur-1)!=autreCouleur(couleur) && (this.getCase(longueur,largeur-2)==-1))) {//haut
            return true;
        }
        return false;
    }
}
