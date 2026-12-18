import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

public class Service {

    private Integer PORT = 5003;

    public String makeRequest(String microService, String payload) throws IOException {
        String service;
        switch (microService) {
            case "ENSEIGNANT":
                //uri = serviceEnseignant;
                service="Gestion des enseignants";
                break;
            case "CLASSE":
                service="Gestion des classes";
                //uri = serviceClasse;
                break;
            case "SEMESTRE":
                //uri = serviceSemestre;
                service="Gestion des semestres";
                break;

            default:
                return "";
        }
        
        Socket socket = new Socket(service, PORT);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);

        String resultat;
        try {
            out.println(payload);
            resultat = in.readLine();
        } catch (Exception e) {
            resultat = e.getMessage();
        } finally {
            socket.close();
            resultat = "";
        }

        return resultat;
    }

}
