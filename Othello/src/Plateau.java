
public class Plateau {
    private final int taille=8;
    private int[][] plateau;
    private int nbpblancs; //nb pions blancs
    private int nbpnoirs; //nb pions noirs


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
}
