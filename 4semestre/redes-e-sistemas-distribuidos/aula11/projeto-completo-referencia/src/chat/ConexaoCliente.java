package chat;

import java.io.*;
import java.net.Socket;

// Thread operário: atende um único cliente, lendo os pedidos linha a linha.
public class ConexaoCliente implements Runnable {

    private final int id;
    private final Socket minhaConexao;
    private final Central central;
    private String usuario = null; // null enquanto não fez ENTRAR

    public ConexaoCliente(int id, Socket conexao, Central central) {
        this.id = id;
        this.minhaConexao = conexao;
        this.central = central;
    }

    public void run() {
        System.out.println("[operario " + id + "] conexao de " + minhaConexao.getRemoteSocketAddress());
        try {
            PrintStream msgSaida = new PrintStream(minhaConexao.getOutputStream(), true, "UTF-8");
            BufferedReader msgEntrada = new BufferedReader(
                    new InputStreamReader(minhaConexao.getInputStream(), "UTF-8"));

            String linha = msgEntrada.readLine();
            while (linha != null && !linha.trim().equalsIgnoreCase("FIM")) {
                String resposta = tratar(linha.trim(), msgSaida);
                if (resposta != null) msgSaida.println(resposta);
                linha = msgEntrada.readLine();
            }
            if (linha != null) {
                msgSaida.println("OK ate logo");
            }
        } catch (IOException exc) {
            // conexão caiu: tratado no finally
        } finally {
            if (usuario != null) {
                central.sair(usuario);
                System.out.println("[operario " + id + "] " + usuario + " ficou offline");
            }
            try { minhaConexao.close(); } catch (IOException ignorada) { }
        }
    }

    // Interpreta um comando do protocolo e devolve a resposta.
    private String tratar(String linha, PrintStream msgSaida) {
        String[] partes = linha.split(" ", 3);
        String cmd = partes[0].toUpperCase();

        switch (cmd) {
            case "REGISTRAR":
                if (partes.length < 2) break;
                return central.registrar(partes[1]);

            case "ENTRAR":
                if (partes.length < 2) break;
                if (usuario != null) return "ERRO voce ja entrou como " + usuario;
                if (central.entrar(partes[1], msgSaida)) {
                    usuario = partes[1];
                    System.out.println("[operario " + id + "] " + usuario + " esta online");
                }
                return null; // a Central já respondeu

            case "QUEM":
                if (usuario == null) return "ERRO faca ENTRAR primeiro";
                return central.lista();

            case "PARA":
                if (usuario == null) return "ERRO faca ENTRAR primeiro";
                if (partes.length < 3) break;
                return central.enviar(usuario, partes[1], partes[2]);
        }
        return "ERRO comando invalido";
    }
}
