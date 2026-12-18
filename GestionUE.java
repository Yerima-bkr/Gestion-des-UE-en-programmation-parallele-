
import java.util.*;

public class GestionUE {
    private Map<String, UE> ues = new HashMap<>();

    public synchronized String creer(String code, String nom, int credits) {
        if (ues.containsKey(code))
            return "ERREUR : UE deja existante";

        UE ue = new UE(code, nom, credits);
        ues.put(code, ue);

        return "SUCCESS : UE creee";
    }

    public synchronized String modifier(String code, String nom, Integer credits) {
        UE ue = ues.get(code);

        if (ue == null)
            return "ERREUR : UE introuvable";
        if (credits <= 0 || credits > 9)
            return "ERREUR : Nombre de credit invalide";
        ue.modifier(nom, credits);
        return "SUCCESS : UE modifiee";
    }

    public synchronized String rattacherEnseignant(String code, String id) {
        UE ue = ues.get(code);

        if (ue == null)
            return "ERREUR : UE introuvable";

        try {
            ue.rattacherEnseignant(id);
            return "SUCCESS : Enseignant rattache";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public synchronized String rattacherSemestre(String code, Integer semestre) {
        UE ue = ues.get(code);

        if (ue == null)
            return "ERREUR : UE introuvable";

        if (semestre < 0 || semestre > 10)
            return "ERREUR : Semestre Invalide !";

        ue.rattacherSemestre(semestre);

        System.out.println(ue);
        return "SUCCESS : Semestre rattache";
    }

    public synchronized String rattacherNiveau(String code, String niveau) {
        UE ue = ues.get(code);

        if (ue == null)
            return "ERREUR : UE introuvable";

        try {
            ue.rattacherNiveau(niveau);
            return "SUCCESS : Niveau rattache";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public synchronized String lister() {
        if (ues.isEmpty())
            return "Aucune UE";

        String resultat = "";

        for (UE ue : ues.values()) {
            resultat += ue.toString() + "\n";
        }

        return resultat;
    }
}
