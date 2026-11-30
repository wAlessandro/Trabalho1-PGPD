
package br.edu.projeto;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Paralelo {

    public static Resultado executar(
            Transacao[] dados,
            int numeroThreads,
            boolean usarAfinidade) {

        if (dados == null) {
            throw new IllegalArgumentException(
                    "Os dados não podem ser nulos."
            );
        }

        if (numeroThreads < 1) {
            throw new IllegalArgumentException(
                    "O número de threads deve ser maior que zero."
            );
        }

        if (dados.length == 0) {
            return new Resultado();
        }

        ExecutorService executor =
                Executors.newFixedThreadPool(numeroThreads);

        List<Future<Resultado>> tarefas = new ArrayList<>();

        int tamanhoBloco =
                (int) Math.ceil(
                        (double) dados.length / numeroThreads
                );

        try {
            for (int inicio = 0;
                 inicio < dados.length;
                 inicio += tamanhoBloco) {

                final int comeco = inicio;
                final int fim =
                        Math.min(inicio + tamanhoBloco, dados.length);

                final int cpu = tarefas.size();

                Callable<Resultado> tarefa = () -> {

                    if (usarAfinidade) {
                        Afinidade.tentarFixarCPU(cpu);
                    }

                    return Analise.analisar(
                            dados, comeco, fim
                    );
                };

                tarefas.add(executor.submit(tarefa));
            }

            Resultado total = new Resultado();

            for (Future<Resultado> tarefa : tarefas) {
                total.juntar(tarefa.get());
            }

            return total;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "Execução interrompida.", e
            );

        } catch (ExecutionException e) {
            throw new RuntimeException(
                    "Erro em uma tarefa paralela.", e.getCause()
            );

        } finally {
            executor.shutdown();
        }
    }
}
