package org.example;

import java.util.Date;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("==============================");
        System.out.println("**BIENVENIDO A TIZA IA (CLI)**");
        System.out.println("==============================");

        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\nSeleccione una opción:");
            System.out.println("1. Consultas");
            System.out.println("2. Suscripciones");
            System.out.println("3. Usuarios");
            System.out.println("4. Salir");
            System.out.print("Ingrese su opción: ");

            option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Ha seleccionado Consultas.");
                    // Lógica para Consultas
                    break;
                case 2:
                    System.out.println("Ha seleccionado Suscripciones.");
                    // Lógica para Suscripciones
                    usuario[] usuarios = new usuario[10];
                    suscripcion[] suscripciones = new suscripcion[10];

                    // Ejemplo de inicialización de usuarios y suscripciones
                    for (int i = 0; i < 10; i++) {
                        usuarios[i] = new usuario("Usuario" + i, "Institucion" + i, "Contraseña" + i, "Cedula" + i);
                        suscripciones[i] = new suscripcion(
                                usuarios[i],
                                i % 2 == 0 ? "Premium" : "Básica",
                                i % 2 == 0 ? 100 : 20,
                                new Date(),
                                new Date(System.currentTimeMillis() + 86400000L * 30) // Fecha fin 30 días después
                        );
                    }

                    // Mostrar las suscripciones
                    for (suscripcion suscripcion : suscripciones) {
                        System.out.println(suscripcion);
                    }
                    break;
                case 3:
                    System.out.println("Ha seleccionado Usuarios.");
                    // Lógica para Usuarios


                    do {
                        Scanner scanner1 = new Scanner(System.in);
                        System.out.println("Ingrese Nombre de Usuario");
                        String nombreEntrada = scanner1.nextLine();
                        System.out.println("Ingrese Cedula de Usuario");
                        String cedulaEntrada = scanner1.nextLine();
                        System.out.println("Ingrese Institucion de Usuario");
                        String instEntrada = scanner1.nextLine();
                        System.out.println("Ingrese Contraseña de Usuario");
                        String contrasenaEntrada = scanner1.nextLine();


                        usuario usuarioEntrada = new usuario(nombreEntrada, instEntrada, contrasenaEntrada, cedulaEntrada);

                        System.out.println("*****usuario creado******\n nombre " + usuarioEntrada.nombre
                                + " institucion:" + usuarioEntrada.institucion
                                + " contraseña: " + usuarioEntrada.contraseña
                                + " cedula: " + usuarioEntrada.cedula);


                        int[] arreglo = new int[5];
                        //usuario[] usuarios = new usuario[2];
                        //usuarios[0] = usuarioEntrada;
                        //System.out.println(usuarios[0].nombre);
                    }while(option != 4);

                    //Creacion de un usuario con datos por parametro de entrada
                    /*
                    usuario usuario1 = new
                            usuario(
                                    "Juan Jose",
                            "Ucaldas",
                            "30",
                            "104567899");
                    System.out.println("usuario creado: nombre " + usuario1.nombre + " institucion:" + usuario1.institucion + " contraseña: " + usuario1.contraseña + " cedula: " + usuario1.cedula);
                    */
                    break;

                case 4:
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        } while (option != 4);

        scanner.close();
    }
}