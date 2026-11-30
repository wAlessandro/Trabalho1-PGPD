
package br.edu.projeto;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Benchmark {

    private static final int REPETICOES = 10;

    public static void executar(Transacao[] dados) {

        Resultado sequencial =
                Analise.analisar(dados, 0, dados.length);

        // Aquecimento dos métodos
        for (int i = 0; i < 5; i++) {
            Analise.analisar(dados, 0, dados.length);

            for (int threads : new int[]{1, 2, 4, 8}) {
                Paralelo.executar(dados, threads, false);
                Paralelo.executar(dados, threads, true);
            }
        }

        long tempoSequencial = medirSequencial(dados);

        System.out.println("\n===== EXECUÇÃO SEQUENCIAL =====");
        Analise.mostrar(sequencial);
        System.out.printf(
                "Tempo médio: %.3f ms%n",
                tempoSequencial / 1_000_000.0
        );

        int[] configuracoes = {1, 2, 4, 8};

        try (PrintWriter csv =
                     new PrintWriter(new FileWriter("resultados.csv"))) {

            csv.println(
                    "Modo;Threads;Tempo_ms;Speedup;Eficiencia_percentual"
            );

            salvar(csv, "Sequencial", 1,
                    tempoSequencial, tempoSequencial);

            for (int threads : configuracoes) {

                long totalParalelo = 0;
                long totalAfinidade = 0;

                // Alterna a ordem das medições
                for (int i = 0; i < REPETICOES; i++) {

                    long tempo;

                    if (i % 2 == 0) {
                        tempo = medirUmaExecucao(dados, threads, false);
                        totalParalelo += tempo;

                        tempo = medirUmaExecucao(dados, threads, true);
                        totalAfinidade += tempo;
                    } else {
                        tempo = medirUmaExecucao(dados, threads, true);
                        totalAfinidade += tempo;

                        tempo = medirUmaExecucao(dados, threads, false);
                        totalParalelo += tempo;
                    }
                }

                long tempoParalelo = totalParalelo / REPETICOES;
                long tempoAfinidade = totalAfinidade / REPETICOES;

                Resultado paralelo =
                        Paralelo.executar(dados, threads, false);

                Resultado comAfinidade =
                        Paralelo.executar(dados, threads, true);

                conferir(sequencial, paralelo);
                conferir(sequencial, comAfinidade);

                mostrarMetrica(
                        "ExecutorService",
                        threads,
                        tempoParalelo,
                        tempoSequencial
                );

                salvar(csv, "ExecutorService", threads,
                        tempoParalelo, tempoSequencial);

                mostrarMetrica(
                        "ExecutorService + Affinity",
                        threads,
                        tempoAfinidade,
                        tempoSequencial
                );

                salvar(csv, "ExecutorService + Affinity", threads,
                        tempoAfinidade, tempoSequencial);
            }

            System.out.println("\nResultados salvos em resultados.csv.");

        } catch (IOException e) {
            System.out.println(
                    "Não foi possível salvar o CSV: " + e.getMessage()
            );
        }
    }

    private static long medirSequencial(Transacao[] dados) {

        long total = 0;

        for (int i = 0; i < REPETICOES; i++) {
            long inicio = System.nanoTime();

            Analise.analisar(dados, 0, dados.length);

            total += System.nanoTime() - inicio;
        }

        return total / REPETICOES;
    }

    private static long medirUmaExecucao(
            Transacao[] dados, int threads, boolean afinidade) {

        long inicio = System.nanoTime();

        Paralelo.executar(dados, threads, afinidade);

        return System.nanoTime() - inicio;
    }

    private static void conferir(Resultado a, Resultado b) {

        if (a.quantidade != b.quantidade
                || a.suspeitas != b.suspeitas
                || Math.abs(a.soma - b.soma)
                > Math.max(0.01, a.soma * 0.000000001)) {

            throw new RuntimeException(
                    "Os resultados sequencial e paralelo não coincidem."
            );
        }
    }

    private static void mostrarMetrica(
            String modo, int threads,
            long tempo, long tempoSequencial) {

        double speedup = (double) tempoSequencial / tempo;
        double eficiencia = speedup / threads * 100;

        System.out.printf(
                "%s | threads=%d | tempo médio=%.3f ms"
                        + " | speedup=%.2f | eficiência=%.2f%%%n",
                modo, threads,
                tempo / 1_000_000.0,
                speedup, eficiencia
        );
    }

    private static void salvar(
            PrintWriter csv, String modo, int threads,
            long tempo, long tempoSequencial) {

        double speedup = (double) tempoSequencial / tempo;
        double eficiencia = speedup / threads * 100;

        csv.printf(
                java.util.Locale.US,
                "%s;%d;%.3f;%.3f;%.2f%n",
                modo, threads,
                tempo / 1_000_000.0,
                speedup, eficiencia
        );
    }
}
