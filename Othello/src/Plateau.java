import java.util.ArrayList;
import java.util.List;

public class Plateau {
    private final int taille = 8;
    private int[][] plateau;
    private int nbpblancs; //nb pions blancs
    private int nbpnoirs; //nb pions noirs
    private boolean echec;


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

    public boolean etatEchec() {
        for (int i = 0; i < this.taille; i++) {
            for (int j = 0; j < this.taille; j++) {

            }
        }
        return false;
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
        if ((this.getCase(longueur + 1, largeur - 1) != autreCouleur(couleur) && (this.getCase(longueur + 2, largeur - 2) == -1))) {//haut droite
            return true;
        }
        return false;
    }

    public boolean sauterdroite(int longueur, int largeur, int couleur) {//droite
        if ((this.getCase(longueur + 1, largeur) != autreCouleur(couleur) && (this.getCase(longueur + 1, largeur) == -1))) {
            return true;
        }
        return false;
    }

    public boolean sauterbasdroite(int longueur, int largeur, int couleur) {//bas droite
        if ((this.getCase(longueur + 1, largeur + 1) != autreCouleur(couleur) && (this.getCase(longueur + 2, largeur + 2) == -1))) {
            return true;
        }
        return false;
    }

    public boolean sauterbas(int longueur, int largeur, int couleur) {//bas
        if ((this.getCase(longueur, largeur + 1) != autreCouleur(couleur) && (this.getCase(longueur, largeur + 2) == -1))) {
            return true;
        }
        return false;
    }

    public boolean sauterbasgauche(int longueur, int largeur, int couleur) {//bas gauche
        if ((this.getCase(longueur - 1, largeur + 1) != autreCouleur(couleur) && (this.getCase(longueur - 2, largeur + 2) == -1))) {
            return true;
        }
        return false;
    }

    public boolean sautergauche(int longueur, int largeur, int couleur) {
        if ((this.getCase(longueur - 1, largeur) != autreCouleur(couleur) && (this.getCase(longueur - 2, largeur) == -1))) {
            return true;
        }
        return false;
    }

    public boolean sauterhautgauche(int longueur, int largeur, int couleur) {
        if ((this.getCase(longueur - 1, largeur - 1) != autreCouleur(couleur) && (this.getCase(longueur - 2, largeur - 2) == -1))) {
            return true;
        }
        return false;
    }


    public boolean sauterhaut(int longueur, int largeur, int couleur) {
        if ((this.getCase(longueur, largeur - 1) != autreCouleur(couleur) && (this.getCase(longueur, largeur - 2) == -1))) {//haut
            return true;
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
        System.out.println("PLATO");
        int couleur = joueur.getCouleur();
        // on verifie que la case est vide
        if (this.getCase(ligne, colonne) != -1) {
            Plateau etatEchec = new Plateau(this);
            etatEchec.setEchec();
            System.out.println("echec1\n");
            return etatEchec;
        }

        // Vérifier si le coup est possible dans au moins une direc
        boolean coupValide = false;
        boolean continuer = true;
        int coup = -1; //Mouvement dans le sens des aiguilles d'une montre partant de 0

        if (sauterhaut(ligne, colonne, couleur) && continuer && this.getCase(ligne, colonne + 2) == couleur) {
            coupValide = true;
            coup = 0;
            continuer = false;

        } else if (sauterbas(ligne, colonne, couleur) && continuer && this.getCase(ligne + 2, colonne) == couleur) {
            coupValide = true;
            coup = 4;
            continuer = false;

        } else if (sauterdroite(ligne, colonne, couleur) && continuer && this.getCase(ligne - 2, colonne) == couleur) {
            coupValide = true;
            coup = 2;
            continuer = false;

        } else if (sautergauche(ligne, colonne, couleur) && continuer && this.getCase(ligne + 2, colonne) == couleur) {
            coupValide = true;
            coup = 6;
            continuer = false;

        } else if (sauterhautgauche(ligne, colonne, couleur) && continuer && this.getCase(ligne + 2, colonne + 2) == couleur) {
            coupValide = true;
            coup = 7;
            continuer = false;

        } else if (sauterhautdroite(ligne, colonne, couleur) && continuer && this.getCase(ligne - 2, colonne + 2) == couleur) {
            coupValide = true;
            coup = 1;
            continuer = false;

        } else if (sauterbasgauche(ligne, colonne, couleur) && continuer && this.getCase(ligne + 2, colonne - 2) == couleur) {
            coupValide = true;
            coup = 5;
            continuer = false;

        } else if (sauterbasdroite(ligne, colonne, couleur) && continuer && this.getCase(ligne - 2, colonne - 2) == couleur) {
            coupValide = true;
            coup = 3;
            continuer = false;

        }
        if (!coupValide) {
            Plateau etatEchec = new Plateau(this);
            System.out.println("echec2\n");
            etatEchec.setEchec();
            return etatEchec;

        }
        //Creer un nouveau plateau et poser le pion
        Plateau nouveau = new Plateau(this);
        nouveau.modifcase(ligne, colonne, couleur);

        switch (coup) { //Modification case mangee
            case 0:
                nouveau.modifcase(ligne, colonne + 1, couleur);
                nouveau.modifcase(ligne, colonne + 2, -1);
                break;
            case 1:
                nouveau.modifcase(ligne - 1, colonne + 1, couleur);
                nouveau.modifcase(ligne - 2, colonne + 2, -1);
                break;
            case 2:
                nouveau.modifcase(ligne - 1, colonne, couleur);
                nouveau.modifcase(ligne - 2, colonne, -1);
                break;
            case 3:
                nouveau.modifcase(ligne - 1, colonne - 1, couleur);
                nouveau.modifcase(ligne - 2, colonne - 2, -1);
                break;
            case 4:
                nouveau.modifcase(ligne, colonne - 1, couleur);
                nouveau.modifcase(ligne, colonne - 2, -1);
                break;
            case 5:
                nouveau.modifcase(ligne + 1, colonne - 1, couleur);
                nouveau.modifcase(ligne + 2, colonne - 2, -1);
                break;
            case 6:
                nouveau.modifcase(ligne + 1, colonne, couleur);
                nouveau.modifcase(ligne + 2, colonne, -1);
                break;
            case 7:
                nouveau.modifcase(ligne + 1, colonne + 1, couleur);
                nouveau.modifcase(ligne + 2, colonne + 2, -1);
                break;
        }
        System.out.println("COUP" + coup + "\n");
        return nouveau;


    }
    public ArrayList<Plateau> genererSuccesseurs(Joueurs joueur) {
        ArrayList<Plateau> sucesseurs = new ArrayList<>();
        for (int ligne = 0; ligne < this.taille; ligne++) {
            for (int colonne = 0; colonne < this.taille; colonne++) {
               if(this.getCase(ligne,colonne)== joueur.getCouleur()){
                   Plateau resultat = this.calculerSuccesseur(joueur, ligne, colonne);
                   resultat.afficherPlateau();
                   if (!resultat.echec) {
                       sucesseurs.add(resultat);

                   }
               }
            }
        }


        return sucesseurs;

    }
}





 


