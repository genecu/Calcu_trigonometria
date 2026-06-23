import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("  Calculadora Trigonométrica - Java");

        while (continuar) {
            System.out.println("Seleccione el tipo de función:");
            System.out.println("--- Trigonométricas básicas ---");
            System.out.println("  1. sin(α)   - Seno");
            System.out.println("  2. cos(α)   - Coseno");
            System.out.println("  3. tan(α)   - Tangente");
            System.out.println("--- Trigonométricas inversas ---");
            System.out.println("  4. arcsin(α) - Arcoseno");
            System.out.println("  5. arccos(α) - Arcocoseno");
            System.out.println("  6. arctan(α) - Arcotangente");
            System.out.println("--- Hiperbólicas ---");
            System.out.println("  7. sinh(α)  - Seno hiperbólico");
            System.out.println("  8. cosh(α)  - Coseno hiperbólico");
            System.out.println("  9. tanh(α)  - Tangente hiperbólica");
            System.out.println("  0. Salir");
            System.out.print("Opción: ");

            int opcion;
            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida.");
                continue;
            }

            if (opcion == 0) {
                System.out.println("Saliendo de la calculadora.");
                break;
            }

            if (opcion < 1 || opcion > 9) {
                System.out.println(" Opción inválida.");
                continue;
            }

            double angulo;

            boolean esInversa = (opcion >= 4 && opcion <= 6);

            if (esInversa) {
                System.out.print("Ingrese el valor de α (entre -1 y 1 para arcsin/arccos): ");
            } else {
                System.out.print("Ingrese el ángulo α en grados: ");
            }

            try {
                angulo = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Ingrese un número.");
                continue;
            }

            double resultado;
            String nombreFuncion;

            switch (opcion) {
                case 1:
                    resultado = Math.sin(Math.toRadians(angulo));
                    nombreFuncion = "sin(" + angulo + "°)";
                    break;
                case 2:
                    resultado = Math.cos(Math.toRadians(angulo));
                    nombreFuncion = "cos(" + angulo + "°)";
                    break;
                case 3:
                    resultado = Math.tan(Math.toRadians(angulo));
                    nombreFuncion = "tan(" + angulo + "°)";
                    break;
                case 4:
                    if (angulo < -1 || angulo > 1) {
                        System.out.println(" El valor para arcsin debe estar entre -1 y 1.");
                        continue;
                    }
                    resultado = Math.toDegrees(Math.asin(angulo));
                    nombreFuncion = "arcsin(" + angulo + ")";
                    break;
                case 5:
                    if (angulo < -1 || angulo > 1) {
                        System.out.println(" El valor para arccos debe estar entre -1 y 1.");
                        continue;
                    }
                    resultado = Math.toDegrees(Math.acos(angulo));
                    nombreFuncion = "arccos(" + angulo + ")";
                    break;
                case 6:
                    resultado = Math.toDegrees(Math.atan(angulo));
                    nombreFuncion = "arctan(" + angulo + ")";
                    break;
                case 7:
                    resultado = Math.sinh(Math.toRadians(angulo));
                    nombreFuncion = "sinh(" + angulo + "°)";
                    break;
                case 8:
                    resultado = Math.cosh(Math.toRadians(angulo));
                    nombreFuncion = "cosh(" + angulo + "°)";
                    break;
                case 9:
                    resultado = Math.tanh(Math.toRadians(angulo));
                    nombreFuncion = "tanh(" + angulo + "°)";
                    break;
                default:
                    System.out.println(" Opción no válida.");
                    continue;
            }

            System.out.printf("Resultado: %s = %.6f%n", nombreFuncion, resultado);
            if (esInversa) {
                System.out.println("   (resultado en grados)");
            }
        }

        scanner.close();
    }
}
