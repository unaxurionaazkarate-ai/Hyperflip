package hypeflip.view;

import java.util.Scanner;

import hypeflip.controller.TiendaController;

public class VistaConsola {
    private final TiendaController controlador;

    private final Scanner scanner;

    public VistaConsola(TiendaController controlador, Scanner scanner) {
        this.controlador = controlador;
        this.scanner = scanner;
    }

    //Métodos auxiliares  para leer de forma más segura
    private String leerTexto(String mensaje){
        String texto;
        do{
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
        }while(texto.isEmpty());
        return texto;
    }

    private int leerEntero(String mensaje){
        System.out.print(mensaje);
        while(!scanner.hasNextInt()){
            System.out.print("Debe ser un número entero. "+ mensaje);
            scanner.nextLine();

        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;

    }
}
