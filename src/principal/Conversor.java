package principal;

import java.util.Scanner;

import calculos.ConversoDeMoneda;

public class Conversor {
    public static void exibirMenu() {
        Scanner scanner = new Scanner(System.in);
        String opcion = "";

        while (true) {
            System.out.println("""
                ***********************************************
                Sea bienvenido/a al Conversor de Moneda =]
                
                1) Dólar =>> Peso argentino
                2) Peso argentino =>> Dólar
                3) Dólar =>> Real brasileño
                4) Real brasileño =>> Dólar
                5) Dólar =>> Peso colombiano
                6) Peso colombiano =>> Dólar
                7) Dólar =>> Peso Chileno
                8) Peso Chileno =>> Dólar
                9) Salir
                Elija una opción válida:
                ***********************************************
                """);

            opcion = scanner.nextLine();

            if (opcion.equals("9")) {
                System.out.println("Gracias por usar el conversor. ¡Hasta luego!");
                break;
            }

            String base = "";
            String destino = "";

            switch (opcion) {
                case "1" -> {
                    base = "USD"; destino = "ARS";
                }
                case "2" -> {
                    base = "ARS"; destino = "USD";
                }
                case "3" -> {
                    base = "USD"; destino = "BRL";
                }
                case "4" -> {
                    base = "BRL"; destino = "USD";
                }
                case "5" -> {
                    base = "USD"; destino = "COP";
                }
                case "6" -> {
                    base = "COP"; destino = "USD";
                }
                case "7" -> {
                    base = "USD"; destino = "CLP";
                }
                case "8" -> {
                    base = "CLP"; destino = "USD";
                }
                default -> {
                    System.out.println("Opción no válida.");
                    continue;
                }
            }

            System.out.print("Ingrese la cantidad a convertir: ");
            double cantidad = Double.parseDouble(scanner.nextLine());

            try {
                double tasa = ConversoDeMoneda.obtenerTasaCambio(base, destino);
                double resultado = cantidad * tasa;
                System.out.printf(">> %.2f %s equivalen a %.2f %s%n", cantidad, base, resultado, destino);
            } catch (Exception e) {
                System.out.println("Error al obtener la tasa de cambio: " + e.getMessage());
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        exibirMenu();
    }
}