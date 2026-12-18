
import java.io.*;
import java.net.*;

public class ServeurUE {
    public static final int PORT = 5003;

    public static void main(String[] args) throws IOException {
        ServerSocket serveur = new ServerSocket(PORT);
        GestionUE gestion = new GestionUE();

        System.out.println("Serveur UE demarre sur le port " + PORT);

        try {
            while (true) {
                Socket socket = serveur.accept();

                System.out.println("Client connecte : " + socket);

                new ServirClientUE(socket, gestion);
            }
        } finally {
            serveur.close();
        }
    }
}
