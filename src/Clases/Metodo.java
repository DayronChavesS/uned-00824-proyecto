//Esta clase CONTIENE SOLAMENTE MÉTODOS.

//Paquete al que pertenece la clase
package Clases;

//Se importan las librerías
import java.io.*;
import javax.swing.*;

//Se declara una clase de tipo FINAL para que no pueda ser superclase de ninguna otra.
public final class Metodo 
{

    //Se declara un constructor privado para que no pueda instanciarse
    private Metodo() 
    {}

    //TODOS LOS MÉTODOS SON STATIC PARA QUE PUEDAN SER ACCEDIDOS POR CUALQUIER CLASE
    
    //Método que se encarga de verificar si hay espacios en blanco. (PARA ENTRADA DE CICLISTAS)
    public static boolean EspaciosEnBlanco(String Espacio1) 
    {
        boolean HayEspaciosEnBlanco = false;

        //Obtenemos el String del parametro.
        String Test1 = Espacio1;

        //Si este String es nulo, entonces si hay espacios en blanco.
        if (Test1.equals("")) 
        {
            HayEspaciosEnBlanco = true;
        }

        return HayEspaciosEnBlanco;
    }

    //Método que se encarga de verificar si hay espacios en blanco. (SOBRECARGADO PARA ENTRADA DE PERSONAS)
    public static boolean EspaciosEnBlanco(String Espacio1, String Espacio2, String Espacio3, String Espacio4) 
    {
        boolean HayEspaciosEnBlanco = false;

        //Si alguno de estos Strings son nulos, entonces si hay espacios en blanco.
        if (Espacio1.equals("") || Espacio2.equals("") || Espacio3.equals("") || Espacio4.equals("")) 
        {
            HayEspaciosEnBlanco = true;
        }

        return HayEspaciosEnBlanco;
    }

    //Método que se encarga de saber si se ha dejado el Sexo en blanco.
    public static boolean SexoEnBlanco(boolean M, boolean F) 
    {
        boolean SexoEnBlanco = false;

        //Si se resuelve que ambos sexos están en falso, entonces si se dejo en blanco.
        if (M == false && F == false) 
        {
            SexoEnBlanco = true;
        }

        return SexoEnBlanco;
    }
    
    //Método que verifica si las 3 vueltas estan en 0, para no incluir el registro.
    public static boolean TresVueltasEnBlanco( int Vuelta1MM, int Vuelta1SS, int Vuelta2MM, int Vuelta2SS, int Vuelta3MM, int Vuelta3SS )
    {
       boolean TodoEnBlanco = false;
       
       //Se hace una sumatoria de todos los valores de las vueltas.
       if(Vuelta1MM + Vuelta1SS + Vuelta2MM + Vuelta2SS + Vuelta3MM + Vuelta3SS == 0)
       {
           //Si eso retorna 0, significa que ninguna vuelta tiene valor.
           TodoEnBlanco = true;
       }
       
       return TodoEnBlanco;
    }
    
    //Método que hace la verificación de un String que se supone debe ser Numérico (Muchos datos de tipo entero son guardados en Strings para no perder detalles como 0s a la izquierda)
    public static boolean StringEsNumerico(String ID) 
    {
        //Encerramos la conversión del String a Entero en un Try Catch
        try 
        {
            int iID = Integer.parseInt(ID);
        } 
        catch (NumberFormatException ex)
        {
            return false; //Si esa conversión falla, tanto si el string no era un numero, o era demasiado grande, retornamos false.
        }
        return true; //De lo contrario, si dicha conversión fue exitosa, entonces el dato digitado es correcto.
    }

    //Método que extrae el Nivel seleccionado por el usuario en el ComboBox.
    public static String ExtraerNivel(int SeleccionComboBox) 
    {
        String Nivel;

        //Según el indice del ComboBox, se retornaran distintos strings.
        switch (SeleccionComboBox) 
        {
            case 0:     Nivel = "Principiante"; break;
            case 1:     Nivel = "Intermedio";   break;
            case 2:     Nivel = "Avanzado";     break;
            default:    Nivel = "Elite";        break;
        }

        return Nivel;
    }

