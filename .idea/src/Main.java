import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nombre;
        String aspecto = "";
        int opcion;

        do {

            System.out.print("Nombre de tu mascota: ");
            nombre = sc.nextLine();


            System.out.println("\nElige el aspecto de " + nombre + ":");
            System.out.println("1. Gato 🐱");
            System.out.println("2. Perro 🐶");
            System.out.println("3. Conejo 🐰");
            System.out.println("4. Dragón 🐲");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1: aspecto = "🐱"; break;
                case 2: aspecto = "🐶"; break;
                case 3: aspecto = "🐰"; break;
                case 4: aspecto = "🐲"; break;
                default: aspecto = "👾";
            }

            // 3. Confirmar
            System.out.println("\nTu mascota: " + nombre + " " + aspecto);
            System.out.print("¿Quieres empezar (1) o modificar algo (2)? ");
            opcion = sc.nextInt();
            sc.nextLine();

        } while (opcion == 2);

        System.out.println("¡Empezamos con " + nombre + " " + aspecto + "!");
    }
}
