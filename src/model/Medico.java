package model;

public class Medico extends Usuario {

    private String especialidad;
    private short aniosExperiencia;

    public Medico() {
    }

    public Medico(
            char dvRut,
            int numRut,
            String primerNombre,
            String segundoNombre,
            String apellidoPaterno,
            String apellidoMaterno,
            String especialidad,
            short aniosExperiencia) {
        super(dvRut, numRut, primerNombre, segundoNombre, apellidoPaterno, apellidoMaterno);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    public Medico(
            int idPersona,
            char dvRut,
            int numRut,
            String primerNombre,
            String segundoNombre,
            String apellidoPaterno,
            String apellidoMaterno,
            String especialidad,
            short aniosExperiencia) {
        super(idPersona, dvRut, numRut, primerNombre, segundoNombre, apellidoPaterno, apellidoMaterno);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public short getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(short aniosExperiencia) {
        if (aniosExperiencia > 0 && aniosExperiencia < 60) {
            this.aniosExperiencia = aniosExperiencia;
        } else {
            throw new IllegalArgumentException("ERROR: Los años de experiencia no están dentro del rango permitido.");
        }
    }

    @Override
    public String toString() {
        return "Medico{" +
                "especialidad='" + especialidad + '\'' +
                ", aniosExperiencia=" + aniosExperiencia + '\'' +
                super.toString() +
                '}';
    }
}
