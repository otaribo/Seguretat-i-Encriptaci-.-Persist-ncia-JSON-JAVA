package app;

import controller.VisitaMedicaController;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VisitaMedicaController controller = new VisitaMedicaController();
        
        boolean salir = false;
        
        while (!salir) {
            System.out.println("\n=== SISTEMA DE VISITES MEDIQUES ===");
            System.out.println("1. Crear una nova visita mèdica");
            System.out.println("2. Carregar una visita mèdica des de JSON");
            System.out.println("3. Sortir");
            System.out.print("Selecciona una opció: ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1:
                    System.out.println("\n--- CREAR NOVA VISITA ---");
                    controller.crearVisitaMedica();
                    break;
                case 2:
                    System.out.println("\n--- CARREGAR VISITA DES DE JSON ---");
                    controller.cargarVisitaMedica();
                    break;
                case 3:
                    salir = true;
                    System.out.println("Sortint del sistema...");
                    break;
                default:
                    System.out.println("Opció no vàlida. Intenta-ho de nou.");
            }
        }
        
        scanner.close();
    }
}