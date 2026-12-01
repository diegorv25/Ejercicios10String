package Ejs;

import java.util.Scanner;

public class Ej4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tamanho = 7;
        String[] palabras = new String[tamanho];

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Escribe una palabra: ");
            palabras[i]=sc.nextLine();
        }

        int posMasCaract = 0;
        int suma=0;

        for (int i = 0; i < tamanho; i++) {
            if (palabras[i].length()>palabras[posMasCaract].length()){
                posMasCaract=i;
            }
            suma+=palabras[i].length();
        }

        System.out.println("Más larga: " + palabras[posMasCaract] + "; posición " + posMasCaract + "; longitud " + suma/tamanho);
    }
}
