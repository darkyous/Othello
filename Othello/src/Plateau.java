
public class Plateau {
    private final int taille=8;
    private int[][] plateau;
    private int nbpblancs; //nb pions blancs
    private int nbpnoirs; //nb pions noirs


    public Plateau(){
        this.plateau=new int[taille][taille];
        // -1 vide 0 blanc 1 noir
        for(int[] longueur:this.plateau){
            for(int largeur:longueur){
                largeur=-1;
            }
        }
        //Initialisation pièces de depart (etat initial)
        this.plateau[4][4]=0;
        this.plateau[5][5]=0;
        this.plateau[5][4]=1;
        this.plateau[4][5]=1;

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
        int i=0; int j =0;
        for(int[] longueur:this.plateau){
            System.out.print(i);
            for(int largeur:longueur){
                System.out.print(j);
                System.out.print(largeur);
                j++;
            }
            System.out.println("\n");
            i++;
        }
    }
}
