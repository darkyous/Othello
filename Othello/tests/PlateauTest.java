import org.junit.jupiter.api.Test;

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
        assertTrue(plateau.genererSuccesseurs(j).size()>0);


    }
}