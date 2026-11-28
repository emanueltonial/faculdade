package chat;

import java.io.PrintStream;
import java.util.*;

// Estado compartilhado por todas as threads operário.
// Cada método synchronized é uma região crítica (exclusão mútua).
public class Central {

    private final Set<String> cadastrados = new TreeSet<>();
    private final Map<String, PrintStream> online = new HashMap<>();
    private final Map<String, List<String>> pendentes = new HashMap<>();

    public synchronized String registrar(String nome) {
        if (!cadastrados.add(nome)) {
            return "ERRO usuario " + nome + " ja cadastrado";
        }
        return "OK " + nome + " cadastrado";
    }

    // Marca online e entrega os pendentes na MESMA região crítica:
    // nenhuma mensagem pode ser guardada "no meio" do login e se perder.
    public synchronized boolean entrar(String nome, PrintStream saida) {
        if (!cadastrados.contains(nome)) {
            saida.println("ERRO usuario " + nome + " nao cadastrado");
            return false;
        }
        if (online.containsKey(nome)) {
            saida.println("ERRO usuario " + nome + " ja esta online");
            return false;
        }
        online.put(nome, saida);
        List<String> fila = pendentes.remove(nome);
        int qtd = (fila == null) ? 0 : fila.size();
        saida.println("OK bem-vindo " + nome + ", " + qtd + " mensagem(ns) pendente(s)");
        if (fila != null) {
            for (String msg : fila) {
                saida.println(msg);
            }
        }
        return true;
    }

    public synchronized void sair(String nome) {
        online.remove(nome);
    }

    // Online: entrega na hora. Offline: armazena.
    public synchronized String enviar(String de, String para, String texto) {
        if (!cadastrados.contains(para)) {
            return "ERRO usuario " + para + " nao existe";
        }
        String msg = "DE " + de + " " + texto;
        PrintStream destino = online.get(para);
        if (destino != null) {
            destino.println(msg);
            return "OK mensagem entregue";
        }
        pendentes.computeIfAbsent(para, k -> new ArrayList<>()).add(msg);
        return "OK mensagem armazenada (" + para + " offline)";
    }

    public synchronized String lista() {
        StringBuilder sb = new StringBuilder("LISTA");
        for (String nome : cadastrados) {
            sb.append(' ').append(nome).append(online.containsKey(nome) ? "(on)" : "(off)");
        }
        return sb.toString();
    }
}
