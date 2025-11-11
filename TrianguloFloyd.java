import java.util.Scanner;

public class TrianguloFloyd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la altura del triángulo (N): ");
        int n = sc.nextInt();

        int numero = 1; 

        for (int i = 1; i <= n; i++) { 
            for (int j = 1; j <= i; j++) { 
                System.out.print(numero + " ");
                numero++; 
            }
            System.out.println(); 
        }

        sc.close();
    }
}