//Paquete al que pertenece la clase
package Clases;

//Se abre la subclase Atleta, perteneciente a Persona.
public class Atleta extends Persona
{
    //Se declaran los atributos propios de la subclase. (también hay atributos heredados)
    private int ID_Atleta;
    private String Nivel;

    //Constructor del objeto atleta que exige todos los datos.
    public Atleta(int ID_Atleta, String Nivel, String N_Identificacion, String Nombre, String Apellido, String Sexo, String Edad, String Fecha_Nacimiento) {
        super(N_Identificacion, Nombre, Apellido, Sexo, Edad, Fecha_Nacimiento);
        this.ID_Atleta = ID_Atleta;
        this.Nivel = Nivel;
    }    

    //Constructor del objeto atleta que solo exige atributos propios.
    public Atleta(int ID_Atleta, String Nivel) {
        this.ID_Atleta = ID_Atleta;
        this.Nivel = Nivel;
    }

    //Constructor en blanco mas flexible.
    public Atleta() 
    {
    
    }
    
    //Getters y Setters para modificar atributos desde fuera de la clase (se heredan los de la superclase)
    public int getID_Atleta() {
        return ID_Atleta;
    }

    public void setID_Atleta(int ID_Atleta) {
        this.ID_Atleta = ID_Atleta;
    }

    public String getNivel() {
        return Nivel;
    }

    public void setNivel(String Nivel) {
        this.Nivel = Nivel;
    }

    @Override
    //Método que devuelve strings para imprimir en pantalla.
    public String toString() {
        return "Atleta{" + "ID_Atleta=" + ID_Atleta + ", Nivel=" + Nivel + '}';
    }
    
}