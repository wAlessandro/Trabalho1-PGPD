package br.edu.projeto;

public class Main {
    public static void main(String[] args) {
        int quantidade = 100_000;

        if (args.length > 0) {
            quantidade = Integer.parseInt(args[0]);
        }

        if (quantidade < 1) {
            System.out.println("A quantidade deve ser maior que zero.");
            return;
        }

        System.out.println("======================================");
        System.out.println(" ANÁLISE DE TRANSAÇÕES FINANCEIRAS");
        System.out.println("======================================");
        System.out.println("Gerando " + quantidade + " transações...");

        Transacao[] dados = Gerador.gerar(quantidade);

        System.out.println("Dados gerados.");
        Benchmark.executar(dados);
    }
}
