package view.console;

import java.util.Scanner;

public class VisitaMedicaConsoleView {
    private Scanner scanner = new Scanner(System.in);

    public int demanarIdVisita() {
        System.out.print("Introdueix ID de visita: ");
        return scanner.nextInt();
    }

    public String demanarNomPacient() {
        System.out.print("Introdueix nom del pacient: ");
        scanner.nextLine();
        return scanner.nextLine();
    }

    public String demanarNomMetge() {
        System.out.print("Introdueix nom del metge: ");
        return scanner.nextLine();
    }

    public String demanarData() {
        System.out.print("Introdueix data (YYYY-MM-DD): ");
        return scanner.nextLine();
    }

    public String demanarDiagnostic() {
        System.out.print("Introdueix diagnòstic: ");
        return scanner.nextLine();
    }

    public void mostrarMissatge(String missatge) {
        System.out.println(missatge);
    }
}