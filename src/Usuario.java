import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String nome;
    private List<Transacao> transacoes;

    public Usuario(String nome) {
        this.nome = nome;
        this.transacoes = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarTransacao(Transacao t) {
        transacoes.add(t);
    }

    public double calcularSaldo() {
        double saldo = 0;

        for (Transacao t : transacoes) {
            if (t.getTipo().equals("entrada")) {
                saldo += t.getValor();
            } else {
                saldo -= t.getValor();
            }
        }

        return saldo;
    }

    public void listarTransacoes() {
        for (Transacao t : transacoes) {
            System.out.println(t);
        }
    }
}