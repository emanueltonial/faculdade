package chat;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

// Thread despachante: espera conexões e cria uma thread operário por cliente.
// Mesma estrutura do ServidorMultiplo da aula 07.
public class Servidor {

    private static final int PORTA = 8123;

    public static void main(String[] args) throws IOException {
        int porta = (args.length > 0) ? Integer.parseInt(args[0]) : PORTA;
        ServerSocket portaConexao = new ServerSocket(porta);
        Central central = new Central();
        System.out.println("Servidor escutando na porta " + porta);

        int id = 1;
        while (true) {
            Socket novaConexao = portaConexao.accept();
            new Thread(new ConexaoCliente(id++, novaConexao, central)).start();
        }
    }
}
