package com.cesur.gestionalumnos;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.cesur.gestionalumnos.model.Alumno;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;
import com.cesur.gestionalumnos.repository.AlumnoRepository;
import com.cesur.gestionalumnos.service.AlumnoService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Path ruta = Path.of("datos","alumno.txt");

        AlumnoRepository repository = new AlumnoRepository(ruta);
        AlumnoJsonRepository jsonRepository = new AlumnoJsonRepository();
        AlumnoService service = new AlumnoService(repository,jsonRepository);

        int option = 0;
        do {
        System.out.println(
            "\n===== GESTION DE ALUMNOS =====\n" +
            "\n1. Registrar alumno\n" +
            "2. Mostrar alumnos\n" +
            "3. Buscar alumno\n" +
            "4. Eliminar alumno\n" +
            "5. Exportar alumnos a JSON\n" +
            "6. Importar alumnos desde JSON\n" +
            "7. Buscar alumnos por ciclo formativo\n" +
            "8. Modificar datos de alumno\n" +
            "9. Exportar alumnos de un ciclo a JSON\n" +
            "10. Mostrar estadisticas\n" +
            "11. Salir\n" +
            "\nSelecciona una opcion: ");
        
        option = sc.nextInt();
        sc.nextLine();
        if (option > 11) {
            System.out.println("Opcion no disponible: Seleccione una opción disponible");
            continue;
        }
        //variables usadas + de una vez
        String nombre = "";
        int edad = 0;
        String ciclo = "";
        Path rutaJson;
        String nombreArchivo;

        switch(option) {
            case 1:
                System.out.println("Introduce el nombre");
                nombre = sc.nextLine();
                System.out.println("Introduce la edad");
                edad = sc.nextInt();
                sc.nextLine();
                System.out.println("Introduce el ciclo");
                ciclo = sc.nextLine();
                try {
                    service.registrarAlumno(nombre, edad, ciclo);
                    System.out.println("Se ha registrado al alumno " + nombre + " correctamente.");
                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;
            case 2:
                try{
                    List<Alumno> nova = service.listarAlumnos();
                    if (nova.isEmpty() || nova == null) {
                        System.err.println("Error: La lista esta vacía");
                    } else {
                        for (Alumno i : nova) {
                            System.out.println(i.toString());
                        }
                    }

                } catch (IOException e ) {
                    e.printStackTrace();
                }
                break;
            case 3:
                System.out.println("A que alumno deseas buscar? (introducir nombre): ");
                nombre = sc.nextLine();
                try {
                    List<Alumno> alumnoBusqueda = service.buscarPorNombre(nombre);

                    if (alumnoBusqueda.isEmpty() || alumnoBusqueda == null) {
                        System.err.println("No se encuentran coincidencias");
                    } else {
                        for (Alumno j : alumnoBusqueda) {
                            System.out.println(j.toString());
                        }
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;

            case 4:
                System.out.println("A que alumno deseas eliminar de la lista? (introducir nombre): ");
                nombre= sc.nextLine();
                try {

                    boolean delete = service.eliminarPorNombre(nombre);
                    
                    if (delete == true) {
                        System.out.println("Se ha eliminado al alumno " + nombre + " correctamente ");
                    } else if (delete == false) {
                        System.out.println("No se ha encontrado al alumno " + nombre);
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;

            case 5:
                System.out.println("Introduce la ruta del archivo JSON: ");
                nombreArchivo = sc.nextLine();
                rutaJson = Path.of(nombreArchivo);
                try {

                    service.exportarAlumnos(rutaJson);
                    System.out.println("Alumnos exportados correctamente");

                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;
            case 6:
                System.out.println(
                    "\n===== IMPORTAR ALUMNOS =====\n" +
                    "\n" +
                    "1. Añadir alumnos a los existentes\n" +
                    "2. Reemplazar todos los alumnos\n" +
                    "3. Cancelar\n" +
                    "\nSelecciona una opcion: "
                );
                int opt2 = sc.nextInt();
                sc.nextLine();
                switch(opt2) {
                    case 1:
                        System.out.println("Introduce la ruta del archivo JSON: ");
                        nombreArchivo = sc.nextLine();
                        rutaJson = Path.of(nombreArchivo);
                        try {
                            service.importarAlumnos(rutaJson);
                            System.out.println("Se importaron correctamente los alumnos existentes");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        break;
                    case 2:
                        System.out.println("Introduce la ruta del archivo JSON: ");
                        nombreArchivo = sc.nextLine();
                        rutaJson = Path.of(nombreArchivo);
                        System.out.println(
                            "ATENCION: Se reemplazarán todos los alumnos existentes.\n" +
                            "¿Deseas continuar? (S/N): "
                        );
                        String confirmacion = sc.nextLine();
                        if (confirmacion.equals("S")) {

                            try {

                                service.importarYReemplazarAlumnos(rutaJson);
                                System.out.println("Alumnos reemplazados e importados correctamente");

                            } catch (IOException e) {
                                e.printStackTrace();
                            }

                        } else if (confirmacion.equals("N")) {
                            System.out.println("Operación cancelada");
                        }
                        break;
                    case 3:    
                        System.out.println("Operación cancelada");
                        break;
                }
                break;

            case 7:
                System.out.println("Introduce el ciclo formativo: ");
                ciclo = sc.nextLine();
                try {

                    ArrayList<Alumno> alumnos = service.listarAlumnos();
                    for (Alumno i : alumnos) {
                        if (ciclo.equals(i.getCiclo())) {
                            System.out.println(i);
                        }
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;

            case 8:
                System.out.println("Introduce el nombre: ");
                nombre = sc.nextLine();
                try {  
                    ArrayList<Alumno> alumnos = service.listarAlumnos();
                    for (Alumno i : alumnos) {
                        if (nombre.toLowerCase().equals(i.getNombre().toLowerCase())) {
                            System.out.println(i);
                            System.out.println("Que quieres cambiar?");
                            String opt = sc.nextLine();
                            String nova = "";
                            if (opt.toLowerCase().equals("nombre")){
                                System.out.println("Introduce el nuevo nombre: ");
                                nova = sc.nextLine();
                                i.setNombre(nova);
                            } else if (opt.toLowerCase().equals("edad")){
                                i.setEdad(Integer.parseInt(nova));
                            } else if (opt.toLowerCase().equals("ciclo")){
                                i.setCiclo(nova);
                            }
                            System.out.println("Resultado: " + i);
                            break;
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;

            case 9:
                System.out.println("Introduce el ciclo formativo: ");
                ciclo = sc.nextLine();
                System.out.println("Introduce la ruta del archivo JSON: ");
                nombreArchivo = sc.nextLine();
                rutaJson = Path.of(nombreArchivo);
                try {
                    service.exportarPorCiclo(rutaJson, ciclo);
                } catch (Exception e) {
                    e.printStackTrace();
                } 
                System.out.println("Alumnos exportados correctamente");
                break;

            case 10:
                try {
                    List<Alumno> alumnos = service.listarAlumnos();
                    int size = alumnos.size();
                    if (size == 0) {
                        System.out.println("No existen alumnos registrados");
                        break;
                    }
                    float edadMedia = 0;
                    int edadMax = 0;
                    int edadMin = 0;
                    String alumnoMax = "";
                    String alumnoMin = "";
                    for (Alumno i : alumnos) {
                        int edadAl = i.getEdad();
                        if (edadMedia == 0) {
                            edadMax = edadAl;
                            edadMin = edadAl;
                        }
                        edadMedia += edadAl;
                        if (edadAl > edadMax) {
                            edadMax = edadAl;
                            alumnoMax = i.toString();
                        }
                        if (i.getEdad() < edadMin) {
                            edadMin = edadAl;
                            alumnoMin = i.toString();
                        }
                    }
                    System.out.println(
                        "\nTotal de alumnos: " + size +
                        "\nEdad media: " + (float)(edadMedia/size) +
                        "\n" +
                        "\nAlumno de mayor edad:" +
                        "\n" + alumnoMax +
                        "\n" +
                        "\nAlumno de menor edad:" +
                        "\n" + alumnoMin
                    );

                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;

            case 11:
                System.out.println("¡Hasta la próxima!");
                break;

        }
        } while (option != 11);
    }   
    
}
