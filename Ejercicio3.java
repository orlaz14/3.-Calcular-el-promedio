import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] notas = new int[5];
        int suma = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextInt();
            suma += notas[i];
        }

        double promedio = (double) suma / 5;

        System.out.println("Suma de notas: " + suma);
        System.out.println("Promedio: " + promedio);

        sc.close();
    }
}