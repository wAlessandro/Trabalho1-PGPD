package br.edu.projeto;

import java.util.Random;

public class Gerador {
    private static final String[] CATEGORIAS = {
        "Alimentação", "Transporte", "Eletrônicos", "Saúde", "Educação"
    };

    public static Transacao[] gerar(int quantidade) {
        Transacao[] dados = new Transacao[quantidade];
        Random random = new Random(42);

        for (int i = 0; i < quantidade; i++) {
            double valor;

            // Alterna entre quatro distribuições de valores.
            if (i % 4 == 0) {
                valor = 10 + random.nextDouble() * 4990; // Uniforme
            } else if (i % 4 == 1) {
                double soma = 0;
                for (int j = 0; j < 12; j++) {
                    soma += random.nextDouble();
                }
                valor = Math.max(1, 2500 + (soma - 6) * 1000); // Normal aproximada
            } else if (i % 4 == 2) {
                valor = -1500 * Math.log(1 - random.nextDouble()); // Exponencial
            } else {
                valor = Math.exp(7 + random.nextGaussian()); // Log-normal
            }

            String categoria = CATEGORIAS[random.nextInt(CATEGORIAS.length)];
            dados[i] = new Transacao(valor, categoria);
        }

        return dados;
    }
}
