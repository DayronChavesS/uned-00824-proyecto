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
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Clases.Metodo;

//Creacion de la clase
public class frmGenerarReporte extends javax.swing.JFrame {

    //Constructor
    public frmGenerarReporte() {
        initComponents();
        this.setLocationRelativeTo(null);
        Tabs_Reporte.setEnabledAt(1, false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Tabs_Reporte = new javax.swing.JTabbedPane();
        Tab_FechaReporte = new javax.swing.JPanel();
        LBL_IngresarFechaSiNo = new javax.swing.JLabel();
        LBL_FechaReporteInfo = new javax.swing.JLabel();
        TGGL_Fecha = new javax.swing.JToggleButton();
        LBL_IngreseFechaReporte = new javax.swing.JLabel();
        SPNNR_AñoReporte = new javax.swing.JSpinner();
        SPNNR_MesReporte = new javax.swing.JSpinner();
        SPNNR_DiaReporte = new javax.swing.JSpinner();
        LBL_AñoReporte = new javax.swing.JLabel();
        LBL_MesReporte = new javax.swing.JLabel();
        LBL_DiaReporte = new javax.swing.JLabel();
        BTN_FechaReporte_Aceptar = new javax.swing.JButton();
        Tab_Reporte = new javax.swing.JPanel();
        Panel_TablaReporte = new javax.swing.JScrollPane();
        Tabla_Reporte = new javax.swing.JTable();
        BTN_ReporteSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Reporte");
        setBackground(new java.awt.Color(255, 255, 255));

        Tabs_Reporte.setBackground(new java.awt.Color(255, 255, 255));
        Tabs_Reporte.setPreferredSize(new java.awt.Dimension(400, 530));

        Tab_FechaReporte.setBackground(new java.awt.Color(255, 255, 255));

        LBL_IngresarFechaSiNo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_IngresarFechaSiNo.setText("¿Desea Ingresar Una Fecha?");

        LBL_FechaReporteInfo.setBackground(new java.awt.Color(255, 255, 255));
        LBL_FechaReporteInfo.setFont(new java.awt.Font("Dialog", 0, 10)); // NOI18N
        LBL_FechaReporteInfo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_FechaReporteInfo.setText("Si no ingresa una fecha, se generaran todas.");

        TGGL_Fecha.setBackground(new java.awt.Color(255, 255, 255));
        TGGL_Fecha.setText("Si");
        TGGL_Fecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TGGL_FechaActionPerformed(evt);
            }
        });

        LBL_IngreseFechaReporte.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_IngreseFechaReporte.setText("Ingrese la Fecha del Reporte");

        SPNNR_AñoReporte.setModel(new javax.swing.SpinnerNumberModel(2020, 2020, 2100, 1));

        SPNNR_MesReporte.setModel(new javax.swing.SpinnerNumberModel(1, 1, 12, 1));

        SPNNR_DiaReporte.setModel(new javax.swing.SpinnerNumberModel(1, 1, 31, 1));

        LBL_AñoReporte.setText("Año");

        LBL_MesReporte.setText("Mes");

        LBL_DiaReporte.setText("Dia");

        BTN_FechaReporte_Aceptar.setBackground(new java.awt.Color(255, 255, 255));
        BTN_FechaReporte_Aceptar.setText("Aceptar");
        BTN_FechaReporte_Aceptar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_FechaReporte_AceptarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout Tab_FechaReporteLayout = new javax.swing.GroupLayout(Tab_FechaReporte);
        Tab_FechaReporte.setLayout(Tab_FechaReporteLayout);
        Tab_FechaReporteLayout.setHorizontalGroup(
            Tab_FechaReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_FechaReporteLayout.createSequentialGroup()
                .addGroup(Tab_FechaReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Tab_FechaReporteLayout.createSequentialGroup()
                        .addGap(174, 174, 174)
                        .addComponent(TGGL_Fecha)
                        .addGap(162, 162, 162))
                    .addGroup(Tab_FechaReporteLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(Tab_FechaReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LBL_IngreseFechaReporte, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(LBL_IngresarFechaSiNo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(LBL_FechaReporteInfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Tab_FechaReporteLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(Tab_FechaReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(SPNNR_DiaReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LBL_DiaReporte))
                .addGap(23, 23, 23)
                .addGroup(Tab_FechaReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(SPNNR_MesReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LBL_MesReporte))
                .addGap(18, 18, 18)
                .addGroup(Tab_FechaReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LBL_AñoReporte)
                    .addComponent(SPNNR_AñoReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(91, 91, 91))
            .addGroup(Tab_FechaReporteLayout.createSequentialGroup()
                .addGap(153, 153, 153)
                .addComponent(BTN_FechaReporte_Aceptar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        Tab_FechaReporteLayout.setVerticalGroup(
            Tab_FechaReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_FechaReporteLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(LBL_IngresarFechaSiNo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LBL_FechaReporteInfo)
                .addGap(30, 30, 30)
                .addComponent(TGGL_Fecha)
                .addGap(89, 89, 89)
                .addComponent(LBL_IngreseFechaReporte)
                .addGap(18, 18, 18)
                .addGroup(Tab_FechaReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LBL_DiaReporte)
                    .addComponent(LBL_MesReporte)
                    .addComponent(LBL_AñoReporte))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Tab_FechaReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SPNNR_DiaReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SPNNR_MesReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SPNNR_AñoReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(177, 177, 177)
                .addComponent(BTN_FechaReporte_Aceptar)
                .addContainerGap())
        );

        Tabs_Reporte.addTab("Fecha del Reporte", Tab_FechaReporte);

        Tab_Reporte.setBackground(new java.awt.Color(255, 255, 255));

        Panel_TablaReporte.setBackground(new java.awt.Color(255, 255, 255));

        Tabla_Reporte.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {"", null, null, null},
                {"", null, null, null}
            },
            new String [] {
                "Ciclistas", "Vuelta 1", "Vuelta 2", "Vuelta 3"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        Tabla_Reporte.setGridColor(new java.awt.Color(0, 0, 0));
        Panel_TablaReporte.setViewportView(Tabla_Reporte);

        BTN_ReporteSalir.setBackground(new java.awt.Color(255, 255, 255));
        BTN_ReporteSalir.setText("Salir");
        BTN_ReporteSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_ReporteSalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout Tab_ReporteLayout = new javax.swing.GroupLayout(Tab_Reporte);
        Tab_Reporte.setLayout(Tab_ReporteLayout);
        Tab_ReporteLayout.setHorizontalGroup(
            Tab_ReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_ReporteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Tab_ReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Panel_TablaReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BTN_ReporteSalir, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        Tab_ReporteLayout.setVerticalGroup(
            Tab_ReporteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_ReporteLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Panel_TablaReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 453, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(BTN_ReporteSalir)
                .addContainerGap())
        );

        Tabs_Reporte.addTab("Reporte", Tab_Reporte);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Tabs_Reporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Tabs_Reporte, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTN_FechaReporte_AceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_FechaReporte_AceptarActionPerformed
        //Se configura el modelo de la tabla
        DefaultTableModel ModeloTabla = new DefaultTableModel() 
        {
            @Override
            public boolean isCellEditable(int row, int column) 
            {
                return false; //Se hace que el modelo no sea editable
            }
        };

        //Encabezados
        Object[] NombreColumna = new Object[4];
        NombreColumna[0] = "Ciclistas";
        NombreColumna[1] = "Vuelta 1";
        NombreColumna[2] = "Vuelta 2";
        NombreColumna[3] = "Vuelta 3";
        ModeloTabla.setColumnIdentifiers(NombreColumna);

        //Se setea el modelo de la nueva tabla.
        Tabla_Reporte.setModel(ModeloTabla);
        
        if("Si".equals(TGGL_Fecha.getText())) //Si se ha respondido que si se introducira una fecha.
        {
            //Se obtiene la fecha
            String FechaReporte = Metodo.ExtraerFecha(SPNNR_DiaReporte.getValue(), SPNNR_MesReporte.getValue(), SPNNR_AñoReporte.getValue());
            
            //Se verifica que la fecha exista en "Vueltas.txt"
            if(FechaReporte.equals(Metodo.LeerArchivo(1, "Vueltas.txt", FechaReporte, null, null, 0, null)))
            {
                //Se sabe que para cada fecha solo es posible que exista una sesion de entrenamiento para cada ciclista.
                //Por lo tanto, se procede a crear 3 vectores y llenarles con la informacion del archivo.
                
                //Fila del Ciclista 1
                Object[] Ciclista1 = new Object[4];
                Ciclista1[0] = Metodo.LeerArchivo(4, "Atletas.txt", null, null, null, 1, null); //ID
                Ciclista1[1] = Metodo.LeerArchivo(9, "Vueltas.txt", null, String.valueOf(Ciclista1[0]), FechaReporte, 0, "1"); //Vuelta 1
                Ciclista1[2] = Metodo.LeerArchivo(9, "Vueltas.txt", null, String.valueOf(Ciclista1[0]), FechaReporte, 0, "2"); //Vuelta 2
                Ciclista1[3] = Metodo.LeerArchivo(9, "Vueltas.txt", null, String.valueOf(Ciclista1[0]), FechaReporte, 0, "3"); //Vuelta 3

                //Fila del Ciclista 2
                Object[] Ciclista2 = new Object[4];
                Ciclista2[0] = Metodo.LeerArchivo(4, "Atletas.txt", null, null, null, 2, null); //ID
                Ciclista2[1] = Metodo.LeerArchivo(9, "Vueltas.txt", null, String.valueOf(Ciclista2[0]), FechaReporte, 0, "1"); //Vuelta 1
                Ciclista2[2] = Metodo.LeerArchivo(9, "Vueltas.txt", null, String.valueOf(Ciclista2[0]), FechaReporte, 0, "2"); //Vuelta 2
                Ciclista2[3] = Metodo.LeerArchivo(9, "Vueltas.txt", null, String.valueOf(Ciclista2[0]), FechaReporte, 0, "3"); //Vuelta 3

                //Fila del Ciclista 3
                Object[] Ciclista3 = new Object[4];
                Ciclista3[0] = Metodo.LeerArchivo(4, "Atletas.txt", null, null, null, 3, null); //ID
                Ciclista3[1] = Metodo.LeerArchivo(9, "Vueltas.txt", null, String.valueOf(Ciclista3[0]), FechaReporte, 0, "1"); //Vuelta 1
                Ciclista3[2] = Metodo.LeerArchivo(9, "Vueltas.txt", null, String.valueOf(Ciclista3[0]), FechaReporte, 0, "2"); //Vuelta 2
                Ciclista3[3] = Metodo.LeerArchivo(9, "Vueltas.txt", null, String.valueOf(Ciclista3[0]), FechaReporte, 0, "3"); //Vuelta 3

                //Se añaden a la tabla
                ModeloTabla.addRow(Ciclista1);
                ModeloTabla.addRow(Ciclista2);
                ModeloTabla.addRow(Ciclista3);
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Los atletas aun no han entrenado en esa fecha.", "ERROR", JOptionPane.ERROR_MESSAGE);
            }
            //Se alteran los componentes del GUI para mostrar la nueva pantalla
            Tabs_Reporte.setEnabledAt(0, false);
            Tabs_Reporte.setEnabledAt(1, true);
            Tabs_Reporte.setSelectedIndex(1);
            
        }
        if("No".equals(TGGL_Fecha.getText()) ) //Si se decide no introducir fecha.
        {              
             //Cada sesion de entrenamiento añade 3 registros a Vueltas.txt (uno por cada vuelta), separadas solo por lineas en blanco.
             //Usaremos las lineas en blanco como guia.
             
             //Por lo tanto, contamos el numero de lineas en blanco en el archivo y se divide entre 3 (vueltas), este numero es el numero de entrenamientos que hay en total en el archivo.
             int NumeroDeEntrenamientos = (Integer.parseInt(Metodo.LeerArchivo(7, "Vueltas.txt", "", null, null, 0, null))) / 3;

             try
             {               
                //Segun el numero de entrenamientos, crearemos un ciclo que añade filas a la tabla.
                //Ya que cada fila de la tabla debe componerse de un entrenamiento.
                for ( int i = 0; NumeroDeEntrenamientos > i; i++ )
                {
                   //Cada vez que el ciclo for entre aqui, creara y añadira un nuevo vector con la informacion del archivo.
                   Object[] Ciclista = new Object[4];
                   Ciclista[0] = Metodo.LeerArchivo(10, "Vueltas.txt", null, null, null, i, "0");; //ID
                   Ciclista[1] = Metodo.LeerArchivo(10, "Vueltas.txt", null, null, null, i, "1"); //Vuelta 1
                   Ciclista[2] = Metodo.LeerArchivo(10, "Vueltas.txt", null, null, null, i, "2"); //Vuelta 2
                   Ciclista[3] = Metodo.LeerArchivo(10, "Vueltas.txt", null, null, null, i, "3"); //Vuelta 3
                   ModeloTabla.addRow(Ciclista);
                } 
             }   
             catch (Exception ex)
             {
                JOptionPane.showMessageDialog(this, "Algo salio mal al generar el reporte.", "ERROR", JOptionPane.ERROR_MESSAGE);
             }
             Tabs_Reporte.setEnabledAt(0, false);
             Tabs_Reporte.setEnabledAt(1, true);
             Tabs_Reporte.setSelectedIndex(1);
        }
    }//GEN-LAST:event_BTN_FechaReporte_AceptarActionPerformed

    //Si se toca el boton de introducir o no una fecha
    private void TGGL_FechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TGGL_FechaActionPerformed
        if(TGGL_Fecha.isSelected() == true ) //Si introducir fecha
        {   
            //Se habilitan todos los componentes relacionados a la fecha
            TGGL_Fecha.setText("Si");
            SPNNR_AñoReporte.setEnabled(true);
            SPNNR_MesReporte.setEnabled(true);
            SPNNR_DiaReporte.setEnabled(true);
            LBL_AñoReporte.setEnabled(true);
            LBL_MesReporte.setEnabled(true);
            LBL_DiaReporte.setEnabled(true);
            LBL_IngreseFechaReporte.setEnabled(true);
        }
            
        if(TGGL_Fecha.isSelected() == false)//No introducir fecha
        {   
            //Se deshabilitan todos los componentes relacionados a la fecha
            TGGL_Fecha.setText("No");
            SPNNR_AñoReporte.setEnabled(false);
            SPNNR_MesReporte.setEnabled(false);
            SPNNR_DiaReporte.setEnabled(false);
            LBL_AñoReporte.setEnabled(false);
            LBL_MesReporte.setEnabled(false);
            LBL_DiaReporte.setEnabled(false);
            LBL_IngreseFechaReporte.setEnabled(false);
            
        }        
    }//GEN-LAST:event_TGGL_FechaActionPerformed

    //Si se presiona salir se cierra la ventana liberando todos los recursos.
    private void BTN_ReporteSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_ReporteSalirActionPerformed
        dispose();
    }//GEN-LAST:event_BTN_ReporteSalirActionPerformed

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
            java.util.logging.Logger.getLogger(frmGenerarReporte.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmGenerarReporte.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmGenerarReporte.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmGenerarReporte.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmGenerarReporte().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTN_FechaReporte_Aceptar;
    private javax.swing.JButton BTN_ReporteSalir;
    private javax.swing.JLabel LBL_AñoReporte;
    private javax.swing.JLabel LBL_DiaReporte;
    private javax.swing.JLabel LBL_FechaReporteInfo;
    private javax.swing.JLabel LBL_IngresarFechaSiNo;
    private javax.swing.JLabel LBL_IngreseFechaReporte;
    private javax.swing.JLabel LBL_MesReporte;
    private javax.swing.JScrollPane Panel_TablaReporte;
    private javax.swing.JSpinner SPNNR_AñoReporte;
    private javax.swing.JSpinner SPNNR_DiaReporte;
    private javax.swing.JSpinner SPNNR_MesReporte;
    private javax.swing.JToggleButton TGGL_Fecha;
    private javax.swing.JPanel Tab_FechaReporte;
    private javax.swing.JPanel Tab_Reporte;
    private javax.swing.JTable Tabla_Reporte;
    private javax.swing.JTabbedPane Tabs_Reporte;
    // End of variables declaration//GEN-END:variables
}
