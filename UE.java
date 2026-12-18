
public class UE extends Service {
    private String code;
    private String intitule;
    private int credits;
    private String enseignantId;
    private Integer semestre;
    private String niveau;

    public UE(String code, String intitule, int credits) {
        this.code = code;
        this.intitule = intitule;
        this.credits = credits;
        this.enseignantId = "";
        this.semestre = null;
        this.niveau = "";
    }

    public String getCode() {
        return code;
    }

    public synchronized void modifier(String intitule, Integer credits) {
        if (intitule != null)
            this.intitule = intitule;
        if (credits != null)
            this.credits = credits;
    }

    public synchronized void rattacherEnseignant(String id) {
       
        try {
            String response = this.makeRequest("ENSEIGNANT", id);
            Boolean verified = true;

            if (verified) {
                this.enseignantId = id;
            } else {
                throw new Error("L'enseignant #" + id + " n'existe pas !");
            }
        } catch (Exception e) {
            System.out.println("Error occured while trying to get validity");
        }
    }

    public synchronized void rattacherSemestre(Integer semestre) {
        this.semestre = semestre;
    }

    public synchronized void rattacherNiveau(String niveau) {
        // fait appel au systeme de gestion de niveau pour verifier la veracite du
        // niveau
        Boolean verified = true;
        if (verified) {
            this.niveau = niveau;
        } else {
            throw new Error("ERREUR : Niveau invalid #" + niveau);
        }
    }

    public synchronized String toString() {
        return code + " | " + intitule + " | " + credits
                + " credits | Enseignant : " + enseignantId
                + " | Semestre : " + semestre
                + " | Niveau : " + niveau;
    }
}
