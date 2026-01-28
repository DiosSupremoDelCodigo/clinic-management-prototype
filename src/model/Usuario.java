
package model;

/**
 * @author Succi
 */

public abstract class Usuario {

    protected int idPersona;
    protected char dvRut;
    protected int numRut;
    protected String primerNombre;
    protected String segundoNombre;
    protected String apellidoPaterno;
    protected String apellidoMaterno;

    public Usuario() {
    }

    public Usuario(
            char dvRut,
            int numRut,
            String primerNombre,
            String segundoNombre,
            String apellidoPaterno,
            String apellidoMaterno) {
        setDvRut(dvRut);
        setNumRut(numRut);
        setPrimerNombre(primerNombre);
        this.segundoNombre = segundoNombre;
        setApellidoPaterno(apellidoPaterno);
        setApellidoMaterno(apellidoMaterno);
    }

    public Usuario(
            int idPersona,
            char dvRut,
            int numRut,
            String primerNombre,
            String segundoNombre,
            String apellidoPaterno,
            String apellidoMaterno) {
        this.idPersona = idPersona;
        setDvRut(dvRut);
        setNumRut(numRut);
        setPrimerNombre(primerNombre);
        this.segundoNombre = segundoNombre;
        setApellidoPaterno(apellidoPaterno);
        setApellidoMaterno(apellidoMaterno);
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public char getDvRut() {
        return dvRut;
    }

    public void setDvRut(char dvRut) {
        char[] digitosValidos = {'1', '2', '3', '4', '5', '6', '7', '8', '9', 'K'};
        for (char digitoVerificador : digitosValidos) {
            if (dvRut == digitoVerificador) {
                this.dvRut = dvRut;
                return;
            }
        } throw new IllegalArgumentException("Digito verificador incorrecto");
    }

    public int getNumRut() {
        return numRut;
    }

    public void setNumRut(int numRut) {
        if (numRut > 9_000_000 && numRut < 30_000_000) {
            this.numRut = numRut;
        } else {
            throw new IllegalArgumentException("numRut invalido.");
        }
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        if (primerNombre == null || primerNombre.isBlank()) {
            throw new IllegalArgumentException("primerNombre invalido");
        } else {
            this.primerNombre = primerNombre;
        }
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        if (primerNombre == null || segundoNombre.isBlank()) {
            throw new IllegalArgumentException("segundoNombre invalido");
        }
            this.segundoNombre = segundoNombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        if (apellidoPaterno == null || apellidoPaterno.isBlank()) {
            throw new IllegalArgumentException("apellidoPaterno invalido");
        } else {
            this.apellidoPaterno = apellidoPaterno;
        }
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        if (apellidoMaterno == null || apellidoMaterno.isBlank()) {
            throw new IllegalArgumentException("apellidoMaterno invalido");
        } else {
            this.apellidoMaterno = apellidoMaterno;
        }
    }

    @Override
    public String toString() {
        return "Persona{" +
                "idPersona=" + idPersona +
                ", dvRut=" + dvRut +
                ", numRut=" + numRut +
                ", primerNombre='" + primerNombre + '\'' +
                ", segundoNombre='" + segundoNombre + '\'' +
                ", apellidoPaterno='" + apellidoPaterno + '\'' +
                ", apellidoMaterno='" + apellidoMaterno + '\'' +
                '}';
    }

}
