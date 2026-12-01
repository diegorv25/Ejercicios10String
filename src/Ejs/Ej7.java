package Ejs;

import java.util.Scanner;

public class Ej7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tamanho = 6;
        String[] correo = new String[tamanho];
        int cont=0;
        int total=0;

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Escribe una dirección de correo: ");
            correo[i]=sc.nextLine();
        }

        System.out.println("Escribe el dominio completo: ");
        String dominio=sc.nextLine();

        for (int i = 0; i < tamanho; i++) {
            if (correo[i].toLowerCase().endsWith(dominio)){
                total++;
            }
        }

        for (int i = 0; i < tamanho; i++) {
            if (correo[i].toLowerCase().endsWith(dominio)){
                System.out.print(correo[i]);
                cont++;
                if (cont<total){
                    System.out.print(", ");
                }
            }
        }

        System.out.println(" -> " + total + " coincidencias para " + dominio + ".");
    }
}
