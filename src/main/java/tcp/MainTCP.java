package tcp;

import org.apache.commons.cli.*;

import java.io.IOException;

public class MainTCP {

    public static void main(String[] args) throws ParseException, IOException {

        CommandLine cmd = loadCommandLine(args);

        if (cmd.hasOption("s")) {
            if(cmd.hasOption("send")){
                SocketTCPServidor socketServidor = new SocketTCPServidor(Integer.parseInt(cmd.getOptionValues("send")[0]));
                socketServidor.enviarMissatge();
            }else if(cmd.hasOption("receive")){
                SocketTCPServidor socketServidor = new SocketTCPServidor(Integer.parseInt(cmd.getOptionValues("receive")[0]));
                socketServidor.rebreMissatge();
            }


        } else if (cmd.hasOption("c")) {
            if(cmd.hasOption("send")){
                String[] arguments = cmd.getOptionValues("send");
                SocketTCPClient client = new SocketTCPClient(arguments[0], Integer.parseInt(arguments[1]));
                client.enviarMissatge();
            }else if(cmd.hasOption("receive")){
                String[] arguments = cmd.getOptionValues("receive");
                SocketTCPClient client = new SocketTCPClient(arguments[0], Integer.parseInt(arguments[1]));
                client.rebreMissatge();
            }

        }
    }

    public static Options getOptions() {

        Options options = new Options();

        Option serverOpt = Option.builder("s")
                .longOpt("server")
                .get();

        Option clientOpt = Option.builder("c")
                .longOpt("client")
                .get();

        Option enviarOpt = Option.builder()
                .longOpt("send")
                .hasArgs()
                .get();

        Option rebreOpt = Option.builder()
                .longOpt("receive")
                .hasArgs()
                .get();

        options.addOption(serverOpt);
        options.addOption(clientOpt);
        options.addOption(enviarOpt);
        options.addOption(rebreOpt);

        return options;
    }

    public static CommandLine loadCommandLine(String[] args) throws ParseException {
        CommandLineParser parser = new DefaultParser();
        return parser.parse(getOptions(), args);
    }
}
