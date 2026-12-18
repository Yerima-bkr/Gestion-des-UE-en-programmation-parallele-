
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientUE {
    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("172.31.195.202", 5003);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));

        PrintWriter out = new PrintWriter(
            new BufferedWriter(
                new OutputStreamWriter(socket.getOutputStream())),
            true);

        Scanner clavier = new Scanner(System.in);

        try {
            System.out.println("GESTION DES UE");
            System.out.println("Tapez FIN pour quitter");

            while (true) {
                System.out.print("\n\nRequete : ");
                String requete = clavier.nextLine();

                out.println(requete);

                if (requete.equals("FIN"))
                    break;

                String resultat = in.readLine();
                System.out.println("\n\nResultat Serveur : " + resultat);
            }

        } finally {
            socket.close();
            clavier.close();
        }
    }
}
