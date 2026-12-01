package Ejs;

import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tamanho = 8;
        String[] palabras = new String[tamanho];
        int cont=0;
        String letraABuscar;

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Escribe una palabra: ");
            palabras[i]=sc.nextLine();
        }

        System.out.println("Introduzca una letra: ");
        letraABuscar=sc.nextLine();

        int total=0;
        for (int i = 0; i < tamanho; i++) {
            if (palabras[i].toLowerCase().startsWith(letraABuscar)) {
                total++;
            }
        }

        for (int i = 0; i < tamanho; i++) {
            if (palabras[i].toLowerCase().startsWith(letraABuscar)){
                System.out.print(palabras[i]);
                cont++;
                if (cont<total-1){
                    System.out.print(", ");
                } else if (cont==total-1){
                    System.out.print(" y ");
                }
            }
        }
        System.out.print("; total " + cont + ".");
    }
}
