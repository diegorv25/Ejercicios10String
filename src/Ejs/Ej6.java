package Ejs;

import java.util.Scanner;

public class Ej6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tamanho = 5;
        String[] palabras = new String[tamanho];
        int cont;
        int total=0;
        String letra;

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Escribe una palabra: ");
            palabras[i]=sc.nextLine();
        }

        for (int i = 0; i < tamanho; i++) {
            cont=0;
            for (int j = 0; j < palabras[i].length(); j++) {
                letra=String.valueOf(palabras[i].charAt(j)).toLowerCase();
                if ("aeiouáéíóú".contains(letra)){
                    cont++;
                    total++;
                }

                /*
                2ªopción:
                if (letra.matches("[aeiouáéíóú]")){
                    cont++;
                    total++;
                }

                3ªopción:
                if (letra.equalsIgnoreCase("a") || letra.equalsIgnoreCase("e") ||
                    letra.equalsIgnoreCase("i") || letra.equalsIgnoreCase("o") ||
                    letra.equalsIgnoreCase("u") || letra.equalsIgnoreCase("á") ||
                    letra.equalsIgnoreCase("é") || letra.equalsIgnoreCase("í") ||
                    letra.equalsIgnoreCase("ó") || letra.equalsIgnoreCase("ú")){

                    cont++;
                    total++;
                }
                */
            }
            System.out.print(palabras[i] + " -> " + cont + "; ");
        }
        System.out.print("total parcial: " + total);
    }
}
