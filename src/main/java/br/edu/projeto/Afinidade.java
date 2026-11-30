
package br.edu.projeto;

import net.openhft.affinity.Affinity;
import java.util.BitSet;

public class Afinidade {

    public static void tentarFixarCPU(int numeroCPU) {
        try {
            BitSet cpus = new BitSet();
            cpus.set(numeroCPU);

            Affinity.setAffinity(cpus);

            BitSet configuradas = Affinity.getAffinity();

            if (configuradas.cardinality() == 1
                    && configuradas.get(numeroCPU)) {
                System.out.println(
                        "Afinidade verificada para a CPU " + numeroCPU
                );
            } else {
                System.out.println(
                        "A máscara de afinidade não corresponde à CPU "
                                + numeroCPU + ": " + configuradas
                );
            }

        } catch (Exception e) {
            System.out.println(
                    "Falha na afinidade da CPU " + numeroCPU
                            + ": " + e.getMessage()
            );
        }
    }
}
