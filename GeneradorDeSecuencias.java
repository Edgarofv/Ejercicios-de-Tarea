import java.util.Scanner;

public class GeneradorDeSecuencias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número base: ");
        int base = sc.nextInt();

        System.out.print("Ingrese la potencia: ");
        int potencia = sc.nextInt();

        long resultado = 1; 
        for (int i = 1; i <= potencia; i++) {
            resultado *= base;
        }

        System.out.println("El resultado de " + base + " elevado a la " + potencia + " es: " + resultado);

        sc.close();
    }
}