
import java.io.*;
import java.lang.reflect.Method;
import java.net.*;
import java.util.Scanner;

public class ClientUE {
    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("127.0.0.1", 5003);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));

        PrintWriter out = new PrintWriter(
            new BufferedWriter(
                new OutputStreamWriter(socket.getOutputStream())),
            true);

        Scanner clavier = new Scanner(System.in);

        try {
            System.out.println("********************************");
            System.out.println("\tGESTION DES UE");
            System.out.println("********************************");
            String fin;
            
                //on recupère le nombre de méthodes
                String count = in.readLine();
                int taille = Integer.parseInt(count);
                String methodes[] = new String[taille];
            
                //on recupère les methodes
                for(int i =0; i<taille; i++)
                    methodes[i] = in.readLine();
            do{
                //on affiche les méthodes
                int i =0;
                for(String opt : methodes)
                    IO.println(++i +" "+opt);

                System.out.println("\nTapez FIN pour quitter");


                System.out.print("\nRequete : ");
                String requete = clavier.nextLine();
                fin = requete;
                out.println(requete);

                if (requete.equals("FIN"))
                    break;

                String resultat = in.readLine();
                System.out.println("\n\nResultat Serveur : " + resultat);
            }while(!fin.equals("FIN"));

        } finally {
            socket.close();
            clavier.close();
        }
    }
}
