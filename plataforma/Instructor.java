package plataforma;

/**
 * Representa a un instructor de la plataforma.
 * Hereda de Persona y agrega el atributo especialidad.
 */
public class Instructor extends Persona {

    private String especialidad;

    public Instructor(String nombre, String identificacion, String correo, String especialidad) {
        super(nombre, identificacion, correo);
        setEspecialidad(especialidad);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║        INFORMACIÓN INSTRUCTOR    ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("  Nombre         : " + nombre);
        System.out.println("  Identificación : " + identificacion);
        System.out.println("  Correo         : " + correo);
        System.out.println("  Especialidad   : " + especialidad);
        System.out.println("╚══════════════════════════════════╝");
    }

    public String getEspecialidad() { return especialidad; }

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad no puede estar vacía.");
        }
        this.especialidad = especialidad.trim();
    }
}
