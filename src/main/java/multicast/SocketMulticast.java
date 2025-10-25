package multicast;


import java.io.IOException;
import java.net.*;

public class SocketMulticast {

    private int port;
    private MulticastSocket socket;

    public SocketMulticast(int port) throws IOException {
        this.socket = new MulticastSocket(port);
        this.port = port;
    }


    public void enviarMissatge(String ipDesti, String missatge) throws IOException {
        InetAddress multicastIP = InetAddress.getByName(ipDesti);

        DatagramPacket packet = new DatagramPacket(missatge.getBytes(),missatge.getBytes().length,multicastIP,this.port);

        System.out.println("Paquet enviat correctament");
        socket.send(packet);

    }


    public String rebreMissatge(String interfaceName, String ipMulticast) throws IOException {
        NetworkInterface net = NetworkInterface.getByName(interfaceName);
        InetSocketAddress group = new InetSocketAddress(InetAddress.getByName(ipMulticast),this.port);
        socket.joinGroup(group, net);

        byte [] data = new byte[1024];
        DatagramPacket paquet = new DatagramPacket(data,1024);

        socket.receive(paquet);

        return paquet.getSocketAddress().toString();
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) throws IOException {
        this.port = port;
        this.socket = new MulticastSocket(port);
    }

}
