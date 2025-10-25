package tcp;

import java.io.IOException;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class SocketTCPServidor {

    private int port;
    private ServerSocket serverSocket;

    public SocketTCPServidor(int port) throws IOException {
        this.port = port;
        this.serverSocket = new ServerSocket(port);
    }

    public void rebreMissatge() throws IOException {
        Socket cliSocket = serverSocket.accept();

        Scanner lector = new Scanner(cliSocket.getInputStream());
        String missatge = lector.nextLine();

        while (!missatge.equals("/")){
            System.out.printf("Client: %s \n",missatge);
            System.out.flush();
            missatge = lector.nextLine();
        }
        cliSocket.close();
    }

    public void enviarMissatge() throws IOException {
        Socket cliSocket = serverSocket.accept();

        Scanner reader = new Scanner(System.in);

        PrintStream writer = new PrintStream(cliSocket.getOutputStream());
        String missatge = reader.nextLine();
        while (!missatge.equals("/")){
            writer.println(missatge);
            writer.flush();
            missatge = reader.nextLine();
        }

    }
}
