package multicast;

import org.apache.commons.cli.*;

import java.io.IOException;
import java.lang.reflect.Array;
import java.net.*;
import java.util.Arrays;
import java.util.Scanner;

public class MainMulticast {
    public static void main(String[] args) throws SocketException, UnknownHostException, ParseException {
        Scanner sc = new Scanner(System.in);

        try{
            CommandLine cmd = loadCommandLine(args);
            if(cmd.hasOption("s")){
                String[] arguments = cmd.getOptionValues("s");
                SocketMulticast socketMulticastEnviament = new SocketMulticast(Integer.parseInt(arguments[0]));
                System.out.println("Quin missatge vols enviar?: ");
                socketMulticastEnviament.enviarMissatge(arguments[1],sc.nextLine());



            } else if (cmd.hasOption("r")) {
                String[] arguments = cmd.getOptionValues("r");
                SocketMulticast socketMulticastEnviament = new SocketMulticast(Integer.parseInt(arguments[0]));
                System.out.println(socketMulticastEnviament.rebreMissatge(arguments[1],arguments[2]));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        NetworkInterface net = NetworkInterface.getByName("loopback_0");
        InetSocketAddress group = new InetSocketAddress(InetAddress.getByName("224.0.0.1"),5555);
        CommandLine cmd = loadCommandLine(args);



    }

    public static Options getOptions(){
        Options options = new Options();

        Option enviarOpt = Option.builder("s")
                .longOpt("send")
                .hasArgs()
                .valueSeparator(' ')
                .get();

        Option rebtreOpt = Option.builder("r")
                .longOpt("receive")
                .numberOfArgs(3)
                .valueSeparator(' ')
                .get();

        options.addOption(enviarOpt);
        options.addOption(rebtreOpt);

        return options;
    }


    public static CommandLine loadCommandLine(String[] args) throws ParseException {
        CommandLineParser cmdParser = new DefaultParser();
        return cmdParser.parse(getOptions(), args);
    }
}