    //Método que extrae el sexo seleccionado por el usuario en los radio buttons.
    public static String ExtraerSexo(boolean M, boolean F) 
    {
        String Sexo = "";

        if (M == true) 
        {
            Sexo = "Masculino"; //Si el booleano devolvió verdadero, enviamos masculino.
        }

        if (F == true) 
        {
            Sexo = "Femenino"; //Si el booleano devolvió verdadero, enviamos femenino.
        }

        return Sexo;
    }

    //Método que simplemente extrae la fecha seleccionada por el usuario en los JSpinners
    public static String ExtraerFecha(Object dia, Object mes, Object año) 
    {
        String Fecha;

        //Tomamos y convertimos los valores de los Objetos a Enteros
        int iDia = (Integer) dia;
        int iMes = (Integer) mes;
        int iAño = (Integer) año;
        
        //Enviamos la fecha a formatear.
        Fecha = FormatearFecha( iDia, iMes, iAño );
        
        return Fecha;
    }
    
    //Método que recibe los valores de la fecha y crea un string formateado. (necesario para aquellos dias o meses que se componen de un digito)
    public static String FormatearFecha( int dd, int mm, int yyyy )
    {
        String FechaFormateada;
        
        //Obtenemos la cantidad de dígitos del día y el mes para formatear la fecha
        int DigitosDia = String.valueOf(dd).length();
        int DigitosMes = String.valueOf(mm).length();
                
        //If anidado que formatea la fecha según la cantidad de dígitos obtenidos
        if (DigitosDia == 2 && DigitosMes == 2) 
        {
            FechaFormateada = dd + "-" + mm + "-" + yyyy;
        } 
        else if (DigitosDia == 2 && DigitosMes == 1) 
        {
            FechaFormateada = dd + "-" + "0" + mm + "-" + yyyy;
        } 
        else if (DigitosDia == 1 && DigitosMes == 2) 
        {
            FechaFormateada = "0" + dd + "-" + mm + "-" + yyyy;
        } 
        else 
        {
            FechaFormateada = "0" + dd + "-" + "0" + mm + "-" + yyyy;
        }
        
        return FechaFormateada;
    }
    
