package Exercici_5_Metodes;

import java.util.Scanner;

public class Main {

    void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("--- CONVERSOR DE TEMPERATURA ---");
        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");

        System.out.print("Escoge una opción: ");
        int opcion = sc.nextInt();

        if (opcion == 1) {

            System.out.print("Introduce los grados Celsius: ");
            double celsius = sc.nextDouble();

            System.out.println("Resultado: " + celsiusAFahrenheit(celsius) + " °F");

        } else if (opcion == 2) {

            System.out.print("Introduce los grados Fahrenheit: ");
            double fahrenheit = sc.nextDouble();

            System.out.println("Resultado: " + fahrenheitACelsius(fahrenheit) + " °C");

        } else {
            System.out.println("Opción incorrecta.");
        }
    }

    public static double celsiusAFahrenheit(double celsius) {
        return (9.0 / 5) * celsius + 32;
    }

    public static double fahrenheitACelsius(double fahrenheit) {
        return (5.0 / 9) * (fahrenheit - 32);
    }
}
