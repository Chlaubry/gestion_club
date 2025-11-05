
public class Club {

    private String nomC;
    private String categorie;
    private float budget_affecte;
    private Personne president;
    private ArrayList<Personne> liste_membre;

    public Club (Personne p){
        president = p;
    }

    public Club(Personne p,float nC){}

    public Club(Personne p, float nc, float ba){}

    public void changerPresident(Personne p){}

    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        Club club = (Club) object;
        return java.lang.Float.compare(budget_affecte, club.budget_affecte) == 0 && java.util.Objects.equals(nomC, club.nomC) && java.util.Objects.equals(categorie, club.categorie) && java.util.Objects.equals(president, club.president) && java.util.Objects.equals(liste_membre, club.liste_membre);
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Club{" +
                "nomC='" + nomC + '\'' +
                ", categorie='" + categorie + '\'' +
                ", budget_affecte=" + budget_affecte +
                ", president=" + president +
                ", liste_membre=" + liste_membre +
                '}';
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), nomC, categorie, budget_affecte, president, liste_membre);
    }

    public String getNomC() {
        return nomC;
    }

    public void setNomC(String nomC) {
        this.nomC = nomC;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public float getBudget_affecte() {
        return budget_affecte;
    }

    public void setBudget_affecte(float budget_affecte) {
        this.budget_affecte = budget_affecte;
    }

    public Personne getPresident() {
        return president;
    }

    public void setPresident(Personne president) {
        this.president = president;
    }

    public ArrayList<Personne> getListe_membre() {
        return liste_membre;
    }

    public void setListe_membre(ArrayList<Personne> liste_membre) {
        this.liste_membre = liste_membre;
    }
}
