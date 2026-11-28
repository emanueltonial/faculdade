package chat;

import java.io.*;
import java.net.Socket;

// Cliente: a thread principal lê o teclado e envia;
// a thread receptora fica bloqueada lendo o socket e imprime o que chegar.
public class Cliente {

    public static void main(String[] args) throws IOException {
        String host = (args.length > 0) ? args[0] : "127.0.0.1";
        int porta = (args.length > 1) ? Integer.parseInt(args[1]) : 8123;

        Socket minhaConexao = new Socket(host, porta);
        PrintStream msgSaida = new PrintStream(minhaConexao.getOutputStream(), true, "UTF-8");
        BufferedReader msgEntrada = new BufferedReader(
                new InputStreamReader(minhaConexao.getInputStream(), "UTF-8"));

        System.out.println("Conectado a " + host + ":" + porta);
        System.out.println("Comandos: REGISTRAR <nome> | ENTRAR <nome> | QUEM | PARA <nome> <texto> | FIM");

        new Thread(new Receptora(msgEntrada)).start(); // thread receptora

        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        String linha;
        while ((linha = teclado.readLine()) != null) {   // thread principal
            msgSaida.println(linha);
            if (linha.trim().equalsIgnoreCase("FIM")) break;
        }
    }
}

class Receptora implements Runnable {

    private final BufferedReader msgEntrada;

    Receptora(BufferedReader msgEntrada) {
        this.msgEntrada = msgEntrada;
    }

    public void run() {
        try {
            String linha;
            while ((linha = msgEntrada.readLine()) != null) {
                System.out.println("< " + linha);
            }
        } catch (IOException exc) {
            // conexão encerrada
        }
        System.out.println("Conexao encerrada pelo servidor");
        System.exit(0);
    }
}
