
import java.io.*;
import java.net.*;

public class ServirClientUE extends Thread {
    private Socket socket;
    private GestionUE gestion;

    public ServirClientUE(Socket socket, GestionUE gestion) {
        this.socket = socket;
        this.gestion = gestion;
        start();
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    new BufferedWriter(
                            new OutputStreamWriter(socket.getOutputStream())),
                    true);

            String requete;

            while ((requete = in.readLine()) != null) {
                if (requete.equals("FIN"))
                    break;
                System.out.println("\n\nREQUETE ENTRANTE:" + requete);
                String resultat = traiterRequete(requete);
                out.println(resultat);
            }

        } catch (IOException e) {
            System.err.println("Erreur client : " + e.getMessage());

        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("Erreur fermeture socket");
            }
        }
    }

    private String traiterRequete(String requete) {
        if (requete=="") {
            return  "ERREUR: Precisez une commande";
        }
        try {
            String[] p = requete.split(";", -1);
            p[0] = p[0].toUpperCase();
            switch (p[0]) {
                case "CREER":
                    if (p.length != 4)
                        return "ERREUR : CREER;code;nom;credits";
                    return gestion.creer(p[1], p[2],
                            Integer.parseInt(p[3]));

                case "MODIFIER":
                    if (p.length != 4)
                        return "ERREUR : MODIFIER;code;nom;credits";
                    return gestion.modifier(p[1], p[2],
                            Integer.parseInt(p[3]));

                case "ENSEIGNANT":
                    if (p.length != 3)
                        return "ERREUR : ENSEIGNANT;code;id";
                    return gestion.rattacherEnseignant(p[1], p[2]);

                case "SEMESTRE":
                    if (p.length != 3)
                        return "ERREUR : SEMESTRE;code;semestre";
                    return gestion.rattacherSemestre(p[1], Integer.parseInt(p[2]));

                case "NIVEAU":
                    if (p.length != 3)
                        return "ERREUR : NIVEAU;code;niveau";
                    return gestion.rattacherNiveau(p[1], p[2]);

                case "LISTER":
                    return gestion.lister();

                default:
                    return "ERREUR : Methode inconnue";
            }

        } catch (NumberFormatException e) {
            return "ERREUR : Credits invalides";
        }
    }
}
