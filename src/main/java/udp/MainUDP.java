package udp;

import org.apache.commons.cli.*;
import org.apache.commons.cli.help.HelpFormatter;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Scanner;

public class MainUDP {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try{
            CommandLine cmd = loadCommandLine(args);
            if(cmd.hasOption("h")){

                HelpFormatter formatter =  HelpFormatter.builder().get();
                formatter.printHelp("ant","",getOptions(),"",true);
            } else if(cmd.hasOption("s")){
                String[] arguments = cmd.getOptionValues("s");
                SocketUDP socket = new SocketUDP(Integer.parseInt(arguments[1]),Integer.parseInt(arguments[2]));
                System.out.println("Quin missatge vols enviar?: ");
                String missatge;
                do{
                    missatge = sc.nextLine();
                    socket.enviarMissatge(missatge,arguments[0]);
                }while (!missatge.equals("/"));

            } else if (cmd.hasOption("r")) {
                String[] arguments = cmd.getOptionValues("r");
                SocketUDP socket = new SocketUDP(Integer.parseInt(arguments[0]),Integer.parseInt(arguments[1]));
                String contingut;
                do{
                    contingut = socket.rebreMissatge();
                    System.out.printf("Contingut: %s \n",contingut);
                }while(!contingut.equals("/"));
            }

        } catch (SocketTimeoutException e){
            System.out.println("Temps d'espera esgotat");
        }
        catch (ParseException | IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static CommandLine loadCommandLine(String[] args) throws ParseException {
        CommandLineParser parser = new DefaultParser();
        return parser.parse(getOptions(),args);

    }

    public static Options getOptions(){

        Options options = new Options();
        Option sendOpt = Option.builder("s")
                .longOpt("send")
                .numberOfArgs(3)
                .valueSeparator(' ')
                .desc("Paràmetres de entrada per enviar un missatge (requereix varis valors)")
                .get();

        Option receiveOpt = Option.builder("r")
                .longOpt("receive")
                .numberOfArgs(2)
                .valueSeparator(' ')
                .desc("Paràmetres de entrada per rebre un missatge (requereix varis valors)")
                .get();

        Option helpOpt = Option.builder("h")
                .longOpt("help")
                .desc("Mostrar ajuda")
                .get();

        options.addOption(sendOpt);
        options.addOption(receiveOpt);
        options.addOption(helpOpt);
        return options;
    }
}
