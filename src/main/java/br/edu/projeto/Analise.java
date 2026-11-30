package br.edu.projeto;

public class Analise {
    public static Resultado analisar(Transacao[] dados, int inicio, int fim) {
        Resultado resultado = new Resultado();

        for (int i = inicio; i < fim; i++) {
            resultado.adicionar(dados[i]);
        }

        return resultado;
    }

    public static void mostrar(Resultado r) {
        System.out.println("Quantidade: " + r.quantidade);
        System.out.printf("Soma: R$ %.2f%n", r.soma);
        System.out.printf("Média: R$ %.2f%n", r.media());
        System.out.printf("Maior transação: R$ %.2f%n", r.maior);
        System.out.printf("Menor transação: R$ %.2f%n", r.menor);
        System.out.println("Transações suspeitas: " + r.suspeitas);
        System.out.println("Estatísticas por categoria:");

        for (String categoria : r.quantidades.keySet()) {
            int quantidade = r.quantidades.get(categoria);
            double total = r.totais.get(categoria);
            System.out.printf(
                "%s: quantidade=%d, total=R$ %.2f, média=R$ %.2f%n",
                categoria, quantidade, total, total / quantidade
            );
        }
    }
}
