package Ejs;

import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tamanho = 8;
        String sinEspacios;
        String[] palabras = new String[tamanho];
        int contSi=0;
        int contNo=0;
        int contOtro=0;

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Escribe una palabra: ");
            sinEspacios=sc.nextLine().toLowerCase();
            palabras[i]=sinEspacios.trim();
        }

        for (int i = 0; i < tamanho; i++) {
            if (palabras[i].equals("sí") || palabras[i].equals("si")){
                contSi++;
            } else if (palabras[i].equalsIgnoreCase("no")) {
                contNo++;
            } else {
                contOtro++;
            }

            System.out.print(palabras[i]);
            if (i!=tamanho-1){
                System.out.print(", ");
            }
        }

        System.out.print("; sí: " + contSi + ", no: " + contNo + ", otras: " + contOtro);
    }
}
