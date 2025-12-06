package model.repository;

import model.domain.VisitaMedica;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;

public class VisitaMedicaRepository {
    private static final String FILE_PATH = "visites/visita.json";
    private Gson gson;

    public VisitaMedicaRepository() {
        gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
    }

    public void guardarVisitaJSON(VisitaMedica visita) throws IOException {
        String json = gson.toJson(visita);
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            writer.write(json);
            System.out.println("Arxiu guardat en: " + new File(FILE_PATH).getAbsolutePath());
        }
    }

    public VisitaMedica cargarVisitaJSON() throws IOException {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("No existeix l'arxiu: " + FILE_PATH);
            return null;
        }
        
        try (FileReader reader = new FileReader(FILE_PATH)) {
            VisitaMedica visita = gson.fromJson(reader, VisitaMedica.class);
            System.out.println("Visita cargada desde: " + file.getAbsolutePath());
            return visita;
        }
    }
}