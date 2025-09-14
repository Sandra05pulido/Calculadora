import java.util.Scanner;

public class CalculadoraApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double num1, num2;
        int opcion;

        do {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            System.out.println("prueba");
            opcion = sc.nextInt();

            if (opcion == 0) break;

            System.out.print("Ingrese número 1: ");
            num1 = sc.nextDouble();
            System.out.print("Ingrese número 2: ");
            num2 = sc.nextDouble();

            Operacion operacion = null;

            switch (opcion) {
                case 1 -> operacion = new Suma(num1, num2);
                case 2 -> operacion = new Resta(num1, num2);
                case 3 -> operacion = new Multiplicacion(num1, num2);
                case 4 -> operacion = new Division(num1, num2);
                default -> System.out.println("Opción no válida.");

            }

            if (operacion != null) {
                System.out.println("✅ Resultado: " + operacion.calcular());
            }

        } while (opcion != 0);

        sc.close();
        System.out.println("👋 ¡Hasta luego!");
    }
}
