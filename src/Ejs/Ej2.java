package Ejs;

import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tamanho = 6;
        String[] nombres = new String[tamanho];
        boolean encontrado=false;
        int cont=0;

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Escribe un nombre: ");
            nombres[i]=sc.nextLine();
        }

        System.out.println("Escribe el nombre a buscar: ");
        String nombreABuscar = sc.nextLine();

        for (int i = 0; i < tamanho; i++) {
            if (nombres[i].equalsIgnoreCase(nombreABuscar)) {
                cont++;
                encontrado=true;
            }
        }

        if (!encontrado){
            System.out.print("Búsqueda: " + nombreABuscar + " no aparece en el array");
        } else {
            System.out.print("Búsqueda: " + nombreABuscar + " -> posiciones ");
            int j=0;
            for (int i = 0; i < tamanho; i++) {
                if (nombres[i].equalsIgnoreCase(nombreABuscar)){
                    j++;
                    System.out.print(i);

                    if (j < cont-1){
                        System.out.print(", ");
                    } else if (j == cont-1){
                        System.out.print(" y ");
                    }
                }
            }
            System.out.print(".");
        }
    }
}
