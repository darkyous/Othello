import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JoueursTest {

    @Test
    void tmpsestime(){
        Plateau plateau = new Plateau();
        Joueurs j = new Joueurs("test",1);
        System.out.println(1);
        j.mesurerTempsCalculAlphaBeta(1,plateau);
        System.out.println(2);
        j.mesurerTempsCalculAlphaBeta(2,plateau);
        System.out.println(3);
        j.mesurerTempsCalculAlphaBeta(3,plateau);
        System.out.println(4);
        j.mesurerTempsCalculAlphaBeta(4,plateau);
        System.out.println(10);
        j.mesurerTempsCalculAlphaBeta(10,plateau);

        /* Pas alpha beta (normal) : 1
        Temps de calcul pour la profondeur 1 avec elagage alpha-bêta : 600002 nanosecondes.
            2
        Temps de calcul pour la profondeur 2 avec elagage alpha-bêta : 920403 nanosecondes.
            3
        Temps de calcul pour la profondeur 3 avec elagage alpha-bêta : 1378905 nanosecondes.
            4
        Temps de calcul pour la profondeur 4 avec elagage alpha-bêta : 1552306 nanosecondes.
            10
        Temps de calcul pour la profondeur 10 avec elagage alpha-bêta : 1823503 nanosecondes.
        */

        /* ALpha beta :
        *   1
Temps de calcul pour la profondeur 1 avec elagage alpha-bêta : 2487607 nanosecondes.
2
Temps de calcul pour la profondeur 2 avec elagage alpha-bêta : 827802 nanosecondes.
3
Temps de calcul pour la profondeur 3 avec elagage alpha-bêta : 1078203 nanosecondes.
4
Temps de calcul pour la profondeur 4 avec elagage alpha-bêta : 2719007 nanosecondes.
10
Temps de calcul pour la profondeur 10 avec elagage alpha-bêta : 737302 nanosecondes.

        * */
    }
}