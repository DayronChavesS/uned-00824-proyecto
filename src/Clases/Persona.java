//Paquete al que pertenece la clase
package Clases;

//Se abre la clase persona
public class Persona 
{
    //Se declaran los atributos de la clase persona
    private String N_Identificacion;
    private String Nombre;
    private String Apellido;
    private String Sexo;
    private String Edad;
    private String Fecha_Nacimiento;
    
    //Constructor de Objeto Persona que exige todos los valores.
    public Persona(String N_Identificacion, String Nombre, String Apellido, String Sexo, String Edad, String Fecha_Nacimiento) 
    {
        this.N_Identificacion = N_Identificacion;
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Sexo = Sexo;
        this.Edad = Edad;
        this.Fecha_Nacimiento = Fecha_Nacimiento;
    }    

    //Constructor en blanco mas flexible.
    public Persona() 
    {
    }

    //Getters y Setters para modificar atributos desde fuera de la clase
    public String getN_Identificacion() {
        return N_Identificacion;
    }

    public void setN_Identificacion(String N_Identificacion) {
        this.N_Identificacion = N_Identificacion;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public String getSexo() {
        return Sexo;
    }

    public void setSexo(String Sexo) {
        this.Sexo = Sexo;
    }

    public String getEdad() {
        return Edad;
    }

    public void setEdad(String Edad) {
        this.Edad = Edad;
    }

    public String getFecha_Nacimiento() {
        return Fecha_Nacimiento;
    }

    public void setFecha_Nacimiento(String Fecha_Nacimiento) {
        this.Fecha_Nacimiento = Fecha_Nacimiento;
    }

    //Método que devuelve strings para imprimir en pantalla, solo usado en test.
    @Override
    public String toString() {
        return "Persona{" + "N_Identificacion=" + N_Identificacion + ", Nombre=" + Nombre + ", Apellido=" + Apellido + ", Sexo=" + Sexo + ", Edad=" + Edad + ", Fecha_Nacimiento=" + Fecha_Nacimiento + '}';
    }
    
    
}