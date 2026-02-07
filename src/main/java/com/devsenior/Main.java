package com.devsenior;

import java.util.Scanner;

import com.devsenior.service.TareaService;

public class Main {
    public static void main(String[] args) {
        TareaService service = new TareaService();

        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.print("""
                ---- GESTOR DE TAREAS ----
                1. Agregar tarea
                2. Listar tareas
                3. Completar tarea
                4. Eliminar tarea
                5. Salir
                Ingrese una opción: 
                    """);
                opcion = sc.nextInt();
                sc.nextLine(); // Limpiar buffer
                
                switch (opcion) {
                    case 1:
                         System.out.print("ID de la tarea: ");
                         int id = sc.nextInt();
                         sc.nextLine(); // Limpiar buffer
                         System.out.print("Descripción de la tarea: "); 
                         String desc = sc.nextLine();
                         service.agregarTarea(id, desc);                     
                        break;
                    case 2:
                        service.listarTarea().forEach(System.out::println);
                        break;
                    case 3:
                        System.out.print("ID de la tarea a completar: ");
                        service.completarTarea(sc.nextInt());
                        break;
                    case 4:
                        System.out.print("ID de la tarea a eliminar: ");
                        service.eliminarTarea(sc.nextInt());
                        break;
                }
        } while (opcion != 5);
        System.out.println("Saliendo del programa...");
        sc.close();
    }
}