package Ejs;

import java.util.Scanner;

public class Ej8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tamanho = 8;
        String[] palabras = new String[tamanho];
        int cont;
        boolean igual;

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Escribe una palabra: ");
            palabras[i]=sc.nextLine();
        }

        for (int i = 0; i < tamanho; i++) {
            System.out.print(palabras[i]);
            if (i!=tamanho-1){
                System.out.print(", ");
            }
        }

        System.out.print(" -> ");

        for (int i = 0; i < tamanho; i++) {
            igual=false;
            cont=0;

            for (int j = 0; j < i; j++) {
                if (palabras[i].equalsIgnoreCase(palabras[j])){
                    igual=true;
                }
            }

            if (!igual){
                for (int j = 0; j < tamanho; j++) {
                    if (palabras[i].equalsIgnoreCase(palabras[j])){
                        cont++;
                    }
                }

                if (cont>1){
                    System.out.print(palabras[i] + ": " + cont + "; ");
                }
            }
        }
    }
}
