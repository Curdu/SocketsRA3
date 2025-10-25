package udp;

import java.io.IOException;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class SocketUDP {

    private DatagramSocket datagramSocket;
    private int portEnviar;
    private int portEscolta;


    public SocketUDP(int portEnviar, int portEscolta) throws SocketException {
        this.datagramSocket = new DatagramSocket(portEscolta);
        this.portEnviar = portEnviar;
        this.portEscolta = portEscolta;
    }

    public DatagramSocket getDatagramSocket() {
        return datagramSocket;
    }

    public void setDatagramSocket(DatagramSocket datagramSocket) {
        this.datagramSocket = datagramSocket;
    }

    public int getPortEnviar() {
        return portEnviar;
    }

    public void setPortEnviar(int portEnviar) {
        this.portEnviar = portEnviar;
    }

    public int getPortEscolta() {
        return portEscolta;
    }

    public void setPortEscolta(int portEscolta) throws SocketException {
        this.portEscolta = portEscolta;
        this.datagramSocket = new DatagramSocket(portEscolta);
    }

    public void enviarMissatge(String missatge, String ipDesti) throws IOException {
        InetAddress addr = InetAddress.getByName(ipDesti);
        DatagramPacket datagramPacket = new DatagramPacket(missatge.getBytes(),missatge.getBytes().length,addr, portEnviar);
        this.datagramSocket.send(datagramPacket);
        System.out.println("Missatge enviat");
    }

    public String rebreMissatge() throws IOException  {

        byte[] missatge = new byte[1024];
        DatagramPacket paquet = new DatagramPacket(missatge,missatge.length);
        System.out.println("Intentant rebre missatge...");
        datagramSocket.setSoTimeout(3000);
        datagramSocket.receive(paquet);

        System.out.printf("Paquet rebut: %s \n",paquet.getSocketAddress());

        int count = 0;
        while (count < paquet.getData().length && paquet.getData()[count] != 0){
            count++;
        }

        return  new String(Arrays.copyOf(paquet.getData(),count), StandardCharsets.UTF_8);

    }
}
