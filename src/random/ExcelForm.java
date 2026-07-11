/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package random;

import java.io.File;
import java.io.IOException;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author jerem
 */
public class ExcelForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ExcelForm.class.getName());

    private javax.swing.JFrame ventanaAnterior;

    /**
     * Creates new form ExcelForm
     */
    public ExcelForm() {
        initComponents();
        jSpinnerTamano.setModel(new javax.swing.SpinnerNumberModel(12, 8, 72, 1));
        jSpinnerFilas.setModel(new javax.swing.SpinnerNumberModel(5, 1, 100, 1));
        jSpinnerColumnas.setModel(new javax.swing.SpinnerNumberModel(5, 1, 26, 1));
        jTableCeldas.setModel(new DefaultTableModel(5, 5));
        setLocationRelativeTo(null);
    }

    /**
     * Creates new form ExcelForm and remembers the window that opened it, so
     * "Volver" can bring it back into view.
     */
    public ExcelForm(javax.swing.JFrame ventanaAnterior) {
        this();
        this.ventanaAnterior = ventanaAnterior;
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent evt) {
                ventanaAnterior.setVisible(true);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelTitulo = new javax.swing.JLabel();
        jTextFieldTitulo = new javax.swing.JTextField();
        jLabelTamano = new javax.swing.JLabel();
        jSpinnerTamano = new javax.swing.JSpinner();
        jLabelTexto = new javax.swing.JLabel();
        jScrollPaneTexto = new javax.swing.JScrollPane();
        jTextAreaTexto = new javax.swing.JTextArea();
        jLabelFilas = new javax.swing.JLabel();
        jSpinnerFilas = new javax.swing.JSpinner();
        jLabelColumnas = new javax.swing.JLabel();
        jSpinnerColumnas = new javax.swing.JSpinner();
        jButtonGenerarTabla = new javax.swing.JButton();
        jScrollPaneTabla = new javax.swing.JScrollPane();
        jTableCeldas = new javax.swing.JTable();
        jButtonGuardar = new javax.swing.JButton();
        jButtonVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Crear documento Excel");

        jLabelTitulo.setText("Título:");

        jLabelTamano.setText("Tamaño de letra:");

        jLabelTexto.setText("Texto:");

        jTextAreaTexto.setColumns(20);
        jTextAreaTexto.setRows(4);
        jScrollPaneTexto.setViewportView(jTextAreaTexto);

        jLabelFilas.setText("Filas:");

        jLabelColumnas.setText("Columnas:");

        jButtonGenerarTabla.setText("Generar tabla");
        jButtonGenerarTabla.addActionListener(this::jButtonGenerarTablaActionPerformed);

        jScrollPaneTabla.setViewportView(jTableCeldas);

        jButtonGuardar.setText("Guardar");
        jButtonGuardar.addActionListener(this::jButtonGuardarActionPerformed);

        jButtonVolver.setText("Volver");
        jButtonVolver.addActionListener(this::jButtonVolverActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPaneTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
                    .addComponent(jScrollPaneTexto, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelTitulo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextFieldTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 373, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelTamano)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinnerTamano, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabelTexto)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelFilas)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinnerFilas, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabelColumnas)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinnerColumnas, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButtonGenerarTabla))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonGuardar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonVolver)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTitulo)
                    .addComponent(jTextFieldTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTamano)
                    .addComponent(jSpinnerTamano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelTexto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPaneTexto, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelFilas)
                    .addComponent(jSpinnerFilas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelColumnas)
                    .addComponent(jSpinnerColumnas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonGenerarTabla))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPaneTabla, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonGuardar)
                    .addComponent(jButtonVolver))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonGenerarTablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonGenerarTablaActionPerformed
        int filas = (Integer) jSpinnerFilas.getValue();
        int columnas = (Integer) jSpinnerColumnas.getValue();
        String[] nombresColumnas = new String[columnas];
        for (int c = 0; c < columnas; c++) {
            nombresColumnas[c] = String.valueOf((char) ('A' + c));
        }
        jTableCeldas.setModel(new DefaultTableModel(nombresColumnas, filas));
    }//GEN-LAST:event_jButtonGenerarTablaActionPerformed

    private void jButtonGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonGuardarActionPerformed
        String titulo = jTextFieldTitulo.getText().trim();
        String texto = jTextAreaTexto.getText();
        int tamano = (Integer) jSpinnerTamano.getValue();

        if (titulo.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ingrese un título.",
                    "Datos incompletos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (jTableCeldas.isEditing()) {
            jTableCeldas.getCellEditor().stopCellEditing();
        }

        int filas = jTableCeldas.getRowCount();
        int columnas = jTableCeldas.getColumnCount();
        String[][] celdas = new String[filas][columnas];
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                Object valor = jTableCeldas.getValueAt(r, c);
                celdas[r][c] = valor == null ? "" : valor.toString();
            }
        }

        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        chooser.setDialogTitle("Guardar documento Excel");
        chooser.setSelectedFile(new File(titulo + ".xlsx"));
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Libro de Excel (*.xlsx)", "xlsx"));

        if (chooser.showSaveDialog(this) == javax.swing.JFileChooser.APPROVE_OPTION) {
            File archivo = chooser.getSelectedFile();
            if (!archivo.getName().toLowerCase().endsWith(".xlsx")) {
                archivo = new File(archivo.getParentFile(), archivo.getName() + ".xlsx");
            }
            try {
                DocumentUtils.saveAsXlsx(archivo, titulo, texto, tamano, celdas);
                javax.swing.JOptionPane.showMessageDialog(this, "Documento guardado en:\n" + archivo.getAbsolutePath());
            } catch (IOException ex) {
                logger.log(java.util.logging.Level.SEVERE, null, ex);
                javax.swing.JOptionPane.showMessageDialog(this, "Error al guardar el documento: " + ex.getMessage(),
                        "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_jButtonGuardarActionPerformed

    private void jButtonVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonVolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_jButtonVolverActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonGenerarTabla;
    private javax.swing.JButton jButtonGuardar;
    private javax.swing.JButton jButtonVolver;
    private javax.swing.JLabel jLabelColumnas;
    private javax.swing.JLabel jLabelFilas;
    private javax.swing.JLabel jLabelTamano;
    private javax.swing.JLabel jLabelTexto;
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JScrollPane jScrollPaneTabla;
    private javax.swing.JScrollPane jScrollPaneTexto;
    private javax.swing.JSpinner jSpinnerColumnas;
    private javax.swing.JSpinner jSpinnerFilas;
    private javax.swing.JSpinner jSpinnerTamano;
    private javax.swing.JTable jTableCeldas;
    private javax.swing.JTextArea jTextAreaTexto;
    private javax.swing.JTextField jTextFieldTitulo;
    // End of variables declaration//GEN-END:variables
}
