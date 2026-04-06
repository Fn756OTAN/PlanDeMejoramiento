package plataforma;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Clase principal del sistema de gestión de personas en la plataforma educativa.
 * Usa polimorfismo con un único HashMap<String, Persona> para almacenar
 * tanto Estudiantes como Instructores.
 */
public class Main {

    // Estructura de datos única gracias al polimorfismo
    private static final Map<String, Persona> personas = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("\n  ╔═══════════════════════════════════════════╗");
        System.out.println("  ║   PLATAFORMA DE GESTIÓN DE CURSOS EN LÍNEA ║");
        System.out.println("  ╚═══════════════════════════════════════════╝\n");

        boolean ejecutando = true;
        while (ejecutando) {
            mostrarMenu();
            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1" -> registrarEstudiante();
                case "2" -> registrarInstructor();
                case "3" -> consultarPersona();
                case "4" -> listarPersonas();
                case "5" -> {
                    System.out.println("\n  Hasta luego. ¡Buena suerte en tu aprendizaje!\n");
                    ejecutando = false;
                }
                default -> System.out.println("\n  ⚠  Opción no válida. Ingrese un número del 1 al 5.\n");
            }
        }
        scanner.close();
    }

    // ─── Menú ────────────────────────────────────────────────────────────────

    private static void mostrarMenu() {
        System.out.println("  ┌─────────────────────────────────┐");
        System.out.println("  │           MENÚ PRINCIPAL        │");
        System.out.println("  ├─────────────────────────────────┤");
        System.out.println("  │  1. Registrar Estudiante        │");
        System.out.println("  │  2. Registrar Instructor        │");
        System.out.println("  │  3. Consultar persona por ID    │");
        System.out.println("  │  4. Listar todas las personas   │");
        System.out.println("  │  5. Salir                       │");
        System.out.println("  └─────────────────────────────────┘");
        System.out.print("  Seleccione una opción: ");
    }

    // ─── Registros ───────────────────────────────────────────────────────────

    private static void registrarEstudiante() {
        System.out.println("\n  --- REGISTRO DE ESTUDIANTE ---");
        try {
            String nombre = leerCampo("  Nombre         : ");
            String id     = leerIdentificacionUnica();
            String correo = leerCorreo();
            String curso  = leerCampo("  Curso inscrito : ");

            Estudiante e = new Estudiante(nombre, id, correo, curso);
            personas.put(id, e);
            System.out.println("\n  ✔  Estudiante registrado exitosamente.\n");
        } catch (IllegalArgumentException ex) {
            System.out.println("\n  ✖  Error: " + ex.getMessage() + "\n");
        }
    }

    private static void registrarInstructor() {
        System.out.println("\n  --- REGISTRO DE INSTRUCTOR ---");
        try {
            String nombre       = leerCampo("  Nombre         : ");
            String id           = leerIdentificacionUnica();
            String correo       = leerCorreo();
            String especialidad = leerCampo("  Especialidad   : ");

            Instructor inst = new Instructor(nombre, id, correo, especialidad);
            personas.put(id, inst);
            System.out.println("\n  ✔  Instructor registrado exitosamente.\n");
        } catch (IllegalArgumentException ex) {
            System.out.println("\n  ✖  Error: " + ex.getMessage() + "\n");
        }
    }

    // ─── Consultas ────────────────────────────────────────────────────────────

    private static void consultarPersona() {
        System.out.println("\n  --- CONSULTA POR IDENTIFICACIÓN ---");
        System.out.print("  Ingrese la identificación: ");
        String id = scanner.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("\n  ⚠  La identificación no puede estar vacía.\n");
            return;
        }

        Persona p = personas.get(id);
        if (p == null) {
            System.out.println("\n  ⚠  No se encontró ninguna persona con ID: " + id + "\n");
        } else {
            System.out.println();
            p.mostrarInformacion();   // Polimorfismo en acción
            System.out.println();
        }
    }

    private static void listarPersonas() {
        System.out.println("\n  --- LISTA DE PERSONAS REGISTRADAS ---");
        if (personas.isEmpty()) {
            System.out.println("  No hay personas registradas aún.\n");
            return;
        }

        int totalEstudiantes  = 0;
        int totalInstructores = 0;

        for (Persona p : personas.values()) {
            System.out.println();
            p.mostrarInformacion();
            if (p instanceof Estudiante)  totalEstudiantes++;
            if (p instanceof Instructor) totalInstructores++;
        }

        System.out.println();
        System.out.println("  Resumen: " + personas.size() + " persona(s) | "
                + totalEstudiantes + " estudiante(s) | "
                + totalInstructores + " instructor(es)\n");
    }

    // ─── Utilidades de entrada ────────────────────────────────────────────────

    /**
     * Lee un campo de texto obligatorio. Repite hasta obtener un valor no vacío.
     */
    private static String leerCampo(String etiqueta) {
        String valor;
        do {
            System.out.print(etiqueta);
            valor = scanner.nextLine().trim();
            if (valor.isEmpty()) {
                System.out.println("  ⚠  Este campo es obligatorio. Intente de nuevo.");
            }
        } while (valor.isEmpty());
        return valor;
    }

    /**
     * Lee una identificación y valida que no exista ya en el sistema.
     */
    private static String leerIdentificacionUnica() {
        String id;
        do {
            System.out.print("  Identificación  : ");
            id = scanner.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println("  ⚠  La identificación es obligatoria.");
            } else if (personas.containsKey(id)) {
                System.out.println("  ⚠  Ya existe una persona con esa identificación. Use otra.");
                id = "";
            }
        } while (id.isEmpty());
        return id;
    }

    /**
     * Lee y valida un correo electrónico (debe contener '@' y al menos un '.').
     */
    private static String leerCorreo() {
        String correo;
        do {
            System.out.print("  Correo          : ");
            correo = scanner.nextLine().trim();
            if (!esCorreoValido(correo)) {
                System.out.println("  ⚠  Correo no válido. Debe contener '@' y un dominio (ej: usuario@mail.com).");
                correo = "";
            }
        } while (correo.isEmpty());
        return correo;
    }

    private static boolean esCorreoValido(String correo) {
        if (correo == null || correo.isEmpty()) return false;
        int arroba = correo.indexOf('@');
        if (arroba < 1) return false;
        String dominio = correo.substring(arroba + 1);
        return dominio.contains(".") && dominio.length() > 2;
    }
}
