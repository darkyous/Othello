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
        Plateau succ = plateau.calculerSuccesseur(new Joueurs("Test",1),3,2);
        succ.afficherPlateau();
        assertFalse(succ.etatEchec());
        plateau = succ.calculerSuccesseur(new Joueurs("Test",0),2,2);
        plateau.afficherPlateau();
        assertFalse(plateau.etatEchec());

    }
    @Test
    void suuTest(){
        Plateau plateau = new Plateau();
        Joueurs j=new Joueurs("Test",1);
        assertTrue(plateau.genererSuccesseurs(j).size()>0);


    }
}