package br.edu.projeto;

import java.util.HashMap;
import java.util.Map;

public class Resultado {
    public int quantidade = 0;
    public int suspeitas = 0;
    public double soma = 0;
    public double maior = Double.NEGATIVE_INFINITY;
    public double menor = Double.POSITIVE_INFINITY;

    public Map<String, Integer> quantidades = new HashMap<>();
    public Map<String, Double> totais = new HashMap<>();

    public void adicionar(Transacao t) {
        quantidade++;
        soma += t.valor;

        if (t.valor > maior) maior = t.valor;
        if (t.valor < menor) menor = t.valor;

        // Critérios de suspeita definidos para o projeto.
        if (t.valor > 10000 ||
            (t.valor > 5000 && t.categoria.equals("Eletrônicos"))) {
            suspeitas++;
        }

        quantidades.put(t.categoria,
            quantidades.getOrDefault(t.categoria, 0) + 1);
        totais.put(t.categoria,
            totais.getOrDefault(t.categoria, 0.0) + t.valor);
    }

    public void juntar(Resultado outro) {
        quantidade += outro.quantidade;
        suspeitas += outro.suspeitas;
        soma += outro.soma;

        if (outro.maior > maior) maior = outro.maior;
        if (outro.menor < menor) menor = outro.menor;

        for (String categoria : outro.quantidades.keySet()) {
            quantidades.put(categoria,
                quantidades.getOrDefault(categoria, 0) +
                outro.quantidades.get(categoria));

            totais.put(categoria,
                totais.getOrDefault(categoria, 0.0) +
                outro.totais.get(categoria));
        }
    }

    public double media() {
        if (quantidade == 0) return 0;
        return soma / quantidade;
    }
}
