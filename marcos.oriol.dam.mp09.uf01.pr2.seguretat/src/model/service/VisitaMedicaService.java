package model.service;

import model.domain.VisitaMedica;
import security.*;

public class VisitaMedicaService {

    public VisitaMedica crearVisitaMedica(int idVisita, String nomPacient, String nomMetge, String data, String diagnostic) throws Exception {
        if (nomPacient == null || nomPacient.trim().isEmpty() ||
            nomMetge == null || nomMetge.trim().isEmpty() ||
            data == null || data.trim().isEmpty() ||
            diagnostic == null || diagnostic.trim().isEmpty()) {
            throw new IllegalArgumentException("Tots els camps han d'estar informats");
        }
        validarFormatData(data);

        // Encriptar MD5
        String nomPacientMD5 = MD5Encryption.encrypt(nomPacient);
        String diagnosticMD5 = MD5Encryption.encrypt(diagnostic);

        // Encriptar SHA256
        String nomPacientSHA256 = SHA256Encryption.encrypt(nomPacient);
        String diagnosticSHA256 = SHA256Encryption.encrypt(diagnostic);

        // Encriptar AES
        String nomPacientAES = AESEncryption.encrypt(nomPacient);
        String diagnosticAES = AESEncryption.encrypt(diagnostic);



        System.out.println("=== Encriptación ===");
        System.out.println("Nom Pacient MD5: " + nomPacientMD5);
        System.out.println("Diagnostic MD5: " + diagnosticMD5);
        System.out.println("Nom Pacient SHA256: " + nomPacientSHA256);
        System.out.println("Diagnostic SHA256: " + diagnosticSHA256);
        System.out.println("Nom Pacient AES: " + nomPacientAES);
        System.out.println("Diagnostic AES: " + diagnosticAES);

        VisitaMedica visita = new VisitaMedica(idVisita, nomPacient, nomMetge, data, diagnostic);
        return visita;
    }

    private void validarFormatData(String data) {
        if (!data.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException("\u001B[31m" + "Format de data invàlid. Utilitza YYYY-MM-DD" + "\u001B[0m");
        }
    }


    public void mostrarVisitaEncriptada(VisitaMedica visita) throws Exception {
        System.out.println("=== Visita Medica (Encriptada) ===");
        System.out.println("ID: " + visita.getIdVisita());
        System.out.println("Pacient (AES): " + AESEncryption.encrypt(visita.getNomPacient()));
        System.out.println("Metge: " + visita.getNomMetge());
        System.out.println("Data: " + visita.getData());
        System.out.println("Diagnòstic (AES): " + AESEncryption.encrypt(visita.getDiagnostic()));
    }

    public void mostrarVisitaDesencriptada(VisitaMedica visita) throws Exception {
        System.out.println("=== Visita Medica (Desencriptada) ===");
        System.out.println("ID: " + visita.getIdVisita());
        System.out.println("Pacient: " + visita.getNomPacient());
        System.out.println("Metge: " + visita.getNomMetge());
        System.out.println("Data: " + visita.getData());
        System.out.println("Diagnòstic: " + visita.getDiagnostic());
    }
}