    //Método que crea archivos a voluntad del parámetro.
    public static void CrearArchivo(String Archivo) 
    {
        try 
        {
 
            File NuevoArchivo = new File(Archivo);
            //Si el archivo no existe entonces se crea uno nuevo.
            if ( ArchivoExiste(Archivo) == false ) 
            {
                NuevoArchivo.createNewFile();
            }
        }
        catch (IOException ex) 
        {
            JOptionPane.showMessageDialog(null, "A ocurrido un error al crear el archivo.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }

    }
    
    //Método que se encarga de buscar si un archivo enviado por parámetro existe.
    public static boolean ArchivoExiste(String archivobuscar) 
    {
        boolean archivo_existe = false;

        File archivo = new File(archivobuscar);
        if (archivo.exists() && archivo.isFile()) 
        {
            archivo_existe = true;
        }

        return archivo_existe;
    }
    
    //Método que Crea Nuevos Objetos a voluntad del parámetro.
    public static void CrearNuevoObjeto( int Modo,                                                                                                 //Parámetro que indica al metodo que objeto debe crear
                                        String Identificacion, String Nombre, String Apellido, String Sexo, String Edad, String FechaNacimiento,  //Parámetros de Persona
                                        String IDAtleta, String Nivel,                                                                           //Parámetros de Ciclista
                                        int IDAtleta2, String FechaPractica, int NumeroVuelta, int MinutoVuelta, int SegundoVuelta )            //Parámetros de Vuelta
    {
        switch(Modo)
        {
            //Modo 1: Crear Personas
            case 1:
                
                Persona objPersona = new Persona();

                //Se "setean" los datos
                objPersona.setN_Identificacion(Identificacion);
                objPersona.setNombre(Nombre);
                objPersona.setApellido(Apellido);
                objPersona.setSexo(Sexo);
                objPersona.setEdad(Edad);
                objPersona.setFecha_Nacimiento(FechaNacimiento);
                Metodo.EscribirArchivo(1, objPersona, null, null, "Personas.txt");  //Se enviá el objeto a ser guardado en archivo.
                
            break;    
                
            //Modo 2: Crear Ciclistas  
            case 2:
                
                Atleta objCiclista = new Atleta();

                //Se "setean" los datos
                objCiclista.setID_Atleta(Integer.parseInt(IDAtleta));
                objCiclista.setNivel(Nivel);
                Metodo.EscribirArchivo(2, null, objCiclista, null, "Atletas.txt"); //Se enviá el objeto a ser guardado en archivo.
                
            break;     
                
            //Modo 3: Crear Vueltas    
            case 3:
                
                Vueltas objVuelta = new Vueltas();

                //Se "setean" los datos
                objVuelta.setID_Atleta(IDAtleta2);
                objVuelta.setFecha_Practica(FechaPractica);
                objVuelta.setNumero_Vuelta(NumeroVuelta);
                objVuelta.setMinutos(MinutoVuelta);
                objVuelta.setSegundos(SegundoVuelta);
                Metodo.EscribirArchivo(3, null, null, objVuelta, "Vueltas.txt"); //Se enviá el objeto a ser guardado en archivo.
            
            break; 
        }
    }        
    
    //Método que genera archivos.
    //Escribe los objetos recibidos a voluntad del parámetro.
    public static void EscribirArchivo( int Modo, Persona objPersona, Atleta objCiclista, Vueltas objVuelta, String Archivo)
    {
        try 
        {
            if (ArchivoExiste(Archivo) == true)
            {
                FileWriter escritor = new FileWriter(Archivo, true);
                switch (Modo)
                {
                    //Modo 1: Escribir una nueva persona.
                    case 1:
                        
                        escritor.append(
                                 objPersona.getN_Identificacion()   + "\n" +
                                 objPersona.getNombre()             + "\n" +
                                 objPersona.getApellido()           + "\n" +
                                 objPersona.getSexo()               + "\n" +
                                 objPersona.getEdad()               + "\n" +
                                 objPersona.getFecha_Nacimiento()   + "\n" + "\n");
                        
                    break;
                    
                    //Modo 2: Escribir un nuevo ciclista.
                    case 2:
                        
                        escritor.append(
                                 objCiclista.getID_Atleta()         + "\n" +
                                 objCiclista.getNivel()             + "\n" + "\n" );
                        
                    break;
                    
                    //Modo 3: Escribir una nueva vuelta.    
                    case 3:
                        
                            escritor.append(
                                     objVuelta.getID_Atleta()       + "\n" +
                                     objVuelta.getFecha_Practica()  + "\n" +
                                     objVuelta.getNumero_Vuelta()   + "\n" +
                                     objVuelta.getMinutos()         + "\n" +
                                     objVuelta.getSegundos()        + "\n" +
                                     VerificarNivelCiclista(Integer.parseInt(ConvertirTiempo(1, objVuelta.getMinutos(), objVuelta.getSegundos())), //Se enviá el tiempo en secundos totales
                                                           (LeerArchivo( 5, "Atletas.txt", null, String.valueOf(objVuelta.getID_Atleta()), null, 0, "0"))) //Se lee el archivo en modo de búsqueda de nivel
                                                                    + "\n" + "\n");
                            
                            
                    break;        
                }
                escritor.close();
            }    
        }                
        catch (Exception ex) 
        {
            JOptionPane.showMessageDialog(null, "A ocurrido un error al escribir un objeto.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }    
    }    
    
    //Este método pasa de minutos a segundos y viceversa
    public static String ConvertirTiempo ( int Modo, int MM, int SS )
    {
        String NuevoTiempo = null;
        
        switch( Modo )
        {    
            //Modo 1: Convertir Minutos a Segundos (se asume que aquí se esta recibiendo el valor de minutos y de segundos por parámetro)
            case 1:
                
                    //Se aplica una formula simple para conseguir el total de segundos.
                    NuevoTiempo = String.valueOf(MM * 60 + SS);
                    
            break;
                
            //Modo 2: Convertir Segundos a Minutos (se asume que en este caso solo se reciben segundos por parámetro)    
            case 2:
                
                //Se obtienen los minutos realizando una division simple.
                int Minutos = SS / 60;

                int Segundos;
               
                //Para los segundos se realiza la misma conversión que la de los minutos, esta vez, guardando decimales.
                double DecimalesDeMinuto = (double) SS / 60;
                
                //Se intenta extraer los decimales del numero y multiplicarlo por 60
                double AuxiliarSegundos = ( (DecimalesDeMinuto - Math.floor(DecimalesDeMinuto)) * 60 );
                
                //Se vuelve el numero decimal a entero, este entero sera el numero de segundos del tiempo enviado. (se redondea hacia arriba)
                Segundos = (int) Math.ceil(AuxiliarSegundos);
                
                //Se envían los valores obtenidos a formatear.
                NuevoTiempo = FormatearTiempo( Minutos, Segundos ); 
                
            break;     
        }    
            
        return NuevoTiempo;
    }
    
    //Método que formatea el tiempo (necesario para aquellos minutos o segundos que se componen de un digito)
    public static String FormatearTiempo ( int MM, int SS )
    {
        String TiempoFormateado;
        
        //Obtenemos la cantidad de dígitos de los segundos para formatear
        int DigitosSegundos = String.valueOf(SS).length();

        //Código que formatea el tiempo según la cantidad de dígitos obtenidos
        if (DigitosSegundos == 2) 
        {
            TiempoFormateado = "0" + MM + ":" + SS;

        } 
        else 
        {
            TiempoFormateado = "0" + MM + ":" + "0" + SS;
        }
        
        return TiempoFormateado;
    }       
  
    //Método que calcula el desempeño del ciclista. (1: no cumple nivel, 0: cumple nivel).
    public static int VerificarNivelCiclista( int vueltaensegundos, String nivel ) 
    {
        int CumpleNivel = 1;
        
        //se crea un switch basado en nivel.
        switch (nivel) 
        {    
            case "Principiante":
                if ( vueltaensegundos >= 176 && vueltaensegundos <= 239 ) //Si la vuelta esta entre el rango 02:56 y 03:59
                {
                    CumpleNivel = 0;
                }   
            break;
            
            case "Intermedio":
                if ( vueltaensegundos >= 131 && vueltaensegundos <= 175 ) //Si la vuelta esta entre el rango 02:11 y 02:55
                {
                    CumpleNivel = 0;
                }   
            break;
            
            case "Avanzado":
                if ( vueltaensegundos >= 106 && vueltaensegundos <= 130 ) //Si la vuelta esta entre el rango 01:46 y 02:10
                {
                    CumpleNivel = 0;
                }   
            break;
            
            case "Elite":
                if ( vueltaensegundos >= 60 && vueltaensegundos <= 105 ) //Si la vuelta esta entre el rango 01:00 y 01:45
                {
                    CumpleNivel = 0;
                }   
            break;
            
            default:
                CumpleNivel = 1;
            break;
        }
     return CumpleNivel;
    }        
    
    //Método que lee archivos a voluntad del parámetro
    public static String LeerArchivo( int Modo, String Archivo, String DatoAEncontrar, String IDAtleta, String FechaPractica, int N_Ciclista, String N_Vuelta ) 
    {
        String TextoObtenido = null;
        
        //Variables que asisten este método.
        int TotalDeLineas = 0;
        int LineasIguales = 0;
        int N_Concidencias = 0;
        
        if (ArchivoExiste(Archivo) == true)
        {
            try 
            {
                //Se crea un nuevo objeto de tipo lector
                BufferedReader lector = new BufferedReader(new FileReader(Archivo));
                String LineasDelArchivo = lector.readLine(); //Se asigna las lecturas a una variable para poder trabajar con ellas.
                
                //Se crea un "do while" para que el lector ingrese al menos una vez al archivo, necesario para el primer ingreso de datos.
                do
                {
                    switch ( Modo )
                    {
                        //Modo 1: Busca si una linea de texto existe en cualquier archivo, devuelve una copia para verificar.
                        case 1:
                            
                            try
                            {    
                                if (LineasDelArchivo.equals(DatoAEncontrar)) 
                                {
                                    TextoObtenido = DatoAEncontrar;
                                }
                            }    
                            catch(Exception ex)
                            {
                                    break; //En el primer ingreso de datos el puntero del "equals" siempre es nulo y dará excepciones, 
                                           //en estos casos se entiende que es imposible que existan datos iguales y debe romperse el switch.
                            }    
                        break;
                        
                        //Modo 2: Contar cantidad de lineas en cualquier archivo.
                        case 2:
                                
                            TotalDeLineas += 1;
                            TextoObtenido = String.valueOf(TotalDeLineas); //Se obtiene el total de lineas (se hace una conversión de entero a string)
                            
                        break;    
                        
                        //Modo 3: Verifica si el atleta ya entreno. (Diseñado para Vueltas.txt)
                        case 3:
                            
                            try
                            {
                                 //Si mientras se ejecuta lectura se encuentra una coincidencia de ID
                                if (LineasDelArchivo.equals(IDAtleta)) 
                                {
                                    //Se pasa a la siguiente linea y se lee la fecha
                                    LineasDelArchivo = lector.readLine();

                                    if (LineasDelArchivo.equals(FechaPractica)) 
                                    {
                                        //Si la fecha coincide con la que estamos buscando, se suma uno a las coincidencias.
                                        N_Concidencias += 1;
                                    }
                                }    
                            }
                            catch (Exception ex) 
                            {
                                break;
                            }    
                            
                            //Se retorna en String el numero de coincidencias obtenidas.
                            //la lógica es que un numero igual o mayor que 3 (vueltas para una misma fecha) significa que ya el atleta entreno.
                            TextoObtenido = String.valueOf(N_Concidencias);
                            
                        break;  
                        
                        //Modo 4: Obtiene el ID del Numero de Atleta que el usuario desee. (diseñado para Atletas.txt)
                        case 4:
                            
                            switch ( N_Ciclista )
                            {
                                //El usuario solicito el primer atleta.
                                case 1:
                                    
                                    //El ID se ubica en la primera linea del archivo.
                                    TextoObtenido = LineasDelArchivo;
                                    N_Ciclista = 0; //se modifica el valor para que en siguientes lecturas hasta nulo no vuelva a entrar aquí y altere el valor retornado.
                                    
                                break;
                                
                                //El usuario solicito el cuarto atleta.
                                case 2:
                                    
                                   //El lector ignora 3 lineas del archivo
                                   for(int i=1;i<=3;i++)
                                   {
                                        LineasDelArchivo = lector.readLine(); 
                                   }
                                   //Obtiene el ID.
                                   TextoObtenido = LineasDelArchivo;
                                   N_Ciclista = 0;
                                   
                                break;
                                
                                //El usuario solicito el tercer atleta.
                                case 3:      
                                    
                                   //El lector ignora 6 lineas del archivo
                                   for(int i=1;i<=6;i++)
                                   {
                                        LineasDelArchivo = lector.readLine();
                                   }
                                   //Obtiene el ID.
                                   TextoObtenido = LineasDelArchivo;
                                   N_Ciclista = 0;
                                   
                                break;
      
                            }
                            
                        break;   
                        
                        //Modo 5: Obtiene el Nivel del Atleta que desee el usuario. (Diseñado para Atletas.txt)
                        case 5:
                            
                                try
                                {    
                                    //Si mientras se ejecuta lectura se encuentra una coincidencia de ID
                                    if (LineasDelArchivo.equals(IDAtleta)) 
                                    {
                                        //Se pasa a la siguiente linea y se obtiene el nivel
                                        LineasDelArchivo = lector.readLine();
                                        TextoObtenido = LineasDelArchivo;
                                    }
                                }
                                catch( Exception ex )
                                {
                                    break;        
                                }        

                        break;  
                        
                        //Modo 6: Formatea Vueltas.txt para imprimir en los Text Area de la 3º Pantalla
                        case 6:
                                
                                try
                                {
                                    //Condición que encuentra el ID del Numero de Ciclista que estamos buscando (se aplica recursividad).
                                    if( LineasDelArchivo.equals(LeerArchivo(4, "Atletas.txt", null, null, null, N_Ciclista, "0")))
                                    {   
                                        //Si no es la primera vez que se devuelve texto, se adjunta el anterior y se le suma el nuevo.
                                        if ( TextoObtenido != null)
                                        { 
                                            TextoObtenido = TextoObtenido + 
                                                    "ID Atleta: " + LineasDelArchivo                         + "\n" +
                                                    "Fecha de Practica: " + lector.readLine()                + "\n" +
                                                    "Numero de Vuelta: " + lector.readLine()                 + "\n" +
                                                    "Tiempo: " + FormatearTiempo(Integer.parseInt(lector.readLine()), Integer.parseInt(lector.readLine())) + "\n" +
                                                    "Cumplio Nivel: " + lector.readLine()                    + "\n" + "\n";
                                        }
                                        else //De otro modo, simplemente se crea un string leyendo las lineas del archivo.
                                        {
                                                TextoObtenido = 
                                                    "ID Atleta: " + LineasDelArchivo                         + "\n" +
                                                    "Fecha de Practica: " + lector.readLine()                + "\n" +
                                                    "Numero de Vuelta: " + lector.readLine()                 + "\n" +
                                                    "Tiempo: " + FormatearTiempo(Integer.parseInt(lector.readLine()), Integer.parseInt(lector.readLine())) + "\n" +
                                                    "Cumplio Nivel: " + lector.readLine()                    + "\n" + "\n"; 
                                        }    
                                    }
                                }    
                                catch( Exception ex )  
                                {
                                    break;
                                }    

                        break;  
                        
                        //Modo 7: Cuenta la cantidad de veces que una linea existe en cualquier archivo.
                        case 7:
                                
                            try
                            {
                                if (LineasDelArchivo.equals(DatoAEncontrar)) 
                                {
                                    LineasIguales += 1;
                                    TextoObtenido = String.valueOf(LineasIguales);
                                } 
                            }
                            catch( Exception ex )
                            {   
                                break;
                            }
                                
                        break;  
                        
                        
                        //Modo 8: Obtiene una fecha de practica según desee el usuario. (Diseñado para Vueltas.txt)
                        case 8:
                            
                            //Si mientras se ejecuta lectura se encuentra una coincidencia de ID
                            if (LineasDelArchivo.equals(IDAtleta)) 
                            {
                                //Se pasa a la siguiente linea y se lee la fecha
                                LineasDelArchivo = lector.readLine();
                                TextoObtenido = LineasDelArchivo;
                                IDAtleta = "`"; //Se cambia el valor del ID a uno aleatorio para que no vuelva a entrar aqui.
                            }      
                            
                        break;    
                        
                        //Modo 9: Obtiene el tiempo de una vuelta del archivo a discreción del usuario, con fecha y ID.
                        //Solo funciona con Vueltas.txt y esta diseñado para el reporte con fecha única.
                        case 9:
                            
                                 //Si mientras se ejecuta lectura se encuentra una coincidencia de ID
                                if (LineasDelArchivo.equals(IDAtleta)) 
                                {
                                    //Se pasa a la siguiente linea y se lee la fecha
                                    LineasDelArchivo = lector.readLine();
                                    
                                    //Si la fecha tambien coincide, se continua.
                                    if (LineasDelArchivo.equals(FechaPractica)) 
                                    {
                                        //Se pasa a la siguiente linea y se lee el numero de vuelta.
                                        LineasDelArchivo = lector.readLine();
                                        
                                        //Si el numero de vuelta también coincide.
                                        if (LineasDelArchivo.equals(N_Vuelta))
                                        {
                                            //Se obtiene el tiempo de la vuelta.
                                            TextoObtenido = FormatearTiempo(Integer.parseInt(lector.readLine()),Integer.parseInt(lector.readLine()));  
                                        }    
                                    }
                                }   
                            
                        break;
                        
                        //Modo 10: Obtiene información de un día completo de entrenamiento a discreción de un indice.
                        //Funciona solo en Vueltas.txt y esta pensado para el reporte sin fechas.
                        case 10:
                        
                            //Se recibe el indice del "for" por parametro (N_Ciclista)
                            //El indice del for indica la sesión de entrenamiento que se requiere.
                            
                            //Entre cada entrenamiento siempre hay 21 lineas de separación, es una constante.
                            //Si multiplicamos ese numero por el indice del for, encontraremos el entrenamiento que se necesita.
                            int Constante = 21 * N_Ciclista;
                            
                            //ubicaremos al lector de archivos en el entrenamiento que necesitamos.
                            for( int LineasIgnoradas = 0; LineasIgnoradas < Constante; LineasIgnoradas++ )
                            {
                                LineasDelArchivo = lector.readLine();
                            }                       

                            if("0".equals(N_Vuelta)) //Cuando se pide la vuelta 0 devuelve el ID
                            {
                                //El ID se ubicaría exactamente en el espacio que nos dejo la constante.
                                TextoObtenido = LineasDelArchivo;
                                N_Vuelta = "'"; //Una vez obtenido el dato, se modifica el numero de vuelta para que no entre aquí mas.
                            }    
                            if("1".equals(N_Vuelta))
                            {
                                //Si se pide la vuelta uno:
                                //El lector ignora 2 lineas del registro (la fecha y numero de vuelta)
                                for(int lineas = 0; lineas < 2; lineas++)
                                {
                                    LineasDelArchivo = lector.readLine(); 
                                }
                                //Se formatean los tiempos y son enviados de vuelta.
                                TextoObtenido = FormatearTiempo(Integer.parseInt(lector.readLine()),Integer.parseInt(lector.readLine())); 
                                
                                N_Vuelta = "'";
                            }    
                            if("2".equals(N_Vuelta))
                            {
                                //Si se pide la vuelta dos:
                                //El lector debe ignorar 9 lineas del archivo
                                for(int lineas = 0; lineas < 9; lineas++)
                                {
                                    LineasDelArchivo = lector.readLine(); 
                                }
                                //Se formatean los tiempos y son enviados de vuelta.
                                TextoObtenido = FormatearTiempo(Integer.parseInt(lector.readLine()),Integer.parseInt(lector.readLine())); 
            
                                N_Vuelta = "'";
                            }    
                            if("3".equals(N_Vuelta))
                            {
                                //Si se pide la vuelta tres:
                                //El lector debe ignorar 16 lineas del archivo.
                                for(int lineas = 0; lineas < 16 ; lineas++)
                                {
                                    LineasDelArchivo = lector.readLine(); 
                                }
                                //Se formatean los tiempos y son enviados de vuelta.
                                TextoObtenido = FormatearTiempo(Integer.parseInt(lector.readLine()),Integer.parseInt(lector.readLine())); 
            
                                N_Vuelta = "'";
                            }    
                        break;  
                    }
                    LineasDelArchivo = lector.readLine(); //Se siguen leyendo lineas cada break de caso y se vuelven a evaluar el filtro hasta el final del archivo.
                }
                while ( LineasDelArchivo != null ); 
                lector.close(); //Cuando finalmente se llega a nulo el ciclo while se rompe y se cierra el lector.
            }
            catch (IOException ex) 
            {
            JOptionPane.showMessageDialog(null, "A ocurrido un error mientras se leía el archivo.", "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
      return TextoObtenido;  
    }
    
}