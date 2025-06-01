import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JeuTest {

    @Test
    void comparaisonEVal(){
        Jeu j = new Jeu(2);
        Plateau p = new Plateau();
        //j.comparerEvals(Evaluations.eval0(p,1),Evaluations.eval1(p,0),3);
        j.comparerEvals(Evaluations::eval0,Evaluations::eval1,3);
        j.meilleureEval(Evaluations::eval0,Evaluations::eval1);

    }


}