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
        Plateau succ = plateau.calculerSuccesseur(j,3,2);
        succ.afficherPlateau();
        assertFalse(succ.etatEchec(j));
        Joueurs j2 = new Joueurs("Test",0);
        plateau = succ.calculerSuccesseur(j2,2,2);

        plateau.afficherPlateau();
        assertFalse(plateau.etatEchec(j2));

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