package com.cesur.gestionalumnos.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

import com.cesur.gestionalumnos.model.Alumno;

public class AlumnoRepository {

    private Path ruta;

    public AlumnoRepository(Path ruta) {  
        this.ruta = ruta;  
    }  
  
    public void guardar(Alumno alumno) throws IOException {  

        String datos = (alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo());
        
        Files.createDirectories(ruta.getParent());

        try (BufferedWriter archivo = Files.newBufferedWriter(ruta,StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {

            archivo.newLine();
            archivo.write(datos);

        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }  
  
    public ArrayList<Alumno> obtenerTodos() throws IOException {  

        ArrayList<Alumno> listaAlumno = new ArrayList<>();
        
        if (Files.exists(ruta)) {

            try (BufferedReader reader2 = Files.newBufferedReader(ruta)) {
    
                String linea = reader2.readLine();
            
                while (linea != null) {

                    String[] campos = linea.split(";");

                    String nombre = campos[0];
                    int edad = Integer.parseInt(campos[1]);
                    String ciclo = campos[2];

                    Alumno alumno = new Alumno(nombre, edad, ciclo);
                    listaAlumno.add(alumno);

                    linea = reader2.readLine();
                }

            } catch (IOException e) {
                System.err.println("Error");
            }

        } else {
            return listaAlumno;
        }

        return listaAlumno;
    }

    public ArrayList<Alumno> buscarPorNombre(String nombre) throws IOException {

        ArrayList<Alumno> alumno = obtenerTodos();
        ArrayList<Alumno> coincidentes = new ArrayList<>();

        for (Alumno e : alumno) {

            String compare = e.getNombre();
            if (compare.toLowerCase().contains(nombre.toLowerCase())) {
                coincidentes.add(e);
            }   
        }
        
        return coincidentes;
    }

    public ArrayList<Alumno> buscarPorCiclo(String nombre) throws IOException {

        ArrayList<Alumno> alumno = obtenerTodos();
        ArrayList<Alumno> coincidentes = new ArrayList<>();

        for (Alumno e : alumno) {

            String compare = e.getCiclo();
            if (compare.toLowerCase().contains(nombre.toLowerCase())) {
                coincidentes.add(e);
            }   
        }
        
        return coincidentes;
    }

    public boolean eliminarPorNombre(String nombre) throws IOException {

        ArrayList<Alumno> alumnos = obtenerTodos();
        boolean cambio = false;

        for (int i = 0; i < alumnos.size(); i++) {
            if (alumnos.get(i).getNombre().equalsIgnoreCase(nombre)){
                alumnos.remove(i);
                cambio = true;
            }
            
        }

        if (cambio == false) {
            return cambio;
        }
            
        sobrescribirTodos(alumnos);   

        return cambio;
    }

    public void guardarTodos(ArrayList<Alumno> alumnos) throws IOException {

        for (Alumno i : alumnos) {

            guardar(i);

        } 

    }

    public void sobrescribirTodos(ArrayList<Alumno> alumnos) throws IOException {

        try (BufferedWriter writer = Files.newBufferedWriter(ruta,StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {

            for (int j = 0; j < alumnos.size(); j++) {

                String datos = (alumnos.get(j).getNombre() + ";" + alumnos.get(j).getEdad() + ";" + alumnos.get(j).getCiclo());

                writer.write(datos);

                if (j < alumnos.size()-1) {
                    writer.newLine();
                }
                
            }
                
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
