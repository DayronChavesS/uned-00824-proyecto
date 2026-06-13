/*
Universidad Estatal a Distancia de Costa Rica
Sede Turrialba N°27

Escuela de Ciencias Exactas y Naturales

Cátedra de Ingeniería de Software

Programación Intermedia

Código 00824

Proyecto

Nombre del Estudiante
Dayron Antony Chaves Sandoval


Cedula
305240018


Grupo 3


Profesor Wilfrido Castilla Salas


Fecha de Entrega: 06 de Diciembre del año 2020

Tercer Trimestre

Año 2020
 */

/*

IDE: NetBeans 8.2
Compilador: Java JDK 1.8
Sistema Operativo: GNU/Linux Ubuntu 20.10

*/

//Paquete donde se ubica la clase
package GUI;
//Importancion de librerias
import Clases.*;
import javax.swing.*;

//Creacion de la clase
public class frmDatosCiclista extends javax.swing.JFrame {
    
    //Constructor
    public frmDatosCiclista() {
        initComponents();
        this.setLocationRelativeTo(null);
        Tabs_DatosCiclista.setEnabledAt(1, false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BTNGroup_Sexo = new javax.swing.ButtonGroup();
        Tabs_DatosCiclista = new javax.swing.JTabbedPane();
        Tab1_DatosPersona = new javax.swing.JPanel();
        LBL_AgregarNuevaPersona = new javax.swing.JLabel();
        LBL_Persona_IngreseSiguientesDatos = new javax.swing.JLabel();
        LBL_NumeroDeCedula = new javax.swing.JLabel();
        FieldTXT_Cedula = new javax.swing.JTextField();
        LBL_NombrePersona = new javax.swing.JLabel();
        FieldTXT_NombrePersona = new javax.swing.JTextField();
        LBL_ApellidoPersona = new javax.swing.JLabel();
        FieldTXT_ApellidoPersona = new javax.swing.JTextField();
        LBL_Sexo = new javax.swing.JLabel();
        RadioBTN_Masculino = new javax.swing.JRadioButton();
        RadioBTN_Femenino = new javax.swing.JRadioButton();
        LBL_Edad = new javax.swing.JLabel();
        FieldTXT_Edad = new javax.swing.JTextField();
        LBL_FechaNacimiento = new javax.swing.JLabel();
        BTN_SiguienteCiclista1 = new javax.swing.JButton();
        LBL_DiaNacimiento = new javax.swing.JLabel();
        LBL_MesNacimiento = new javax.swing.JLabel();
        LBL_AñoNacimiento = new javax.swing.JLabel();
        SPNNR_DiaNacimiento = new javax.swing.JSpinner();
        SPNNR_MesNacimiento = new javax.swing.JSpinner();
        SPNNR_AñoNacimiento = new javax.swing.JSpinner();
        Tab2_DatosCiclista = new javax.swing.JPanel();
        LBL_AgregarCiclista = new javax.swing.JLabel();
        LBL_Ciclista_IngreseSiguientesDatos = new javax.swing.JLabel();
        LBL_IDAtleta = new javax.swing.JLabel();
        FieldTXT_IDAtleta = new javax.swing.JTextField();
        LBL_NivelCiclista = new javax.swing.JLabel();
        COMBOBX_NivelCiclista = new javax.swing.JComboBox<>();
        LBL_InfoIngresarDatos = new javax.swing.JLabel();
        BTN_GuardarDatosCiclista = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Ingrese Datos del Ciclista");
        setBackground(new java.awt.Color(255, 255, 255));

        Tabs_DatosCiclista.setBackground(new java.awt.Color(255, 255, 255));

        Tab1_DatosPersona.setBackground(new java.awt.Color(255, 255, 255));

        LBL_AgregarNuevaPersona.setText("AGREGAR UNA NUEVA PERSONA");

        LBL_Persona_IngreseSiguientesDatos.setText("Por favor, ingrese los siguientes datos:");

        LBL_NumeroDeCedula.setText("Numero de Cedula:");

        FieldTXT_Cedula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FieldTXT_CedulaActionPerformed(evt);
            }
        });

        LBL_NombrePersona.setText("Nombre de la Persona:");

        FieldTXT_NombrePersona.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FieldTXT_NombrePersonaActionPerformed(evt);
            }
        });

        LBL_ApellidoPersona.setText("Apellido de la Persona:");

        LBL_Sexo.setText("Sexo");

        RadioBTN_Masculino.setBackground(new java.awt.Color(255, 255, 255));
        BTNGroup_Sexo.add(RadioBTN_Masculino);
        RadioBTN_Masculino.setText("Masculino");

        RadioBTN_Femenino.setBackground(new java.awt.Color(255, 255, 255));
        BTNGroup_Sexo.add(RadioBTN_Femenino);
        RadioBTN_Femenino.setText("Femenino");

        LBL_Edad.setText("Edad:");

        LBL_FechaNacimiento.setText("Fecha de Nacimiento");

        BTN_SiguienteCiclista1.setBackground(new java.awt.Color(255, 255, 255));
        BTN_SiguienteCiclista1.setText("Siguiente");
        BTN_SiguienteCiclista1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_SiguienteCiclista1ActionPerformed(evt);
            }
        });

        LBL_DiaNacimiento.setText("Dia");

        LBL_MesNacimiento.setText("Mes");

        LBL_AñoNacimiento.setText("Año");

        SPNNR_DiaNacimiento.setModel(new javax.swing.SpinnerNumberModel(1, 1, 31, 1));

        SPNNR_MesNacimiento.setModel(new javax.swing.SpinnerNumberModel(1, 1, 12, 1));

        SPNNR_AñoNacimiento.setModel(new javax.swing.SpinnerNumberModel(2020, 1920, 2020, 1));

        javax.swing.GroupLayout Tab1_DatosPersonaLayout = new javax.swing.GroupLayout(Tab1_DatosPersona);
        Tab1_DatosPersona.setLayout(Tab1_DatosPersonaLayout);
        Tab1_DatosPersonaLayout.setHorizontalGroup(
            Tab1_DatosPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab1_DatosPersonaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Tab1_DatosPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Tab1_DatosPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(LBL_Persona_IngreseSiguientesDatos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(FieldTXT_Cedula)
                        .addComponent(FieldTXT_NombrePersona)
                        .addComponent(FieldTXT_ApellidoPersona)
                        .addComponent(FieldTXT_Edad)
                        .addComponent(LBL_Sexo)
                        .addGroup(Tab1_DatosPersonaLayout.createSequentialGroup()
                            .addComponent(RadioBTN_Masculino)
                            .addGap(18, 18, 18)
                            .addComponent(RadioBTN_Femenino))
                        .addComponent(LBL_AgregarNuevaPersona)
                        .addComponent(LBL_NumeroDeCedula)
                        .addComponent(LBL_NombrePersona)
                        .addComponent(LBL_ApellidoPersona)
                        .addComponent(LBL_FechaNacimiento)
                        .addComponent(LBL_Edad)
                        .addGroup(Tab1_DatosPersonaLayout.createSequentialGroup()
                            .addGap(120, 120, 120)
                            .addComponent(BTN_SiguienteCiclista1)))
                    .addGroup(Tab1_DatosPersonaLayout.createSequentialGroup()
                        .addGroup(Tab1_DatosPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(SPNNR_DiaNacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LBL_DiaNacimiento))
                        .addGap(23, 23, 23)
                        .addGroup(Tab1_DatosPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(SPNNR_MesNacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LBL_MesNacimiento))
                        .addGap(18, 18, 18)
                        .addGroup(Tab1_DatosPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LBL_AñoNacimiento)
                            .addComponent(SPNNR_AñoNacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(102, Short.MAX_VALUE))
        );
        Tab1_DatosPersonaLayout.setVerticalGroup(
            Tab1_DatosPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab1_DatosPersonaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(LBL_AgregarNuevaPersona)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LBL_Persona_IngreseSiguientesDatos)
                .addGap(18, 18, 18)
                .addComponent(LBL_NumeroDeCedula)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FieldTXT_Cedula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LBL_NombrePersona, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FieldTXT_NombrePersona, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LBL_ApellidoPersona)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FieldTXT_ApellidoPersona, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LBL_Sexo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Tab1_DatosPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(RadioBTN_Masculino)
                    .addComponent(RadioBTN_Femenino))
                .addGap(18, 18, 18)
                .addComponent(LBL_Edad)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FieldTXT_Edad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addComponent(LBL_FechaNacimiento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 13, Short.MAX_VALUE)
                .addGroup(Tab1_DatosPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LBL_DiaNacimiento)
                    .addComponent(LBL_MesNacimiento)
                    .addComponent(LBL_AñoNacimiento))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Tab1_DatosPersonaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SPNNR_DiaNacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SPNNR_MesNacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SPNNR_AñoNacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(BTN_SiguienteCiclista1)
                .addContainerGap())
        );

        Tabs_DatosCiclista.addTab("Paso 1: Persona", Tab1_DatosPersona);

        Tab2_DatosCiclista.setBackground(new java.awt.Color(255, 255, 255));

        LBL_AgregarCiclista.setText("AGREGAR UN NUEVO CICLISTA");

        LBL_Ciclista_IngreseSiguientesDatos.setText("Por favor, ingrese los siguientes datos:");

        LBL_IDAtleta.setText("ID de Atleta");

        LBL_NivelCiclista.setText("Nivel del Ciclista");

        COMBOBX_NivelCiclista.setBackground(new java.awt.Color(255, 255, 255));
        COMBOBX_NivelCiclista.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Principiante", "Intermedio", "Avanzado", "Elite" }));
        COMBOBX_NivelCiclista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                COMBOBX_NivelCiclistaActionPerformed(evt);
            }
        });

        LBL_InfoIngresarDatos.setFont(new java.awt.Font("Dialog", 0, 10)); // NOI18N
        LBL_InfoIngresarDatos.setText("Estos datos seran agregados a la persona ingresada previamente.");

        BTN_GuardarDatosCiclista.setBackground(new java.awt.Color(255, 255, 255));
        BTN_GuardarDatosCiclista.setText("Guardar Datos");
        BTN_GuardarDatosCiclista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_GuardarDatosCiclistaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout Tab2_DatosCiclistaLayout = new javax.swing.GroupLayout(Tab2_DatosCiclista);
        Tab2_DatosCiclista.setLayout(Tab2_DatosCiclistaLayout);
        Tab2_DatosCiclistaLayout.setHorizontalGroup(
            Tab2_DatosCiclistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab2_DatosCiclistaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Tab2_DatosCiclistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Tab2_DatosCiclistaLayout.createSequentialGroup()
                        .addGroup(Tab2_DatosCiclistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(Tab2_DatosCiclistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(LBL_AgregarCiclista)
                                .addComponent(LBL_Ciclista_IngreseSiguientesDatos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(LBL_IDAtleta)
                                .addComponent(FieldTXT_IDAtleta)
                                .addComponent(LBL_NivelCiclista)
                                .addComponent(COMBOBX_NivelCiclista, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(LBL_InfoIngresarDatos))
                        .addContainerGap(62, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Tab2_DatosCiclistaLayout.createSequentialGroup()
                        .addComponent(BTN_GuardarDatosCiclista)
                        .addGap(128, 128, 128))))
        );
        Tab2_DatosCiclistaLayout.setVerticalGroup(
            Tab2_DatosCiclistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab2_DatosCiclistaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(LBL_AgregarCiclista)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LBL_Ciclista_IngreseSiguientesDatos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LBL_InfoIngresarDatos)
                .addGap(18, 18, 18)
                .addComponent(LBL_IDAtleta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FieldTXT_IDAtleta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LBL_NivelCiclista)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(COMBOBX_NivelCiclista, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 277, Short.MAX_VALUE)
                .addComponent(BTN_GuardarDatosCiclista)
                .addContainerGap())
        );

        Tabs_DatosCiclista.addTab("Paso 2: Ciclista", Tab2_DatosCiclista);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Tabs_DatosCiclista, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Tabs_DatosCiclista)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    //Si el boton guardar es presionado en el tab de los datos del ciclista...
    private void BTN_GuardarDatosCiclistaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_GuardarDatosCiclistaActionPerformed
        Metodo.CrearArchivo("Personas.txt"); //Se crea el archivo donde se guardaran la informacion de la persona
        Metodo.CrearArchivo("Atletas.txt"); //Se crea el archivo donde se guardaran la informacion del atleta.
        
        //Se inicia una serie de verificaciones antes de guardar los datos:
        //No hay mas de 3 Personas o Atletas (basado en el numero de lineas)
        if ( Integer.parseInt(Metodo.LeerArchivo(2, "Personas.txt", null, null, null, 0, "0")) > 20 || Integer.parseInt(Metodo.LeerArchivo(2, "Atletas.txt", null, null, null, 0, "0")) > 6)
        {
            JOptionPane.showMessageDialog(this, "No se puede escribir mas datos.", "ERROR", JOptionPane.ERROR_MESSAGE);
            dispose();
        }
        //Se verifica que el espacio atleta no este en blanco.
        else if (Metodo.EspaciosEnBlanco(FieldTXT_IDAtleta.getText()) == true)
        {
            JOptionPane.showMessageDialog(this, "Por favor ingrese todos los datos.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        //Se verifica si el ID es valido.
        else if ( Metodo.StringEsNumerico( FieldTXT_IDAtleta.getText() ) == false )
        {
            JOptionPane.showMessageDialog(this, "ID incorrecto, ingrese un numero de no mas de 10 digitos.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        //Se verifica que el ID sea de al menos mas de 2 digitos.
        else if (String.valueOf(FieldTXT_IDAtleta.getText()).length() < 3) 
        {
            JOptionPane.showMessageDialog(this, "Por favor ingrese un numero de mas de 2 digitos.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        //Se verifica si el ID o el Numero de Identificacion ya existen, ya que deberian ser unicos.
        else if (FieldTXT_Cedula.getText().equals(Metodo.LeerArchivo(1, "Personas.txt", FieldTXT_Cedula.getText(), null, null, 0, "0")) || FieldTXT_IDAtleta.getText().equals(Metodo.LeerArchivo(1, "Atletas.txt", FieldTXT_IDAtleta.getText(), null, null, 0, "0"))) 
        {
            JOptionPane.showMessageDialog(this, "Esta persona o atleta ya existe.", "ERROR", JOptionPane.ERROR_MESSAGE);
            Tabs_DatosCiclista.setSelectedIndex(0);
        }     
        else //Si se superan todas las verificaciones se crean los objetos (y se guardan).
        {
            //Persona
            Metodo.CrearNuevoObjeto(1,
                    FieldTXT_Cedula.getText(),
                    FieldTXT_NombrePersona.getText(),
                    FieldTXT_ApellidoPersona.getText(),
                    Metodo.ExtraerSexo(RadioBTN_Masculino.isSelected(), RadioBTN_Femenino.isSelected()),
                    FieldTXT_Edad.getText(),
                    Metodo.ExtraerFecha(SPNNR_DiaNacimiento.getValue(), SPNNR_MesNacimiento.getValue(), SPNNR_AñoNacimiento.getValue()), //Se extrae toda la informacion obtenida del formulario (y se guarda).
                    null, null, 0, null, 0, 0, 0); //Parametros del metodo no usados en modo 1

            //Ciclista
            Metodo.CrearNuevoObjeto(2, null, null, null, null, null, null, //Parametros del metodo no usados en modo 2
                    FieldTXT_IDAtleta.getText(), Metodo.ExtraerNivel(COMBOBX_NivelCiclista.getSelectedIndex()), //Se extrae toda la informacion obtenida del formulario (y se guarda).
                    0, null, 0, 0, 0); //Parametros del metodo no usados en modo 2

            JOptionPane.showMessageDialog(this, "Se han guardado los datos exitosamente.", "Notificacion", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        }
    }//GEN-LAST:event_BTN_GuardarDatosCiclistaActionPerformed

    //Si el boton siguiente es presionado en la pantalla de ingreso de datos personales...
    private void BTN_SiguienteCiclista1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_SiguienteCiclista1ActionPerformed
        //Se inicia una verificacion de todos los espacios.
        //Si alguno se detecta en blanco, se devolvera un error.
        if (Metodo.EspaciosEnBlanco(FieldTXT_Cedula.getText(), FieldTXT_NombrePersona.getText(), FieldTXT_ApellidoPersona.getText(), FieldTXT_Edad.getText()) == true || Metodo.SexoEnBlanco(RadioBTN_Masculino.isSelected(), RadioBTN_Femenino.isSelected()) == true)
        {
            JOptionPane.showMessageDialog(this, "Por favor ingrese todos los datos.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        //Se inicia una segunda verificacion para la Edad y el ID
        //Se supone, deben ser numericos.
        else if(Metodo.StringEsNumerico(FieldTXT_Cedula.getText()) == false || Metodo.StringEsNumerico(FieldTXT_Edad.getText()) == false )
        {
               JOptionPane.showMessageDialog(this, "Algo salio mal, intentelo de nuevo.", "ERROR", JOptionPane.ERROR_MESSAGE);     
        }
        //Se inicia una tercera verificacion para los datos personales.
        //Estos en teoria no deben contener numeros.
        else if(Metodo.StringEsNumerico(FieldTXT_NombrePersona.getText()) == true || Metodo.StringEsNumerico(FieldTXT_ApellidoPersona.getText()) == true)
        {
            JOptionPane.showMessageDialog(this, "Algo salio mal, intentelo de nuevo.", "ERROR", JOptionPane.ERROR_MESSAGE);     
        }
        //De otro modo, se pasa a la siguiente pantalla.
        else
        {
            Tabs_DatosCiclista.setEnabledAt(0, false);
            Tabs_DatosCiclista.setEnabledAt(1, true);
            Tabs_DatosCiclista.setSelectedIndex(1);
        }
    }//GEN-LAST:event_BTN_SiguienteCiclista1ActionPerformed
    
    private void FieldTXT_NombrePersonaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FieldTXT_NombrePersonaActionPerformed

    }//GEN-LAST:event_FieldTXT_NombrePersonaActionPerformed

    private void FieldTXT_CedulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FieldTXT_CedulaActionPerformed

    }//GEN-LAST:event_FieldTXT_CedulaActionPerformed

    private void COMBOBX_NivelCiclistaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_COMBOBX_NivelCiclistaActionPerformed

    }//GEN-LAST:event_COMBOBX_NivelCiclistaActionPerformed

    
    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(frmDatosCiclista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmDatosCiclista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmDatosCiclista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmDatosCiclista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmDatosCiclista().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup BTNGroup_Sexo;
    private javax.swing.JButton BTN_GuardarDatosCiclista;
    private javax.swing.JButton BTN_SiguienteCiclista1;
    private javax.swing.JComboBox<String> COMBOBX_NivelCiclista;
    private javax.swing.JTextField FieldTXT_ApellidoPersona;
    private javax.swing.JTextField FieldTXT_Cedula;
    private javax.swing.JTextField FieldTXT_Edad;
    private javax.swing.JTextField FieldTXT_IDAtleta;
    private javax.swing.JTextField FieldTXT_NombrePersona;
    private javax.swing.JLabel LBL_AgregarCiclista;
    private javax.swing.JLabel LBL_AgregarNuevaPersona;
    private javax.swing.JLabel LBL_ApellidoPersona;
    private javax.swing.JLabel LBL_AñoNacimiento;
    private javax.swing.JLabel LBL_Ciclista_IngreseSiguientesDatos;
    private javax.swing.JLabel LBL_DiaNacimiento;
    private javax.swing.JLabel LBL_Edad;
    private javax.swing.JLabel LBL_FechaNacimiento;
    private javax.swing.JLabel LBL_IDAtleta;
    private javax.swing.JLabel LBL_InfoIngresarDatos;
    private javax.swing.JLabel LBL_MesNacimiento;
    private javax.swing.JLabel LBL_NivelCiclista;
    private javax.swing.JLabel LBL_NombrePersona;
    private javax.swing.JLabel LBL_NumeroDeCedula;
    private javax.swing.JLabel LBL_Persona_IngreseSiguientesDatos;
    private javax.swing.JLabel LBL_Sexo;
    private javax.swing.JRadioButton RadioBTN_Femenino;
    private javax.swing.JRadioButton RadioBTN_Masculino;
    private javax.swing.JSpinner SPNNR_AñoNacimiento;
    private javax.swing.JSpinner SPNNR_DiaNacimiento;
    private javax.swing.JSpinner SPNNR_MesNacimiento;
    private javax.swing.JPanel Tab1_DatosPersona;
    private javax.swing.JPanel Tab2_DatosCiclista;
    private javax.swing.JTabbedPane Tabs_DatosCiclista;
    // End of variables declaration//GEN-END:variables
}
