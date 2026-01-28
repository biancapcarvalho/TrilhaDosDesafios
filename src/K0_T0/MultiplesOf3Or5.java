package K0_T0;

public class MultiplesOf3Or5 {
    public static void main(String[] args) { // psvm
        // Multiples of 3 or 5 (bellow 1000)
        int num = 1000;
        int primMultiplo = 3;
        int segMultiplo = 5;
        int soma = 0;

        for (int i = 1; i < num; i++) {
            if ((i % primMultiplo == 0) || (i % segMultiplo == 0)) {
                soma = soma + i;
            }
        }

        System.out.println(soma); // sout
        // a diferença entre print e println é que o primeiro não insere uma nova linha no final
    }
}