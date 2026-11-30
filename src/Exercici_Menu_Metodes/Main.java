package Exercici_Menu_Metodes;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcio;

        do {
            System.out.println("1. Alta usuari");
            System.out.println("2. Baixa usuari");
            System.out.println("3. Sortir");
            System.out.print("Escull una opció: ");

            opcio = sc.nextInt();

            switch (opcio) {
                case 1:
                    altaUsuari();
                    break;
                case 2:
                    baixaUsuari();
                    break;
                case 3:
                    System.out.println("Sortint...");
                    break;
                default:
                    System.out.println("Opció incorrecta");
            }
        } while (opcio != 3);
    }

    public static void altaUsuari() {
        System.out.println("Alta d'usuari");
    }

    public static void baixaUsuari() {
        System.out.println("Baixa d'usuari");
    }
}
