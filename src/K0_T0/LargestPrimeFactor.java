package K0_T0;

public class LargestPrimeFactor {
    public static void main(String[] args) {
        // Largest Prime Factor
        long num = 600851475143L;
        long numDecomposto = num;
        long maiorFatorPrimo = 0L;

        // decompor num em fatores primos

        // decompor pelo primo 2
        numDecomposto = decompor(2L, num);
        if (numDecomposto != num) maiorFatorPrimo = 2L;
        num = numDecomposto;

        // decompor pelos primos impares até a raiz de num
        for (long i = 3L; i <= Math.sqrt(numDecomposto); i += 2) {
            // verificar se i é primo, e se for tentar decompor
            numDecomposto = decompor(i, numDecomposto);
            if (numDecomposto != num) {
                maiorFatorPrimo = i;
                num = numDecomposto;
            }
        }

        if (numDecomposto != 1) maiorFatorPrimo = numDecomposto;

        System.out.println(maiorFatorPrimo);
    }

    private static long decompor(long divisor, long dividendo) {
        while (dividendo % divisor == 0) {
            dividendo = dividendo / divisor;
        }
        return dividendo;
    }
}