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
import javax.swing.*;

//Creacion de la clase
public class frmDatosVuelta extends javax.swing.JFrame {

    //Constructor
    public frmDatosVuelta() {
        initComponents();
        this.setLocationRelativeTo(null);
        Tabs_DatosVuelta.setEnabledAt(1, false);
        Tabs_DatosVuelta.setEnabledAt(2, false);
        Tabs_DatosVuelta.setEnabledAt(3, false);
        Tabs_DatosVuelta.setEnabledAt(4, false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Tabs_DatosVuelta = new javax.swing.JTabbedPane();
        Tab_FechaPractica = new javax.swing.JPanel();
        LBL_IngreseFechaPractica = new javax.swing.JLabel();
        BTN_FechaPractica_Siguiente = new javax.swing.JButton();
        LBL_DiaPractica = new javax.swing.JLabel();
        LBL_MesPractica = new javax.swing.JLabel();
        LBL_AñoPractica = new javax.swing.JLabel();
        SPNNR_DiaPractica = new javax.swing.JSpinner();
        SPNNR_MesPractica = new javax.swing.JSpinner();
        SPNNR_AñoPractica = new javax.swing.JSpinner();
        Tab_Atleta = new javax.swing.JPanel();
        LBL_IngreseIDAtleta = new javax.swing.JLabel();
        FieldTXT_IDAtleta = new javax.swing.JTextField();
        BTN_Atleta_Siguiente = new javax.swing.JButton();
        Tab_Vuelta1 = new javax.swing.JPanel();
        LBL_IngreseVuelta1 = new javax.swing.JLabel();
        BTN_Vuelta1_Siguiente = new javax.swing.JButton();
        SPNNR_MinutosVuelta1 = new javax.swing.JSpinner();
        SPNNR_SegundosVuelta1 = new javax.swing.JSpinner();
        LBL_MinutosVuelta1 = new javax.swing.JLabel();
        LBL_SegundosVuelta1 = new javax.swing.JLabel();
        Tab_Vuelta2 = new javax.swing.JPanel();
        LBL_IngreseVuelta2 = new javax.swing.JLabel();
        BTN_Vuelta2_Siguiente = new javax.swing.JButton();
        SPNNR_MinutosVuelta2 = new javax.swing.JSpinner();
        SPNNR_SegundosVuelta2 = new javax.swing.JSpinner();
        LBL_MinutosVuelta2 = new javax.swing.JLabel();
        LBL_SegundosVuelta2 = new javax.swing.JLabel();
        Tab_Vuelta3 = new javax.swing.JPanel();
        LBL_IngreseVuelta3 = new javax.swing.JLabel();
        BTN_Vuelta3_Guardar = new javax.swing.JButton();
        SPNNR_MinutosVuelta3 = new javax.swing.JSpinner();
        SPNNR_SegundosVuelta3 = new javax.swing.JSpinner();
        LBL_MinutosVuelta3 = new javax.swing.JLabel();
        LBL_SegundosVuelta3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Ingrese Datos de la Vuelta");
        setBackground(new java.awt.Color(255, 255, 255));
        setMaximumSize(new java.awt.Dimension(400, 480));
        setMinimumSize(new java.awt.Dimension(400, 480));

        Tabs_DatosVuelta.setBackground(new java.awt.Color(255, 255, 255));
        Tabs_DatosVuelta.setMaximumSize(new java.awt.Dimension(400, 480));
        Tabs_DatosVuelta.setMinimumSize(new java.awt.Dimension(400, 480));
        Tabs_DatosVuelta.setPreferredSize(new java.awt.Dimension(400, 480));

        Tab_FechaPractica.setBackground(new java.awt.Color(255, 255, 255));
        Tab_FechaPractica.setMaximumSize(new java.awt.Dimension(400, 480));
        Tab_FechaPractica.setMinimumSize(new java.awt.Dimension(400, 480));
        Tab_FechaPractica.setPreferredSize(new java.awt.Dimension(400, 480));

        LBL_IngreseFechaPractica.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_IngreseFechaPractica.setText("Ingrese la Fecha de la Practica");

        BTN_FechaPractica_Siguiente.setBackground(new java.awt.Color(255, 255, 255));
        BTN_FechaPractica_Siguiente.setText("Siguiente");
        BTN_FechaPractica_Siguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_FechaPractica_SiguienteActionPerformed(evt);
            }
        });

        LBL_DiaPractica.setText("Dia");

        LBL_MesPractica.setText("Mes");

        LBL_AñoPractica.setText("Año");

        SPNNR_DiaPractica.setModel(new javax.swing.SpinnerNumberModel(1, 1, 31, 1));

        SPNNR_MesPractica.setModel(new javax.swing.SpinnerNumberModel(1, 1, 12, 1));

        SPNNR_AñoPractica.setModel(new javax.swing.SpinnerNumberModel(2020, 2020, 2100, 1));

        javax.swing.GroupLayout Tab_FechaPracticaLayout = new javax.swing.GroupLayout(Tab_FechaPractica);
        Tab_FechaPractica.setLayout(Tab_FechaPracticaLayout);
        Tab_FechaPracticaLayout.setHorizontalGroup(
            Tab_FechaPracticaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_FechaPracticaLayout.createSequentialGroup()
                .addGroup(Tab_FechaPracticaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Tab_FechaPracticaLayout.createSequentialGroup()
                        .addGap(99, 99, 99)
                        .addGroup(Tab_FechaPracticaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Tab_FechaPracticaLayout.createSequentialGroup()
                                .addComponent(BTN_FechaPractica_Siguiente)
                                .addGap(65, 65, 65))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Tab_FechaPracticaLayout.createSequentialGroup()
                                .addGroup(Tab_FechaPracticaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(SPNNR_DiaPractica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(LBL_DiaPractica))
                                .addGap(23, 23, 23)
                                .addGroup(Tab_FechaPracticaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(SPNNR_MesPractica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(LBL_MesPractica))
                                .addGap(18, 18, 18)
                                .addGroup(Tab_FechaPracticaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LBL_AñoPractica)
                                    .addComponent(SPNNR_AñoPractica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 75, Short.MAX_VALUE))
                    .addGroup(Tab_FechaPracticaLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LBL_IngreseFechaPractica, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        Tab_FechaPracticaLayout.setVerticalGroup(
            Tab_FechaPracticaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_FechaPracticaLayout.createSequentialGroup()
                .addGap(113, 113, 113)
                .addComponent(LBL_IngreseFechaPractica)
                .addGap(42, 42, 42)
                .addGroup(Tab_FechaPracticaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LBL_DiaPractica)
                    .addComponent(LBL_MesPractica)
                    .addComponent(LBL_AñoPractica))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Tab_FechaPracticaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SPNNR_DiaPractica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SPNNR_MesPractica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SPNNR_AñoPractica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(48, 48, 48)
                .addComponent(BTN_FechaPractica_Siguiente)
                .addContainerGap(196, Short.MAX_VALUE))
        );

        Tabs_DatosVuelta.addTab("Fecha", Tab_FechaPractica);

        Tab_Atleta.setBackground(new java.awt.Color(255, 255, 255));
        Tab_Atleta.setMaximumSize(new java.awt.Dimension(400, 480));
        Tab_Atleta.setMinimumSize(new java.awt.Dimension(400, 480));

        LBL_IngreseIDAtleta.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_IngreseIDAtleta.setText("Ingrese el ID del Atleta");

        FieldTXT_IDAtleta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FieldTXT_IDAtletaActionPerformed(evt);
            }
        });

        BTN_Atleta_Siguiente.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Atleta_Siguiente.setText("Siguiente");
        BTN_Atleta_Siguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_Atleta_SiguienteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout Tab_AtletaLayout = new javax.swing.GroupLayout(Tab_Atleta);
        Tab_Atleta.setLayout(Tab_AtletaLayout);
        Tab_AtletaLayout.setHorizontalGroup(
            Tab_AtletaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_AtletaLayout.createSequentialGroup()
                .addGroup(Tab_AtletaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Tab_AtletaLayout.createSequentialGroup()
                        .addGap(119, 119, 119)
                        .addGroup(Tab_AtletaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(Tab_AtletaLayout.createSequentialGroup()
                                .addGap(25, 25, 25)
                                .addComponent(BTN_Atleta_Siguiente))
                            .addComponent(FieldTXT_IDAtleta, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(Tab_AtletaLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LBL_IngreseIDAtleta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        Tab_AtletaLayout.setVerticalGroup(
            Tab_AtletaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_AtletaLayout.createSequentialGroup()
                .addGap(165, 165, 165)
                .addComponent(LBL_IngreseIDAtleta)
                .addGap(18, 18, 18)
                .addComponent(FieldTXT_IDAtleta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BTN_Atleta_Siguiente)
                .addGap(220, 220, 220))
        );

        Tabs_DatosVuelta.addTab("Atleta", Tab_Atleta);

        Tab_Vuelta1.setBackground(new java.awt.Color(255, 255, 255));
        Tab_Vuelta1.setMaximumSize(new java.awt.Dimension(400, 480));
        Tab_Vuelta1.setMinimumSize(new java.awt.Dimension(400, 480));
        Tab_Vuelta1.setPreferredSize(new java.awt.Dimension(400, 480));

        LBL_IngreseVuelta1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_IngreseVuelta1.setText("Ingrese el Tiempo de la Primera Vuelta");

        BTN_Vuelta1_Siguiente.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Vuelta1_Siguiente.setText("Siguiente");
        BTN_Vuelta1_Siguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_Vuelta1_SiguienteActionPerformed(evt);
            }
        });

        SPNNR_MinutosVuelta1.setModel(new javax.swing.SpinnerNumberModel(0, 0, 3, 1));

        SPNNR_SegundosVuelta1.setModel(new javax.swing.SpinnerNumberModel(0, 0, 59, 1));

        LBL_MinutosVuelta1.setText("Minutos y");

        LBL_SegundosVuelta1.setText("Segundos");

        javax.swing.GroupLayout Tab_Vuelta1Layout = new javax.swing.GroupLayout(Tab_Vuelta1);
        Tab_Vuelta1.setLayout(Tab_Vuelta1Layout);
        Tab_Vuelta1Layout.setHorizontalGroup(
            Tab_Vuelta1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_Vuelta1Layout.createSequentialGroup()
                .addGroup(Tab_Vuelta1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Tab_Vuelta1Layout.createSequentialGroup()
                        .addGroup(Tab_Vuelta1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(Tab_Vuelta1Layout.createSequentialGroup()
                                .addGap(70, 70, 70)
                                .addComponent(SPNNR_MinutosVuelta1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(LBL_MinutosVuelta1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(SPNNR_SegundosVuelta1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(LBL_SegundosVuelta1))
                            .addGroup(Tab_Vuelta1Layout.createSequentialGroup()
                                .addGap(145, 145, 145)
                                .addComponent(BTN_Vuelta1_Siguiente)))
                        .addGap(0, 61, Short.MAX_VALUE))
                    .addGroup(Tab_Vuelta1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LBL_IngreseVuelta1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        Tab_Vuelta1Layout.setVerticalGroup(
            Tab_Vuelta1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_Vuelta1Layout.createSequentialGroup()
                .addGap(165, 165, 165)
                .addComponent(LBL_IngreseVuelta1)
                .addGap(18, 18, 18)
                .addGroup(Tab_Vuelta1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SPNNR_MinutosVuelta1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LBL_MinutosVuelta1)
                    .addComponent(SPNNR_SegundosVuelta1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LBL_SegundosVuelta1))
                .addGap(60, 60, 60)
                .addComponent(BTN_Vuelta1_Siguiente)
                .addContainerGap())
        );

        Tabs_DatosVuelta.addTab("Vuelta 1", Tab_Vuelta1);

        Tab_Vuelta2.setBackground(new java.awt.Color(255, 255, 255));
        Tab_Vuelta2.setMaximumSize(new java.awt.Dimension(400, 480));
        Tab_Vuelta2.setMinimumSize(new java.awt.Dimension(400, 480));

        LBL_IngreseVuelta2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_IngreseVuelta2.setText("Ingrese el Tiempo de la Segunda Vuelta");

        BTN_Vuelta2_Siguiente.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Vuelta2_Siguiente.setText("Siguiente");
        BTN_Vuelta2_Siguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_Vuelta2_SiguienteActionPerformed(evt);
            }
        });

        SPNNR_MinutosVuelta2.setModel(new javax.swing.SpinnerNumberModel(0, 0, 3, 1));

        SPNNR_SegundosVuelta2.setModel(new javax.swing.SpinnerNumberModel(0, 0, 59, 1));

        LBL_MinutosVuelta2.setText("Minutos y");

        LBL_SegundosVuelta2.setText("Segundos");

        javax.swing.GroupLayout Tab_Vuelta2Layout = new javax.swing.GroupLayout(Tab_Vuelta2);
        Tab_Vuelta2.setLayout(Tab_Vuelta2Layout);
        Tab_Vuelta2Layout.setHorizontalGroup(
            Tab_Vuelta2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_Vuelta2Layout.createSequentialGroup()
                .addGroup(Tab_Vuelta2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Tab_Vuelta2Layout.createSequentialGroup()
                        .addGap(145, 145, 145)
                        .addComponent(BTN_Vuelta2_Siguiente))
                    .addGroup(Tab_Vuelta2Layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addComponent(SPNNR_MinutosVuelta2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LBL_MinutosVuelta2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(SPNNR_SegundosVuelta2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LBL_SegundosVuelta2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Tab_Vuelta2Layout.createSequentialGroup()
                .addComponent(LBL_IngreseVuelta2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        Tab_Vuelta2Layout.setVerticalGroup(
            Tab_Vuelta2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_Vuelta2Layout.createSequentialGroup()
                .addGap(165, 165, 165)
                .addComponent(LBL_IngreseVuelta2)
                .addGap(18, 18, 18)
                .addGroup(Tab_Vuelta2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SPNNR_MinutosVuelta2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LBL_MinutosVuelta2)
                    .addComponent(SPNNR_SegundosVuelta2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LBL_SegundosVuelta2))
                .addGap(60, 60, 60)
                .addComponent(BTN_Vuelta2_Siguiente)
                .addContainerGap())
        );

        Tabs_DatosVuelta.addTab("Vuelta 2", Tab_Vuelta2);

        Tab_Vuelta3.setBackground(new java.awt.Color(255, 255, 255));

        LBL_IngreseVuelta3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_IngreseVuelta3.setText("Ingrese el Tiempo de la Ultima Vuelta");

        BTN_Vuelta3_Guardar.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Vuelta3_Guardar.setText("Guardar");
        BTN_Vuelta3_Guardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_Vuelta3_GuardarActionPerformed(evt);
            }
        });

        SPNNR_MinutosVuelta3.setModel(new javax.swing.SpinnerNumberModel(0, 0, 3, 1));

        SPNNR_SegundosVuelta3.setModel(new javax.swing.SpinnerNumberModel(0, 0, 59, 1));

        LBL_MinutosVuelta3.setText("Minutos y");

        LBL_SegundosVuelta3.setText("Segundos");

        javax.swing.GroupLayout Tab_Vuelta3Layout = new javax.swing.GroupLayout(Tab_Vuelta3);
        Tab_Vuelta3.setLayout(Tab_Vuelta3Layout);
        Tab_Vuelta3Layout.setHorizontalGroup(
            Tab_Vuelta3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_Vuelta3Layout.createSequentialGroup()
                .addGroup(Tab_Vuelta3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Tab_Vuelta3Layout.createSequentialGroup()
                        .addGap(145, 145, 145)
                        .addComponent(BTN_Vuelta3_Guardar))
                    .addGroup(Tab_Vuelta3Layout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addComponent(SPNNR_MinutosVuelta3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LBL_MinutosVuelta3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(SPNNR_SegundosVuelta3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LBL_SegundosVuelta3)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Tab_Vuelta3Layout.createSequentialGroup()
                .addComponent(LBL_IngreseVuelta3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        Tab_Vuelta3Layout.setVerticalGroup(
            Tab_Vuelta3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab_Vuelta3Layout.createSequentialGroup()
                .addGap(165, 165, 165)
                .addComponent(LBL_IngreseVuelta3)
                .addGap(18, 18, 18)
                .addGroup(Tab_Vuelta3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SPNNR_MinutosVuelta3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LBL_MinutosVuelta3)
                    .addComponent(SPNNR_SegundosVuelta3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LBL_SegundosVuelta3))
                .addGap(60, 60, 60)
                .addComponent(BTN_Vuelta3_Guardar)
                .addContainerGap())
        );

        Tabs_DatosVuelta.addTab("Vuelta 3", Tab_Vuelta3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Tabs_DatosVuelta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Tabs_DatosVuelta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    //Si el boton siguiente en la introduccion de la fecha es presionado...
    private void BTN_FechaPractica_SiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_FechaPractica_SiguienteActionPerformed
        Tabs_DatosVuelta.setEnabledAt(0, false);
        Tabs_DatosVuelta.setEnabledAt(1, true);
        Tabs_DatosVuelta.setSelectedIndex(1);
        //Se alteran los atributos de algunos componentes del GUI y se envia el usuario al ID.
    }//GEN-LAST:event_BTN_FechaPractica_SiguienteActionPerformed

    private void FieldTXT_IDAtletaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FieldTXT_IDAtletaActionPerformed

    }//GEN-LAST:event_FieldTXT_IDAtletaActionPerformed

    //Cuando el boton siguiente en la pantalla del ingreso del ciclista es presionado
    private void BTN_Atleta_SiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_Atleta_SiguienteActionPerformed
        //Se verifica si el espacio esta en blanco
        if (Metodo.EspaciosEnBlanco(FieldTXT_IDAtleta.getText()) == true )
        {
            //Si esta en blanco, se lanza un mensaje al usuario.
            JOptionPane.showMessageDialog(this, "Por favor ingrese un ID.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }   
        //Se verifica que el ID exista en el archivo de Atletas
        else if ( !FieldTXT_IDAtleta.getText().equals(Metodo.LeerArchivo(1, "Atletas.txt", FieldTXT_IDAtleta.getText(), null, null, 0, "0")) )
        {   
            //Si no existe, se lanza un mensaje al usuario.
            JOptionPane.showMessageDialog(this, "Ese ID no existe.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }    
        else try
        {    
            //Se debe verificar si el Atleta ya entreno en esta fecha.
            //Se lee el archivo en modo 3, se convierte el valor retornado a Entero. Si este entero es mayor o igual a 3, significa que el atleta ya entreno.
            if (Integer.parseInt(Metodo.LeerArchivo(3, "Vueltas.txt", null, FieldTXT_IDAtleta.getText(), Metodo.ExtraerFecha(SPNNR_DiaPractica.getValue(), SPNNR_MesPractica.getValue(), SPNNR_AñoPractica.getValue()), 0, "0")) >= 3)
            {
                    
                            JOptionPane.showMessageDialog(this, "Ese atleta ya entreno en esta fecha.", "ERROR", JOptionPane.ERROR_MESSAGE);
                            Tabs_DatosVuelta.setSelectedIndex(0); //Se devuelve al usuario para que introduzca una fecha o atleta diferente.
                            Tabs_DatosVuelta.setEnabledAt(1, false);
                            Tabs_DatosVuelta.setEnabledAt(0, true);
            }
            else //De otro modo, se continua con la ejecucion
            {    
                            Tabs_DatosVuelta.setEnabledAt(1, false);
                            Tabs_DatosVuelta.setEnabledAt(2, true);
                            Tabs_DatosVuelta.setSelectedIndex(2);
            }
        }    
        catch (Exception ex)   
        {
            //La conversion del dato obtenido del archivo puede arrojar excepcion en la primera ocasion si vueltas.txt no tiene datos
            //En ese caso, es imposible que el atleta ya haya entrenado y se debe continuar con la ejecucion igualmente.
            Tabs_DatosVuelta.setEnabledAt(1, false);
            Tabs_DatosVuelta.setEnabledAt(2, true);
            Tabs_DatosVuelta.setSelectedIndex(2);
        }      
    }//GEN-LAST:event_BTN_Atleta_SiguienteActionPerformed

    //Boton siguiente de vuelta 1: envia el usuario a la vuelta 2.
    private void BTN_Vuelta1_SiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_Vuelta1_SiguienteActionPerformed
        Tabs_DatosVuelta.setEnabledAt(2, false);
        Tabs_DatosVuelta.setEnabledAt(3, true);
        Tabs_DatosVuelta.setSelectedIndex(3);

    }//GEN-LAST:event_BTN_Vuelta1_SiguienteActionPerformed

    //Boton siguiente de vuelta 2: envia el usuario a la vuelta 3.
    private void BTN_Vuelta2_SiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_Vuelta2_SiguienteActionPerformed
        Tabs_DatosVuelta.setEnabledAt(3, false);
        Tabs_DatosVuelta.setEnabledAt(4, true);
        Tabs_DatosVuelta.setSelectedIndex(4);

    }//GEN-LAST:event_BTN_Vuelta2_SiguienteActionPerformed

    //Boton guardar de vuelta 3...
    private void BTN_Vuelta3_GuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_Vuelta3_GuardarActionPerformed
        //Se verifica si todos los valores de las vueltas estan en 0 (si es asi, no se registra el entrenamiento)
        if ( Metodo.TresVueltasEnBlanco((Integer)SPNNR_MinutosVuelta1.getValue(), (Integer)SPNNR_SegundosVuelta1.getValue(), (Integer)SPNNR_MinutosVuelta2.getValue(), (Integer)SPNNR_SegundosVuelta2.getValue(), (Integer)SPNNR_MinutosVuelta3.getValue(), (Integer)SPNNR_SegundosVuelta3.getValue()) == true )
        {
            JOptionPane.showMessageDialog(this, "Ingrese atletas que si hayan entrenado.", "3 Vueltas en 0:00", JOptionPane.INFORMATION_MESSAGE);
            Tabs_DatosVuelta.setEnabledAt(4, false);
            Tabs_DatosVuelta.setEnabledAt(1, true);
            Tabs_DatosVuelta.setSelectedIndex(1);
        }
        else
        {    
            //Se crea el archivo donde se guardaran la informacion de las vueltas
            Metodo.CrearArchivo("Vueltas.txt");

                //Se extrae toda la informacion obtenida del formulario (y se guarda).
                //Vuelta 1
                Metodo.CrearNuevoObjeto(3, 
                        null, null, null, null, null, null, null, null, //Parametros del metodo que no se usan en modo 3
                        Integer.parseInt(FieldTXT_IDAtleta.getText()),
                        Metodo.ExtraerFecha(SPNNR_DiaPractica.getValue(), SPNNR_MesPractica.getValue(), SPNNR_AñoPractica.getValue()), 
                        1, 
                        (Integer)SPNNR_MinutosVuelta1.getValue(), 
                        (Integer)SPNNR_SegundosVuelta1.getValue());
                
                //Vuelta 2
                Metodo.CrearNuevoObjeto(3, 
                        null, null, null, null, null, null, null, null, 
                        Integer.parseInt(FieldTXT_IDAtleta.getText()),
                        Metodo.ExtraerFecha(SPNNR_DiaPractica.getValue(), SPNNR_MesPractica.getValue(), SPNNR_AñoPractica.getValue()), 
                        2, 
                        (Integer)SPNNR_MinutosVuelta2.getValue(), 
                        (Integer)SPNNR_SegundosVuelta2.getValue());
                
                //Vuelta 3
                Metodo.CrearNuevoObjeto(3, 
                        null, null, null, null, null, null, null, null, 
                        Integer.parseInt(FieldTXT_IDAtleta.getText()),
                        Metodo.ExtraerFecha(SPNNR_DiaPractica.getValue(), SPNNR_MesPractica.getValue(), SPNNR_AñoPractica.getValue()), 
                        3, 
                        (Integer)SPNNR_MinutosVuelta3.getValue(), 
                        (Integer)SPNNR_SegundosVuelta3.getValue());
                
                
                //Se permite la posibilidad de ingresar las vueltas de otro atleta para obtener jornadas completas de entrenamiento.
                int confirmacion = JOptionPane.showConfirmDialog(this, "¿Desea ingresar las vueltas de otro atleta?", "Se ha guardado la informacion", JOptionPane.YES_NO_OPTION);
                if ( confirmacion == JOptionPane.YES_OPTION)
                {    
                    Tabs_DatosVuelta.setEnabledAt(4, false);
                    Tabs_DatosVuelta.setEnabledAt(1, true);
                    Tabs_DatosVuelta.setSelectedIndex(1);
                }
                else if (confirmacion == JOptionPane.NO_OPTION)
                {
                    dispose();
                }    
        }        
    }//GEN-LAST:event_BTN_Vuelta3_GuardarActionPerformed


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
            java.util.logging.Logger.getLogger(frmDatosVuelta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmDatosVuelta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmDatosVuelta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmDatosVuelta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmDatosVuelta().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTN_Atleta_Siguiente;
    private javax.swing.JButton BTN_FechaPractica_Siguiente;
    private javax.swing.JButton BTN_Vuelta1_Siguiente;
    private javax.swing.JButton BTN_Vuelta2_Siguiente;
    private javax.swing.JButton BTN_Vuelta3_Guardar;
    private javax.swing.JTextField FieldTXT_IDAtleta;
    private javax.swing.JLabel LBL_AñoPractica;
    private javax.swing.JLabel LBL_DiaPractica;
    private javax.swing.JLabel LBL_IngreseFechaPractica;
    private javax.swing.JLabel LBL_IngreseIDAtleta;
    private javax.swing.JLabel LBL_IngreseVuelta1;
    private javax.swing.JLabel LBL_IngreseVuelta2;
    private javax.swing.JLabel LBL_IngreseVuelta3;
    private javax.swing.JLabel LBL_MesPractica;
    private javax.swing.JLabel LBL_MinutosVuelta1;
    private javax.swing.JLabel LBL_MinutosVuelta2;
    private javax.swing.JLabel LBL_MinutosVuelta3;
    private javax.swing.JLabel LBL_SegundosVuelta1;
    private javax.swing.JLabel LBL_SegundosVuelta2;
    private javax.swing.JLabel LBL_SegundosVuelta3;
    private javax.swing.JSpinner SPNNR_AñoPractica;
    private javax.swing.JSpinner SPNNR_DiaPractica;
    private javax.swing.JSpinner SPNNR_MesPractica;
    private javax.swing.JSpinner SPNNR_MinutosVuelta1;
    private javax.swing.JSpinner SPNNR_MinutosVuelta2;
    private javax.swing.JSpinner SPNNR_MinutosVuelta3;
    private javax.swing.JSpinner SPNNR_SegundosVuelta1;
    private javax.swing.JSpinner SPNNR_SegundosVuelta2;
    private javax.swing.JSpinner SPNNR_SegundosVuelta3;
    private javax.swing.JPanel Tab_Atleta;
    private javax.swing.JPanel Tab_FechaPractica;
    private javax.swing.JPanel Tab_Vuelta1;
    private javax.swing.JPanel Tab_Vuelta2;
    private javax.swing.JPanel Tab_Vuelta3;
    private javax.swing.JTabbedPane Tabs_DatosVuelta;
    // End of variables declaration//GEN-END:variables
}
