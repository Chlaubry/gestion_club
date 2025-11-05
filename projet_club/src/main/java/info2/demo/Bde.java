public class Bde {

    private float solde;
    private float budgetG;
    private float budgetC;

    private ArrayList<Personne> liste_club;

    public Bde(float s){
        solde = s;
    }

    public Bde(float s, float bC){}

    public float getSolde() {
        return solde;
    }

    public void setSolde(float solde) {
        this.solde = solde;
    }

    public ArrayList<Personne> getListe_club() {
        return liste_club;
    }

    public void setListe_club(ArrayList<Personne> liste_club) {
        this.liste_club = liste_club;
    }

    public float getBudgetG() {
        return budgetG;
    }

    public void setBudgetG(float budgetG) {
        this.budgetG = budgetG;
    }

    public float getBudgetC() {
        return budgetC;
    }

    public void setBudgetC(float budgetC) {
        this.budgetC = budgetC;
    }

    public void ajouter_club(Club c){

    }

    public void enlever_club(Club c){

    }

    public void destituerPresident(Club c){

    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Bde{" +
                "solde=" + solde +
                ", budgetG=" + budgetG +
                ", budgetC=" + budgetC +
                ", liste_club=" + liste_club +
                '}';
    }

    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        Bde bde = (Bde) object;
        return java.lang.Float.compare(solde, bde.solde) == 0 && java.lang.Float.compare(budgetG, bde.budgetG) == 0 && java.lang.Float.compare(budgetC, bde.budgetC) == 0 && java.util.Objects.equals(liste_club, bde.liste_club);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), solde, budgetG, budgetC, liste_club);
    }
}