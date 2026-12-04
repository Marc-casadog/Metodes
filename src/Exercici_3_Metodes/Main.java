package Exercici_3_Metodes;

import java.util.Scanner;

public static double suma(double num1, double num2) {
   return num1 + num2;
}

public static double resta(double num1, double num2) {
   return num1 - num2;
}

public static double producto(double num1, double num2) {
   return num1 * num2;
}

public static double division(double num1, double num2) {
   return num1 / num2;
}

public static double exponencial(double num1, int num2) {
   double resultado = 1;
   // Es pot fer amb for i amb math pow per repetir el numero exponencial
   for (int i = 0; i < num2; i++) {
      resultado = resultado * num1;
   }

   return resultado;
}
// MAIN

public static void main(String[] args) {

   Scanner sc = new Scanner(System.in);

   System.out.print("Introduce el primer número: ");
   double num1 = sc.nextDouble();

   System.out.print("Introduce el segundo número: ");
   double num2 = sc.nextDouble();

   System.out.println("\n--- MENÚ ---");
   System.out.println("1. Suma");
   System.out.println("2. Resta");
   System.out.println("3. Producto");
   System.out.println("4. División");
   System.out.println("5. Exponencial");

   System.out.print("Escoge una opción: ");
   int opcion = sc.nextInt();

   switch (opcion) {
      case 1:
         System.out.println("Resultado: " + suma(num1, num2));
         break;

      case 2:
         System.out.println("Resultado: " + resta(num1, num2));
         break;

      case 3:
         System.out.println("Resultado: " + producto(num1, num2));
         break;

      case 4:
         if (num2 == 0) {
            System.out.println("No se puede dividir entre 0.");
         } else {
            System.out.println("Resultado: " + division(num1, num2));
         }
         break;

      case 5:
         System.out.println("Resultado: " + exponencial(num1, num2));
         break;

      default:
         System.out.println("Opción incorrecta.");
   }
}



