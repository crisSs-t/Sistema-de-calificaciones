package com.cesur.gestionalumnos.repository;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

import com.cesur.gestionalumnos.model.Alumno;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

public class AlumnoJsonRepository {
    
    private ObjectMapper mapper;

    public AlumnoJsonRepository() {
        this.mapper = new ObjectMapper();
    }

    public ArrayList<Alumno> leer(Path ruta) throws IOException {

        ArrayList<Alumno> alumnos = mapper.readValue(ruta.toFile(), new TypeReference<ArrayList<Alumno>>(){});

        return alumnos;
    }

    public void escribir(Path ruta, ArrayList<Alumno> alumnos) throws IOException {

        mapper.writerWithDefaultPrettyPrinter().writeValue(ruta.toFile(),alumnos);

    }
    
}
