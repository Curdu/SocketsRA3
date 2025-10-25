package tcp;

import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class SocketTCPClient {

    private InetAddress ip;
    private int port;
    private Socket clientSocket;

    public SocketTCPClient(String ip, int port) throws IOException {
        this.ip = InetAddress.getByName(ip);
        this.port = port;
        this.clientSocket = new Socket(this.ip, port);
    }

    public void enviarMissatge() throws IOException {
        Scanner reader = new Scanner(System.in);

        PrintStream writer = new PrintStream(clientSocket.getOutputStream());
        String missatge = reader.nextLine();
        while (!missatge.equals("/")){
            writer.println(missatge);
            writer.flush();
            missatge = reader.nextLine();
        }
    }

    public void rebreMissatge() throws IOException {
        Scanner lector = new Scanner(clientSocket.getInputStream());
        String missatge = lector.nextLine();

        while (!missatge.equals("/")){
            System.out.printf("Servidor: %s \n",missatge);
            System.out.flush();
            missatge = lector.nextLine();
        }

    }

    public InetAddress getIp() {
        return ip;
    }

    public void setIp(InetAddress ip) {
        this.ip = ip;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public Socket getClientSocket() {
        return clientSocket;
    }

    public void setClientSocket(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }
}
