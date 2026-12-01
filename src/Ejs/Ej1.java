package Ejs;

import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tamanho = 5;
        String[] nombres = new String[tamanho];

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Escribe un nombre: ");
            nombres[i]=sc.nextLine();
        }

        for (int i = 0; i < tamanho; i++) {
            System.out.print(nombres[i].toUpperCase() + " (" + nombres[i].length() + ")");
            if (i!=tamanho-1){
                System.out.print(", ");
            }
        }
    }
}
