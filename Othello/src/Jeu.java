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
