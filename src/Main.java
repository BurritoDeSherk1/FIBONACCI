import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n;
        do {
            System.out.print("¿Cuantos terminos de la serie deseas sumar (1 a 11)? ");
            n = sc.nextInt();
        } while (n < 1 || n > 11);

        double suma = 0.0;


        long fibAnterior = 0;
        long fibActual = 1;
        long fib;

        for (int i = 1; i <= n; i++) {


            if (i == 1) {
                fib = 0;
            } else if (i == 2) {
                fib = 1;
            } else {
                fib = fibAnterior + fibActual;
                fibAnterior = fibActual;
                fibActual = fib;
            }

            double termino = 0.0;


            if (i == 1) {
                termino = Math.pow(fib, 2) / 1.0;
                System.out.println("T" + i + " = (" + fib + "^2)/1 = " + termino);

            } else if (i == 2) {
                termino = -Math.sqrt(fib / 2.0);
                System.out.println("T" + i + " = -√(" + fib + "/2) = " + termino);

            } else if (i == 3) {
                termino = -Math.sqrt(fib / 3.0);
                System.out.println("T" + i + " = -√(" + fib + "/3) = " + termino);

            } else if (i == 4) {
                termino = Math.pow(fib, 7) / 4.0;
                System.out.println("T" + i + " = (" + fib + "^7)/4 = " + termino);

            } else if (i == 5) {
                termino = Math.pow(fib, 11) / 5.0;
                System.out.println("T" + i + " = (" + fib + "^11)/5 = " + termino);

            } else if (i == 6) {
                termino = Math.pow(fib, 13) / 6.0;
                System.out.println("T" + i + " = (" + fib + "^13)/6 = " + termino);

            } else if (i == 7) {
                termino = Math.sqrt(fib / 7.0);
                System.out.println("T" + i + " = +√(" + fib + "/7) = " + termino);

            } else if (i == 8) {
                termino = -Math.sqrt(fib / 8.0);
                System.out.println("T" + i + " = -√(" + fib + "/8) = " + termino);

            } else if (i == 9) {
                termino = -Math.sqrt(fib / 9.0);
                System.out.println("T" + i + " = -√(" + fib + "/9) = " + termino);

            } else if (i == 10) {
                termino = -Math.sqrt(fib / 10.0);
                System.out.println("T" + i + " = -√(" + fib + "/10) = " + termino);

            } else if (i == 11) { // + 55^31 / 11
                termino = Math.pow(fib, 31) / 11.0;
                System.out.println("T" + i + " = (" + fib + "^31)/11 = " + termino);
            }

             suma += termino;
        }

        System.out.println("\nLa suma de los " + n + " primeros terminos es: " + suma);

        sc.close();
    }
}
