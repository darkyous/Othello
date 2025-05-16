import java.util.ArrayList;
import java.util.List;

public class Plateau {
    private final int taille = 8;
    private int[][] plateau;
    private int nbpblancs; //nb pions blancs
    private int nbpnoirs; //nb pions noirs
    private boolean echec;
    //private Joueurs joueurcourant;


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
        //this.joueurcourant = null;
    }


    public void setEchec() {
        this.echec = true;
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

    public boolean etatEchec(Joueurs joueurcourant) {
        Plateau succ =null;
        for (int i = 0; i < this.taille; i++) {
            for (int j = 0; j < this.taille; j++) {
                succ=calculerSuccesseur(joueurcourant, i,j);
                if(!succ.echec){
                    return false;
                }
            }
        }
        return true;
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
        if(largeur>=2 && largeur <this.taille && longueur >=0 && longueur<this.taille-2) {
            if ((this.getCase(longueur + 1, largeur - 1) == autreCouleur(couleur) && (this.getCase(longueur + 2, largeur - 2) == -1))) {//haut droite
                return true;
            }
        }
        return false;
    }

    public boolean sauterdroite(int longueur, int largeur, int couleur) {//droite
        //System.out.println("longeur 1 : " + (longueur + 1) + " largeur1 : " + largeur + " longueur2 : " + (longueur + 2) + " largeur2 : "+ largeur);
        if(largeur>=0 && largeur <this.taille && longueur >=0 && longueur<this.taille-2) {
            if ((this.getCase(longueur + 1, largeur) == autreCouleur(couleur) && (this.getCase(longueur + 2, largeur) == -1))) {
                return true;
            }
        }
        return false;
    }

    public boolean sauterbasdroite(int longueur, int largeur, int couleur) {//bas droite
        if(largeur>=0 && largeur <this.taille-2 && longueur >=0 && longueur<this.taille-2) {
            if ((this.getCase(longueur + 1, largeur + 1) == autreCouleur(couleur) && (this.getCase(longueur + 2, largeur + 2) == -1))) {
                return true;
            }
        }
        return false;
    }

    public boolean sauterbas(int longueur, int largeur, int couleur) {//bas
        if(largeur>=0 && largeur <this.taille-2 && longueur >=0 && longueur<this.taille) {
            if ((this.getCase(longueur, largeur + 1) == autreCouleur(couleur) && (this.getCase(longueur, largeur + 2) == -1))) {
                return true;
            }
        }
        //System.out.println("Case à cote(0) : "+ this.getCase(longueur, largeur + 1) + " Case plus loin(-1) : " + this.getCase(longueur, largeur + 2));
        return false;
    }

    public boolean sauterbasgauche(int longueur, int largeur, int couleur) {//bas gauche
        if(largeur>=0 && largeur <this.taille-2 && longueur >=2 && longueur<this.taille) {
            if ((this.getCase(longueur - 1, largeur + 1) == autreCouleur(couleur) && (this.getCase(longueur - 2, largeur + 2) == -1))) {
                return true;
            }
        }
        return false;
    }

    public boolean sautergauche(int longueur, int largeur, int couleur) {
        if(largeur>=0 && largeur <this.taille && longueur >=2 && longueur<this.taille) {
            if ((this.getCase(longueur - 1, largeur) == autreCouleur(couleur) && (this.getCase(longueur - 2, largeur) == -1))) {
                return true;
            }
        }
        return false;
    }

    public boolean sauterhautgauche(int longueur, int largeur, int couleur) {

        if(largeur>=2 && largeur <this.taille && longueur >=2 && longueur<this.taille) {
            if ((this.getCase(longueur - 1, largeur - 1) == autreCouleur(couleur) && (this.getCase(longueur - 2, largeur - 2) == -1))) {
                return true;
            }
        }
        return false;
    }


    public boolean sauterhaut(int longueur, int largeur, int couleur) {
        if(largeur>=2 && largeur <this.taille && longueur >=0 && longueur<this.taille) {
            if ((this.getCase(longueur, largeur - 1) == autreCouleur(couleur) && (this.getCase(longueur, largeur - 2) == -1))) {//haut
                return true;
            }
        }
        return false;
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

    public Plateau calculerSuccesseur(Joueurs joueur, int ligne, int colonne) {
        // il faut creer le getter couleur et le set de l'attribut echec
        //System.out.println("PLATO");
        int couleur = joueur.getCouleur();
        // on verifie que la case est vide
        if (this.getCase(ligne, colonne) != -1) {
            Plateau etatEchec = new Plateau(this);
            etatEchec.setEchec();
            System.out.println("echec1\n");
            return etatEchec;
        }
        System.out.println("Pas echec direct " + ligne + " " + colonne);
        // Vérifier si le coup est possible dans au moins une direc
        boolean coupValide = false;
        boolean continuer = true;
        int coup = -1; //Mouvement dans le sens des aiguilles d'une montre partant de 0
       // System.out.println("Case envoye :"+ligne +" " + colonne);
        if (sauterhaut(ligne, colonne, couleur) && continuer && this.taille>colonne+2 && this.getCase(ligne, colonne + 2) == couleur) {
            System.out.println(1 + "ligne,colonne : "+ ligne +" "+ colonne);
            coupValide = true;
            coup = 0;
            continuer = false;

        } else if (sauterbas(ligne, colonne, couleur) && continuer && this.taille>ligne+2 && this.getCase(ligne + 2, colonne) == couleur) {
            System.out.println(2 + "ligne,colonne : "+ ligne +" "+ colonne);
            coupValide = true;
            coup = 4;
            continuer = false;

        } else if (sauterdroite(ligne, colonne, couleur) && continuer && ligne-2>=0 && this.getCase(ligne - 2, colonne) == couleur) {
            System.out.println(3 + "ligne,colonne : "+ ligne +" "+ colonne);
            coupValide = true;
            coup = 2;
            continuer = false;

        } else if (sautergauche(ligne, colonne, couleur) && continuer && ligne+2<this.taille && this.getCase(ligne + 2, colonne) == couleur) {
            System.out.println(4 + "ligne,colonne : "+ ligne +" "+ colonne);
            coupValide = true;
            coup = 6;
            continuer = false;

        } else if (sauterhautgauche(ligne, colonne, couleur) && continuer && ligne+2<this.taille && colonne+2< this.taille && this.getCase(ligne + 2, colonne + 2) == couleur) {
            System.out.println(5 + "ligne,colonne : "+ ligne +" "+ colonne);
            coupValide = true;
            coup = 7;
            continuer = false;

        } else if (sauterhautdroite(ligne, colonne, couleur) && continuer && ligne-2>=0 && colonne+2< this.taille && this.getCase(ligne - 2, colonne + 2) == couleur) {
            System.out.println(6 + "ligne,colonne : "+ ligne +" "+ colonne);
            coupValide = true;
            coup = 1;
            continuer = false;

        } else if (sauterbasgauche(ligne, colonne, couleur) && continuer && ligne+2<this.taille && colonne-2>=0 && this.getCase(ligne + 2, colonne - 2) == couleur) {
            System.out.println(7 + "ligne,colonne : "+ ligne +" "+ colonne);
            coupValide = true;
            coup = 5;
            continuer = false;

        } else if (sauterbasdroite(ligne, colonne, couleur) && continuer && ligne-2>=0 && colonne-2>=0 && this.getCase(ligne - 2, colonne - 2) == couleur) {
            System.out.println(8 + "ligne,colonne : "+ ligne +" "+ colonne);
            coupValide = true;
            coup = 3;
            continuer = false;

        }
        if (!coupValide) {
            Plateau etatEchec = new Plateau(this);
            //System.out.println("echec2\n");
            etatEchec.setEchec();
            return etatEchec;

        }
        //Creer un nouveau plateau et poser le pion
        Plateau nouveau = new Plateau(this);
        nouveau.modifcase(ligne, colonne, couleur);

        switch (coup) { //Modification case mangee
            case 0:
                nouveau.modifcase(ligne, colonne - 1, couleur);
                nouveau.modifcase(ligne, colonne - 2, couleur);
                nouveau.modifcase(ligne,colonne,-1);
                break;
            case 1:
                nouveau.modifcase(ligne + 1, colonne - 1, couleur);
                nouveau.modifcase(ligne + 2, colonne - 2, -1);
                nouveau.modifcase(ligne,colonne,-1);
                break;
            case 2:
                nouveau.modifcase(ligne + 1, colonne, couleur);
                nouveau.modifcase(ligne + 2, colonne, -1);
                nouveau.modifcase(ligne,colonne,-1);
                break;
            case 3:
                nouveau.modifcase(ligne + 1, colonne + 1, couleur);
                nouveau.modifcase(ligne + 2, colonne + 2, -1);
                nouveau.modifcase(ligne,colonne,-1);
                break;
            case 4:
                nouveau.modifcase(ligne, colonne + 1, couleur);
                nouveau.modifcase(ligne, colonne + 2, -1);
                nouveau.modifcase(ligne,colonne,-1);
                break;
            case 5:
                nouveau.modifcase(ligne - 1, colonne + 1, couleur);
                nouveau.modifcase(ligne - 2, colonne + 2, -1);
                nouveau.modifcase(ligne,colonne,-1);
                break;
            case 6:
                nouveau.modifcase(ligne - 1, colonne, couleur);
                nouveau.modifcase(ligne - 2, colonne, -1);
                nouveau.modifcase(ligne,colonne,-1);
                break;
            case 7:
                nouveau.modifcase(ligne - 1, colonne - 1, couleur);
                nouveau.modifcase(ligne - 2, colonne - 2, -1);
                nouveau.modifcase(ligne,colonne,-1);
                break;
        }
        //System.out.println("COUP" + coup + "\n");
        return nouveau;


    }
    public ArrayList<Plateau> genererSuccesseurs(Joueurs joueur) {
        //this.joueurcourant = joueur;
        ArrayList<Plateau> sucesseurs = new ArrayList<>();
        Plateau resultat = this;
        for (int ligne = 0; ligne < this.taille; ligne++) {
            for (int colonne = 0; colonne < this.taille; colonne++) {
                //System.out.println("a");
               if(this.getCase(ligne,colonne)== joueur.getCouleur()){
                   //System.out.println("b");
                   for(int i=-2;i<=2;i=i+2){ //test des cases
                       for(int j=-2;j<=2;j=j+2){
                           if(ligne+i>0 && ligne+i<this.taille && colonne+j>0 && colonne+j<this.taille){
                               //System.out.println("c");
                               //System.out.println("Ligne : "+ (ligne+i) +" "+ ligne + " Colonne :" + (j+colonne) + " " + colonne);
                               resultat = this.calculerSuccesseur(joueur, ligne+i, colonne+j);
                               if (!resultat.etatEchec(joueur)) {
                                   //System.out.println("d");
                                   sucesseurs.add(resultat);
                               }
                               //this.joueurcourant = joueur;
                           }

                       }
                   }
                   resultat.afficherPlateau();

               }
            }
        }
        return sucesseurs;

    }
}





 


