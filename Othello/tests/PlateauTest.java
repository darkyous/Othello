import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;


public class PlateauTest {

    @org.junit.jupiter.api.Test
     void afficherPlateau() { //aa
        Plateau plateau = new Plateau();
        plateau.afficherPlateau();
    }

    @Test
    void calculerSuccesseur(){
        Plateau plateau = new Plateau();
        Joueurs j = new Joueurs("Test",1);
        plateau.afficherPlateau();
        Plateau succ = plateau.calculerSuccesseur(j,4,3,0);
        //succ.modifcase(5,7,1);
        succ.afficherPlateau();

        assertFalse(succ.getEchec()); //peut sauter en haut
        Joueurs j2 = new Joueurs("Test",0);
        succ = plateau.calculerSuccesseur(j2,3,3,0);
        succ.afficherPlateau();
        assertTrue(succ.getEchec()); //peut pas sauter en haut

        plateau.modifcase(2,1,1);
        plateau.modifcase(1,1,0);
        plateau.afficherPlateau();
        assertTrue(plateau.sauterhaut(1,1,1));

    }
    @Test
    void generersuccesseurTest(){
        Plateau plateau = new Plateau();
        Joueurs j=new Joueurs("Test",1);
        ArrayList<Plateau> succ = plateau.genererSuccesseurs(j);
        System.out.println("Taille succ : "+succ.size());
        assertTrue(succ.size()>0);
        System.out.println("");
        for(Plateau p:succ){
            p.afficherPlateau();
            System.out.println("");
            System.out.println("");
        }

    }

    @Test
    void minimax(){
        Plateau plateau = new Plateau();
        Joueurs j = new Joueurs("Test",1);
        plateau.afficherPlateau();
        Plateau res = j.minimax(plateau,5);
        res.afficherPlateau();
        plateau.modifcase(3,2,0);
        plateau.modifcase(3,1,0);
        plateau.setpiontcouleur(0,plateau.getNbpblancs()+2);
        plateau.afficherPlateau();
        res = j.minimax(plateau,0);
        res.afficherPlateau();
    }

    @Test
    void coupPossible(){
        Plateau plateau = new Plateau();
        plateau.coupsPossibles(3,4,1);
    }

    @Test
    void testJeuALeatoire(){
        Plateau plateau = new Plateau();
        System.out.println(plateau.jeuAleatoire(1,100));
    }
}