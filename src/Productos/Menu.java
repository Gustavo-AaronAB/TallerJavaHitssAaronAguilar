package Productos;

import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {
        
    //variable
        Scanner teclado = new Scanner(System.in);
        int opcion;
        
     
        // Menu 
        
        do {            
            System.out.println("==== Menu ====");
            System.out.println("1. Actualizar: ");
            System.out.println("2. Eliminar: ");
            System.out.println("3. Crear: ");
            System.out.println("4. Listas: ");
            System.out.println("5. Salir: ");
            
            System.out.print("Seleccione una opcion, por favor: ");
            opcion = teclado.nextInt();
         // procesos 
         
            switch (opcion) {
                case 1 -> System.out.println("Usuario Actualizado correctamente. ");
                    
                   case 2 -> System.out.println("Usuario Eliminado correctamente. ");
                    
                    case 3 -> System.out.println("Usuario Creado correctamente. ");
                    
                     case 4 -> System.out.println("Lista de Usuarios. ");
                    
                    case 5 -> System.out.println("Salir. ");
                    
                default -> System.out.println("Opcion Invalida");
            }
            
        } while (opcion != 5);
        
        teclado.close();
        
    }
    
}
