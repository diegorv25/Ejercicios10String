package Ejs;

import java.util.Scanner;

public class Ej10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tamanho = 6;
        String[] palabras = new String[tamanho];
        int opcion;

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Introduce una palabra: ");
            palabras[i]=sc.nextLine();
        }

        do {
            System.out.println("\nMenú");
            System.out.println("0) salir");
            System.out.println("1) listar las palabras y sus longitudes");
            System.out.println("2) buscar un fragmento y mostrar qué palabras lo contienen (sin mayúsculas)");
            System.out.println("3) mostrar las palabras que superen una longitud indicada");
            System.out.println("4) sustituir una palabra por otra, indicando su posición (0 a 5)");
            System.out.println("Introduzca la opción que quieres realizar (en números enteros)");
            opcion=sc.nextInt();

            switch (opcion){
                case(0):
                    System.out.println("Saliendo del programa");
                    break;
                case(1):
                    for (int i = 0; i < tamanho; i++) {
                        System.out.println(palabras[i] + " (" + palabras[i].length() + ")");
                    }
                    break;
                case(2):
                    System.out.println("Introduzca el fragmento a buscar: ");
                    sc.nextLine();
                    String busca = sc.nextLine();
                    for (int i = 0; i < tamanho; i++) {
                        if (palabras[i].contains(busca)){
                            System.out.println(palabras[i].toLowerCase());
                        }
                    }
                    break;
                case(3):
                    System.out.println("Introduzca una longitud: ");
                    sc.nextLine();
                    int longitud = sc.nextInt();
                    for (int i = 0; i < tamanho; i++) {
                        if (palabras[i].length()>longitud){
                            System.out.println(palabras[i]);
                        }
                    }
                    break;
                case(4):
                    System.out.println("Introduzca una palabra");
                    sc.nextLine();
                    String sust = sc.nextLine();
                    int pos;
                    do {
                        System.out.println("Introduzca una posición (0 a 5)");
                        pos = sc.nextInt();
                    }while (pos<0 || pos>5);
                    palabras[pos]=sust;
                    break;
                default:
                    System.out.println("Número incorrecto");
                    break;
            }
        } while (opcion!=0);
    }
}
