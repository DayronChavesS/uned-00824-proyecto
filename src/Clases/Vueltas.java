//Paquete al que pertenece la clase
package Clases;

//Se abre la subclase Vueltas, subclase de Atleta y Persona.
public class Vueltas extends Atleta
{
    //Se declaran los atributos propios de la subclase. (también hay atributos heredados)
    private String Fecha_Practica;
    private int Numero_Vuelta;
    private int Minutos;
    private int Segundos;
    
    //Constructor que exige TODOS los datos.
    public Vueltas(String Fecha_Practica, int Numero_Vuelta, int Minutos, int Segundos, int ID_Atleta, String Nivel, String N_Identificacion, String Nombre, String Apellido, String Sexo, String Edad, String Fecha_Nacimiento) {
        super(ID_Atleta, Nivel, N_Identificacion, Nombre, Apellido, Sexo, Edad, Fecha_Nacimiento);
        this.Fecha_Practica = Fecha_Practica;
        this.Numero_Vuelta = Numero_Vuelta;
        this.Minutos = Minutos;
        this.Segundos = Segundos;
    }

    //Constructor que exige datos locales + Atleta
    public Vueltas(String Fecha_Practica, int Numero_Vuelta, int Minutos, int Segundos, int ID_Atleta, String Nivel) {
        super(ID_Atleta, Nivel);
        this.Fecha_Practica = Fecha_Practica;
        this.Numero_Vuelta = Numero_Vuelta;
        this.Minutos = Minutos;
        this.Segundos = Segundos;
    }

    //Constructor que solo exige datos locales
    public Vueltas(String Fecha_Practica, int Numero_Vuelta, int Minutos, int Segundos) {
        this.Fecha_Practica = Fecha_Practica;
        this.Numero_Vuelta = Numero_Vuelta;
        this.Minutos = Minutos;
        this.Segundos = Segundos;
    }

    //Constructor en blanco mas flexible
    public Vueltas() {
    }

    public String getFecha_Practica() {
        return Fecha_Practica;
    }

    public void setFecha_Practica(String Fecha_Practica) {
        this.Fecha_Practica = Fecha_Practica;
    }

    public int getNumero_Vuelta() {
        return Numero_Vuelta;
    }

    public void setNumero_Vuelta(int Numero_Vuelta) {
        this.Numero_Vuelta = Numero_Vuelta;
    }

    public int getMinutos() {
        return Minutos;
    }

    public void setMinutos(int Minutos) {
        this.Minutos = Minutos;
    }

    public int getSegundos() {
        return Segundos;
    }

    public void setSegundos(int Segundos) {
        this.Segundos = Segundos;
    }

    @Override
    public String toString() {
        return "Vueltas{" + "Fecha_Practica=" + Fecha_Practica + ", Numero_Vuelta=" + Numero_Vuelta + ", Minutos=" + Minutos + ", Segundos=" + Segundos + '}';
    }
    
    
    
}