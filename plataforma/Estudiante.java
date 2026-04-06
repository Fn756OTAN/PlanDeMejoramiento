package plataforma;

/**
 * Representa a un estudiante registrado en la plataforma.
 * Hereda de Persona y agrega el atributo cursoInscrito.
 */
public class Estudiante extends Persona {

    private String cursoInscrito;

    public Estudiante(String nombre, String identificacion, String correo, String cursoInscrito) {
        super(nombre, identificacion, correo);
        setCursoInscrito(cursoInscrito);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║         INFORMACIÓN ESTUDIANTE   ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("  Nombre         : " + nombre);
        System.out.println("  Identificación : " + identificacion);
        System.out.println("  Correo         : " + correo);
        System.out.println("  Curso inscrito : " + cursoInscrito);
        System.out.println("╚══════════════════════════════════╝");
    }

    public String getCursoInscrito() { return cursoInscrito; }

    public void setCursoInscrito(String cursoInscrito) {
        if (cursoInscrito == null || cursoInscrito.trim().isEmpty()) {
            throw new IllegalArgumentException("El curso inscrito no puede estar vacío.");
        }
        this.cursoInscrito = cursoInscrito.trim();
    }
}
