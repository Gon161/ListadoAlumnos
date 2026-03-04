public class Alumno {
    private String nombre;
    private String matricula;
    private float promedio;

    public Alumno() {
    }

    public Alumno(String nombre, String matricula, float promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public float getPromedio() {
        return promedio;
    }

    public void setPromedio(float promedio) {
        this.promedio = promedio;
    }
    public void mostrarInformacion(){
        System.out.println("Hola soy el alumno "+this.nombre+" con matricula "
                +this.matricula+" y tengo un premedio "+this.promedio);
    }
}
