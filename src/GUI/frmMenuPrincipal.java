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
import Clases.Metodo;
import javax.swing.JOptionPane;

//Creacion de la clase
public class frmMenuPrincipal extends javax.swing.JFrame {
        
    //Constructor
    public frmMenuPrincipal() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Panel_MenuPrincipal = new javax.swing.JPanel();
        LBL_VelodromoDeCostaRica = new javax.swing.JLabel();
        LBL_GestionTiemposEntrenamiento = new javax.swing.JLabel();
        LBL_MenuPrincipal = new javax.swing.JLabel();
        BTN_IngresarDatosCiclista = new javax.swing.JButton();
        BTN_IngresarDatosVuelta = new javax.swing.JButton();
        BTN_VerDatosVuelta = new javax.swing.JButton();
        BTN_VerReporte = new javax.swing.JButton();
        BTN_Salir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menu Principal");
        setBackground(new java.awt.Color(255, 255, 255));

        Panel_MenuPrincipal.setBackground(new java.awt.Color(255, 255, 255));

        LBL_VelodromoDeCostaRica.setBackground(new java.awt.Color(255, 255, 255));
        LBL_VelodromoDeCostaRica.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_VelodromoDeCostaRica.setText("Velodromo de Costa Rica");

        LBL_GestionTiemposEntrenamiento.setBackground(new java.awt.Color(255, 255, 255));
        LBL_GestionTiemposEntrenamiento.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_GestionTiemposEntrenamiento.setText("Gestion de Tiempos de Entrenamiento");

        LBL_MenuPrincipal.setBackground(new java.awt.Color(255, 255, 255));
        LBL_MenuPrincipal.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_MenuPrincipal.setText("=MENU PRINCIPAL=");

        BTN_IngresarDatosCiclista.setBackground(new java.awt.Color(255, 255, 255));
        BTN_IngresarDatosCiclista.setText("Ingresar Un Nuevo Ciclista");
        BTN_IngresarDatosCiclista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_IngresarDatosCiclistaActionPerformed(evt);
            }
        });

        BTN_IngresarDatosVuelta.setBackground(new java.awt.Color(255, 255, 255));
        BTN_IngresarDatosVuelta.setText("Ingresar Datos de Vueltas");
        BTN_IngresarDatosVuelta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_IngresarDatosVueltaActionPerformed(evt);
            }
        });

        BTN_VerDatosVuelta.setBackground(new java.awt.Color(255, 255, 255));
        BTN_VerDatosVuelta.setText("Ver Todas Las Vueltas");
        BTN_VerDatosVuelta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_VerDatosVueltaActionPerformed(evt);
            }
        });

        BTN_VerReporte.setBackground(new java.awt.Color(255, 255, 255));
        BTN_VerReporte.setText("Generar Reporte de Entrenamiento");
        BTN_VerReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_VerReporteActionPerformed(evt);
            }
        });

        BTN_Salir.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Salir.setText("Salir");
        BTN_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_SalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout Panel_MenuPrincipalLayout = new javax.swing.GroupLayout(Panel_MenuPrincipal);
        Panel_MenuPrincipal.setLayout(Panel_MenuPrincipalLayout);
        Panel_MenuPrincipalLayout.setHorizontalGroup(
            Panel_MenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel_MenuPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Panel_MenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(BTN_Salir, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BTN_VerDatosVuelta, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE)
                    .addComponent(BTN_VerReporte, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE)
                    .addComponent(BTN_IngresarDatosCiclista, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BTN_IngresarDatosVuelta, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE))
                .addContainerGap())
            .addComponent(LBL_VelodromoDeCostaRica, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(LBL_GestionTiemposEntrenamiento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(LBL_MenuPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        Panel_MenuPrincipalLayout.setVerticalGroup(
            Panel_MenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Panel_MenuPrincipalLayout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(LBL_VelodromoDeCostaRica, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LBL_GestionTiemposEntrenamiento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LBL_MenuPrincipal)
                .addGap(36, 36, 36)
                .addComponent(BTN_IngresarDatosCiclista)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BTN_IngresarDatosVuelta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BTN_VerDatosVuelta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BTN_VerReporte)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BTN_Salir)
                .addGap(89, 89, 89))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel_MenuPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel_MenuPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTN_IngresarDatosCiclistaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_IngresarDatosCiclistaActionPerformed
        BTN_IngresarDatosVuelta.setEnabled(true); //Cuando se presiona el primer boton, se habilita el segundo.      
        new frmDatosCiclista().setVisible(true); //Se crea el objeto de la pantalla y se vuelve visible.
    }//GEN-LAST:event_BTN_IngresarDatosCiclistaActionPerformed

    private void BTN_IngresarDatosVueltaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_IngresarDatosVueltaActionPerformed
        if(Metodo.ArchivoExiste("Atletas.txt") == true) //Primero se checkea que realmente se hayan introducido datos. (basado en la existencia del archivo.)
        {    
            BTN_VerDatosVuelta.setEnabled(true); //Cuando se presiona el segundo boton, se habilita el tercero.
            new frmDatosVuelta().setVisible(true); //Se crea el objeto de la pantalla y se vuelve visible.
        }
        else
        {
            JOptionPane.showMessageDialog(this, "Usted aun no ha ingresado ciclistas.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }       
    }//GEN-LAST:event_BTN_IngresarDatosVueltaActionPerformed

    private void BTN_VerDatosVueltaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_VerDatosVueltaActionPerformed
        if(Metodo.ArchivoExiste("Vueltas.txt") == true)
        {    
            new frmVerDatosVuelta().setVisible(true); //Se crea el objeto de la pantalla y se vuelve visible.
        }
        else
        {
             JOptionPane.showMessageDialog(this, "Usted aun no ha ingresado vueltas.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }    
    }//GEN-LAST:event_BTN_VerDatosVueltaActionPerformed

    private void BTN_VerReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_VerReporteActionPerformed
        // TODO add your handling code here:
        if(Metodo.ArchivoExiste("Vueltas.txt") == true)
        {    
        new frmGenerarReporte().setVisible(true); //Se crea el objeto de la pantalla y se vuelve visible.
        }
        else
        {
             JOptionPane.showMessageDialog(this, "Usted aun no ha ingresado vueltas.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }    
    }//GEN-LAST:event_BTN_VerReporteActionPerformed

    private void BTN_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_SalirActionPerformed
        System.exit(0); //Si se presiona salir, se finaliza el programa.
    }//GEN-LAST:event_BTN_SalirActionPerformed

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
            java.util.logging.Logger.getLogger(frmMenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmMenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmMenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmMenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTN_IngresarDatosCiclista;
    private javax.swing.JButton BTN_IngresarDatosVuelta;
    private javax.swing.JButton BTN_Salir;
    private javax.swing.JButton BTN_VerDatosVuelta;
    private javax.swing.JButton BTN_VerReporte;
    private javax.swing.JLabel LBL_GestionTiemposEntrenamiento;
    private javax.swing.JLabel LBL_MenuPrincipal;
    private javax.swing.JLabel LBL_VelodromoDeCostaRica;
    private javax.swing.JPanel Panel_MenuPrincipal;
    // End of variables declaration//GEN-END:variables
}
