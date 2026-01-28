package K0_T0;

public class EvenFibonacciNumber {
    public static void main(String[] args) {
        // Even Fibonacci Numbers
         int limite = 4000000; // os termos não podem ser maiores que 4 milhoes

        /*
         * os primeiros números da sequência de fibonacci são 1 e 2
         * então começo a iterar para encontrar a partir do 3o termo
         * e a soma dos pares inicialmente é 2
         */
        int num1 = 1, num2 = 2, num3;
        int soma = 2;

        while (true) { // o teste do limite esta dentro do loop
            num3 = num1 + num2; // fibonacci

            if (num3 <= limite) {
                if ((num3 % 2) == 0) {
                    soma += num3;
                }
                num1 = num2;
                num2 = num3;
            } else break;
        }

        System.out.println(soma);
    }
}