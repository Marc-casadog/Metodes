package Exercici_4_Metodes;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el importe de la venta: ");
        double venta = sc.nextDouble();

        double bonificacion = calculaBonificacion(venta);

        System.out.println("La comisión es: " + bonificacion);
    }

    public static double calculaBonificacion(double venta) {

        if (venta < 20000) {
            return 7000 + (venta * 0.02);
        } else if (venta <= 50000) {
            return 15000 + (venta * 0.03);
        } else {
            return 20000 + (venta * 0.12);
        }
    }
}

    