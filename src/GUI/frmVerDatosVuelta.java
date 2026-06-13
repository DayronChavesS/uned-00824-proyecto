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

//Creacion de la clase
public class frmVerDatosVuelta extends javax.swing.JFrame {

    //Constructor
    public frmVerDatosVuelta() {
        this.setLocationRelativeTo(null);
        initComponents();
        Tabs_VerDatosVueltas.setEnabledAt( 1, false);
        Tabs_VerDatosVueltas.setEnabledAt( 2, false);
        AreaTXT_Ciclista1.setText( Metodo.LeerArchivo(6, "Vueltas.txt", null, null, null, 1, "0") );
        AreaTXT_Ciclista2.setText( Metodo.LeerArchivo(6, "Vueltas.txt", null, null, null, 2, "0") );
        AreaTXT_Ciclista3.setText( Metodo.LeerArchivo(6, "Vueltas.txt", null, null, null, 3, "0") );
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Tabs_VerDatosVueltas = new javax.swing.JTabbedPane();
        Tab_VerDatosCiclista1 = new javax.swing.JPanel();
        BTN_Ciclista1Siguiente = new javax.swing.JButton();
        Panel_AreaTXT1 = new javax.swing.JScrollPane();
        AreaTXT_Ciclista1 = new javax.swing.JTextArea();
        Tab_VerDatosCiclista2 = new javax.swing.JPanel();
        Panel_AreaTXT2 = new javax.swing.JScrollPane();
        AreaTXT_Ciclista2 = new javax.swing.JTextArea();
        BTN_Ciclista2Siguiente = new javax.swing.JButton();
        Tab_VerDatosCiclista3 = new javax.swing.JPanel();
        BTN_Salir = new javax.swing.JButton();
        Panel_AreaTXT3 = new javax.swing.JScrollPane();
        AreaTXT_Ciclista3 = new javax.swing.JTextArea();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Vueltas");
        setBackground(new java.awt.Color(255, 255, 255));

        Tabs_VerDatosVueltas.setBackground(new java.awt.Color(255, 255, 255));

        Tab_VerDatosCiclista1.setBackground(new java.awt.Color(255, 255, 255));

        BTN_Ciclista1Siguiente.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Ciclista1Siguiente.setText("Siguiente");
        BTN_Ciclista1Siguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_Ciclista1SiguienteActionPerformed(evt);
            }
        });

        Panel_AreaTXT1.setBackground(new java.awt.Color(255, 255, 255));

        AreaTXT_Ciclista1.setEditable(false);
        AreaTXT_Ciclista1.setColumns(20);
        AreaTXT_Ciclista1.setRows(5);
        Panel_AreaTXT1.setViewportView(AreaTXT_Ciclista1);

        javax.swing.GroupLayout Tab_VerDatosCiclista1Layout = new javax.swing.GroupLayout(Tab_VerDatosCiclista1);
        Tab_VerDatosCiclista1.setLayout(Tab_VerDatosCiclista1Layout);
        Tab_VerDatosCiclista1Layout.setHorizontalGroup(
            Tab_VerDatosCiclista1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_VerDatosCiclista1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Tab_VerDatosCiclista1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(BTN_Ciclista1Siguiente)
                    .addComponent(Panel_AreaTXT1, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29))
        );
        Tab_VerDatosCiclista1Layout.setVerticalGroup(
            Tab_VerDatosCiclista1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_VerDatosCiclista1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Panel_AreaTXT1, javax.swing.GroupLayout.PREFERRED_SIZE, 407, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTN_Ciclista1Siguiente)
                .addContainerGap())
        );

        Tabs_VerDatosVueltas.addTab("Ciclista 1", Tab_VerDatosCiclista1);

        Tab_VerDatosCiclista2.setBackground(new java.awt.Color(255, 255, 255));

        Panel_AreaTXT2.setBackground(new java.awt.Color(255, 255, 255));

        AreaTXT_Ciclista2.setEditable(false);
        AreaTXT_Ciclista2.setColumns(20);
        AreaTXT_Ciclista2.setRows(5);
        Panel_AreaTXT2.setViewportView(AreaTXT_Ciclista2);

        BTN_Ciclista2Siguiente.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Ciclista2Siguiente.setText("Siguiente");
        BTN_Ciclista2Siguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_Ciclista2SiguienteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout Tab_VerDatosCiclista2Layout = new javax.swing.GroupLayout(Tab_VerDatosCiclista2);
        Tab_VerDatosCiclista2.setLayout(Tab_VerDatosCiclista2Layout);
        Tab_VerDatosCiclista2Layout.setHorizontalGroup(
            Tab_VerDatosCiclista2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_VerDatosCiclista2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Tab_VerDatosCiclista2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Panel_AreaTXT2, javax.swing.GroupLayout.DEFAULT_SIZE, 371, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Tab_VerDatosCiclista2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(BTN_Ciclista2Siguiente)))
                .addContainerGap())
        );
        Tab_VerDatosCiclista2Layout.setVerticalGroup(
            Tab_VerDatosCiclista2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_VerDatosCiclista2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Panel_AreaTXT2, javax.swing.GroupLayout.DEFAULT_SIZE, 407, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTN_Ciclista2Siguiente)
                .addContainerGap())
        );

        Tabs_VerDatosVueltas.addTab("Ciclista 2", Tab_VerDatosCiclista2);

        Tab_VerDatosCiclista3.setBackground(new java.awt.Color(255, 255, 255));

        BTN_Salir.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Salir.setText("Salir");
        BTN_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_SalirActionPerformed(evt);
            }
        });

        Panel_AreaTXT3.setBackground(new java.awt.Color(255, 255, 255));

        AreaTXT_Ciclista3.setEditable(false);
        AreaTXT_Ciclista3.setColumns(20);
        AreaTXT_Ciclista3.setRows(5);
        Panel_AreaTXT3.setViewportView(AreaTXT_Ciclista3);

        javax.swing.GroupLayout Tab_VerDatosCiclista3Layout = new javax.swing.GroupLayout(Tab_VerDatosCiclista3);
        Tab_VerDatosCiclista3.setLayout(Tab_VerDatosCiclista3Layout);
        Tab_VerDatosCiclista3Layout.setHorizontalGroup(
            Tab_VerDatosCiclista3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_VerDatosCiclista3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(Tab_VerDatosCiclista3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Panel_AreaTXT3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 371, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Tab_VerDatosCiclista3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(BTN_Salir)))
                .addContainerGap())
        );
        Tab_VerDatosCiclista3Layout.setVerticalGroup(
            Tab_VerDatosCiclista3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_VerDatosCiclista3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Panel_AreaTXT3, javax.swing.GroupLayout.DEFAULT_SIZE, 407, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTN_Salir)
                .addContainerGap())
        );

        Tabs_VerDatosVueltas.addTab("Ciclista 3", Tab_VerDatosCiclista3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Tabs_VerDatosVueltas, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Tabs_VerDatosVueltas)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void BTN_Ciclista2SiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_Ciclista2SiguienteActionPerformed
        Tabs_VerDatosVueltas.setEnabledAt( 1, false);
        Tabs_VerDatosVueltas.setEnabledAt( 2, true);
        Tabs_VerDatosVueltas.setSelectedIndex(2);
    }//GEN-LAST:event_BTN_Ciclista2SiguienteActionPerformed

    private void BTN_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_SalirActionPerformed
        dispose();
    }//GEN-LAST:event_BTN_SalirActionPerformed

    private void BTN_Ciclista1SiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_Ciclista1SiguienteActionPerformed
        Tabs_VerDatosVueltas.setEnabledAt( 0, false);
        Tabs_VerDatosVueltas.setEnabledAt( 1, true);
        Tabs_VerDatosVueltas.setSelectedIndex(1);
    }//GEN-LAST:event_BTN_Ciclista1SiguienteActionPerformed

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
            java.util.logging.Logger.getLogger(frmVerDatosVuelta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmVerDatosVuelta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmVerDatosVuelta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmVerDatosVuelta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmVerDatosVuelta().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea AreaTXT_Ciclista1;
    private javax.swing.JTextArea AreaTXT_Ciclista2;
    private javax.swing.JTextArea AreaTXT_Ciclista3;
    private javax.swing.JButton BTN_Ciclista1Siguiente;
    private javax.swing.JButton BTN_Ciclista2Siguiente;
    private javax.swing.JButton BTN_Salir;
    private javax.swing.JScrollPane Panel_AreaTXT1;
    private javax.swing.JScrollPane Panel_AreaTXT2;
    private javax.swing.JScrollPane Panel_AreaTXT3;
    private javax.swing.JPanel Tab_VerDatosCiclista1;
    private javax.swing.JPanel Tab_VerDatosCiclista2;
    private javax.swing.JPanel Tab_VerDatosCiclista3;
    private javax.swing.JTabbedPane Tabs_VerDatosVueltas;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
