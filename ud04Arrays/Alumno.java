public class Alumno {
    private String nombre;
    private double nota;

    public Alumno(String nombre){

        this.nombre = nombre;
        this.nota = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNota(){
        return nota;

    }

    public void setNota(double nota){
        this.nota = nota;
    }
}
