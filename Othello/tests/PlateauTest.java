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
}