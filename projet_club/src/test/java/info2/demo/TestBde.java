
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AeeTest {

    private Bde Aee;
    private Club C1;
    private Personne P1;

    @BeforeEach
    void setUp() {
        AEE = new Aee(10000, 700);
        C1 = new Club(P1,80);
        P1 = new Personne("Aubry", "Chloé", "Lannion");
    }
    @Test
    void testConstructeur(){
        // Le budget affecté aux club ne peut être supérieur au solde du Bde
        assertThrows(IllegalArgumentException.class, () ->  {Bde asso = new Aee(1000,2000);});

        // Le budget affecté aux club ne peut pas être négatif
        assertThrows(IllegalArgumentException.class, () ->  {Bde asso = new Aee(1000,-20);});

        // Le solde du BDE ne peut pas être négatif
        assertThrows(IllegalArgumentException.class, () ->  {Bde asso = new Aee(-1000,20);});}

        // Le budget général de l'AEE doit être égale à la différence du solde du BDE et du budget club
        assertEquals(10000-700, AEE.getBudgetG());
    }
    @Test
    void testdestituerPresident(){
        AEE.ajouter(C1);
        AEE.destituer(C1);
        liste_club=AEE.getListe_club();

        // Le président du club C1 a été destitué donc le club C1 n'existe plus dans la liste des clubs
        assertFalse(liste_club.contains(C1));
}
    @Test
    void testdestituerPresident(){
        AEE.ajouter(C1);
        AEE.destituer(C1);
        float budget_clubC1= C1.getBudget_affecte();
        float ancien_budget_general= AEE.getBudgetC();
        liste_club=AEE.getListe_club();

        // Suite à la fermeture du club le budget général du BDE récupère le pognon
        assertEquals(ancien_budget_general+budget_clubC1, AEE.getBudgetG());

        // Le président du club C1 a été destitué donc le club C1 n'existe plus dans la liste des clubs
        assertFalse(liste_club.contains(C1));

    }
    @Test
    void testajouterClub(){
        AEE.ajouter(C1);
        // Vérifier que le club a été ajouter à la liste
        assertTrue(liste_club.contains(C1));
    }