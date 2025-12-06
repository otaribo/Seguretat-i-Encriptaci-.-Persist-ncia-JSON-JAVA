package controller;

import model.domain.VisitaMedica;
import model.service.VisitaMedicaService;
import model.repository.VisitaMedicaRepository;
import view.console.VisitaMedicaConsoleView;

import java.io.IOException;

public class VisitaMedicaController {
    private VisitaMedicaService service = new VisitaMedicaService();
    private VisitaMedicaRepository repository = new VisitaMedicaRepository();
    private VisitaMedicaConsoleView view = new VisitaMedicaConsoleView();

    public void crearVisitaMedica() {
        try {
            System.out.println("\n--- CREAR NOVA VISITA MÈDICA ---");
            int id = view.demanarIdVisita();
            String pacient = view.demanarNomPacient();
            String metge = view.demanarNomMetge();
            String data = view.demanarData();
            String diagnostic = view.demanarDiagnostic();

            VisitaMedica visita = service.crearVisitaMedica(id, pacient, metge, data, diagnostic);
            
            service.mostrarVisitaEncriptada(visita);
            service.mostrarVisitaDesencriptada(visita);

            repository.guardarVisitaJSON(visita);
            view.mostrarMissatge("\nVisita mèdica creada i guardada correctament.");

        } catch (Exception e) {
            view.mostrarMissatge("Error: " + e.getMessage());
        }
    }

    public void cargarVisitaMedica() {
        try {
            System.out.println("\n--- CARREGAR VISITA DES DE FITXER JSON ---");
            VisitaMedica visita = repository.cargarVisitaJSON();
            
            if (visita != null) {
                System.out.println("\n Visita mèdica carregada correctament:");
                System.out.println("ID: " + visita.getIdVisita());
                System.out.println("Pacient: " + visita.getNomPacient());
                System.out.println("Metge: " + visita.getNomMetge());
                System.out.println("Fecha: " + visita.getData());
                System.out.println("Diagnóstic: " + visita.getDiagnostic());
                System.out.println("\n--- ENCRIPTACIÓ DE DADES CARREGADES ---");
                service.mostrarVisitaEncriptada(visita);
            } else {
                view.mostrarMissatge("No s'ha trobat cap visita mèdica per carregar.");
            }
            
        } catch (IOException e) {
            view.mostrarMissatge("Error al carregar visita: " + e.getMessage());
            System.out.println("Assegura't d'haver creat una visita primer (Opció 1).");
        } catch (Exception e) {
            view.mostrarMissatge("Error: " + e.getMessage());
        }
    }
}