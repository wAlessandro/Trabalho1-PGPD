# Análise de Transações Financeiras — versão simples

## Requisitos
- Java JDK 17 ou superior
- Maven
- Internet na primeira execução para baixar as dependências

## Executar
Abra o terminal nesta pasta e execute:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="br.edu.projeto.Main" -Dexec.args="100000"
```

O programa testa 1, 2, 4 e 8 threads. Comece com 100.000 transações. Depois, teste 1.000.000 se o computador suportar.

## Arquivos
- `Main.java`: inicia o programa.
- `Transacao.java`: representa uma transação.
- `Gerador.java`: cria dados sintéticos.
- `Resultado.java`: guarda os resultados.
- `Analise.java`: calcula as estatísticas.
- `Paralelo.java`: divide os dados e usa ExecutorService e Callable.
- `Afinidade.java`: tenta associar uma tarefa a uma CPU.
- `Benchmark.java`: compara os tempos, calcula métricas e salva `resultados.csv`.

## Observações
Os dados são fictícios. O gerador alterna entre quatro distribuições: uniforme, normal aproximada, exponencial e log-normal. A afinidade depende do sistema operacional e pode não funcionar em todos os ambientes. Esta versão usa um objeto por transação, portanto volumes muito grandes consomem mais memória.
