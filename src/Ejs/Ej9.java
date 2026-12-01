package Ejs;

import java.util.Scanner;

public class Ej9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tamanho = 5;
        String[] nombres = new String[tamanho];
        char nombre;
        char apellido;

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Escribe un nombre y un apellido: ");
            nombres[i]=sc.nextLine();
        }

        for (int i = 0; i < tamanho; i++) {
            int pos = nombres[i].indexOf(" ");
            nombre=nombres[i].toUpperCase().charAt(0);
            apellido=nombres[i].toUpperCase().charAt(pos+1);

            System.out.print(nombres[i] + " -> " + nombre + "." + apellido + ".");
            if (i!=tamanho-1){
                System.out.print("; ");
            }
        }
    }
}
