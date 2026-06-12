package dam.aad.examsimulation;


import dam.aad.examsimulation.service.Service;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Service service = new Service();

        System.out.println("Escriba el mensaje que quiere codificar: ");
        String mensajeACodificar = sc.nextLine();
        if(service.guardarMensajeCodificado(mensajeACodificar)){
            System.out.println("Mensaje codificado correctamente");
            System.out.println("Mostrando los mensajes codificados: ");
            service.mostrarMensajesCodificados();
        }else{
            System.out.println("El mensaje no se puede codificar");
        }

        sc.close();
        System.exit(0);



    }
}