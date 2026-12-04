/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package cat.paucasesnovescifp.alarma;

/**
 *
 * @author Adrian
 */
public class ConfigAlarmaDialog extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ConfigAlarmaDialog.class.getName());

    TestsForm mainFrame;
    
    public ConfigAlarmaDialog(TestsForm parent, boolean modal) {
        super(parent, modal);
        mainFrame = parent;
        initComponents();
        
        jCheckBox12HourFormat.setSelected(mainFrame.getTimer().getUse12HourFormat());
        jCheckBoxActivarAlarma.setSelected(mainFrame.getTimer().getAlarmEnabled());
        jSpinnerHores.setValue(mainFrame.getTimer().getAlarmaHores());
        jSpinnerMinuts.setValue(mainFrame.getTimer().getAlarmaMinuts());
        jTextFieldMissatgeAlarma.setText(mainFrame.getTimer().getAlarmaMissatge());
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCheckBox12HourFormat = new javax.swing.JCheckBox();
        jCheckBoxActivarAlarma = new javax.swing.JCheckBox();
        jLabelActivarAlarmaWarning = new javax.swing.JLabel();
        jSpinnerHores = new javax.swing.JSpinner();
        jLabelHores = new javax.swing.JLabel();
        jLabelMinuts = new javax.swing.JLabel();
        jSpinnerMinuts = new javax.swing.JSpinner();
        jLabelMissatgeAlarma = new javax.swing.JLabel();
        jTextFieldMissatgeAlarma = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jCheckBox12HourFormat.setText("Emprar format de 12h (am / pm)");
        jCheckBox12HourFormat.addActionListener(this::jCheckBox12HourFormatActionPerformed);

        jCheckBoxActivarAlarma.setText("Alarma Activada");
        jCheckBoxActivarAlarma.addActionListener(this::jCheckBoxActivarAlarmaActionPerformed);

        jLabelActivarAlarmaWarning.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabelActivarAlarmaWarning.setForeground(new java.awt.Color(255, 0, 0));
        jLabelActivarAlarmaWarning.setLabelFor(jCheckBoxActivarAlarma);
        jLabelActivarAlarmaWarning.setText("Els següents camps no tindran efecte si aquest camp no està activat.");

        jSpinnerHores.setModel(new javax.swing.SpinnerNumberModel(0, 0, 59, 1));
        jSpinnerHores.addChangeListener(this::jSpinnerHoresStateChanged);

        jLabelHores.setText("Hores");

        jLabelMinuts.setText("Minuts");

        jSpinnerMinuts.setModel(new javax.swing.SpinnerNumberModel(0, 0, 59, 1));
        jSpinnerMinuts.addChangeListener(this::jSpinnerMinutsStateChanged);

        jLabelMissatgeAlarma.setLabelFor(jTextFieldMissatgeAlarma);
        jLabelMissatgeAlarma.setText("Missatge de l'alarma");

        jTextFieldMissatgeAlarma.setText("Alarma activada");
        jTextFieldMissatgeAlarma.addCaretListener(this::jTextFieldMissatgeAlarmaCaretUpdate);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addComponent(jSpinnerHores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(101, 101, 101)
                        .addComponent(jLabelHores)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSpinnerMinuts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabelMinuts)))
                .addGap(108, 108, 108))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addComponent(jLabelActivarAlarmaWarning))
                            .addComponent(jCheckBoxActivarAlarma)
                            .addComponent(jCheckBox12HourFormat)
                            .addComponent(jTextFieldMissatgeAlarma, javax.swing.GroupLayout.PREFERRED_SIZE, 382, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(151, 151, 151)
                        .addComponent(jLabelMissatgeAlarma)))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelMinuts)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinnerMinuts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jCheckBox12HourFormat)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jCheckBoxActivarAlarma)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelActivarAlarmaWarning)
                        .addGap(29, 29, 29)
                        .addComponent(jLabelHores)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinnerHores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabelMissatgeAlarma)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextFieldMissatgeAlarma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(73, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jCheckBox12HourFormatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox12HourFormatActionPerformed
        mainFrame.getTimer().setUse12HourFormat(jCheckBox12HourFormat.isSelected());
        mainFrame.getTimer().updateTimerText();
    }//GEN-LAST:event_jCheckBox12HourFormatActionPerformed

    private void jCheckBoxActivarAlarmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBoxActivarAlarmaActionPerformed
        mainFrame.getTimer().setAlarmEnabled(jCheckBoxActivarAlarma.isSelected());
        mainFrame.updateAlarm();
    }//GEN-LAST:event_jCheckBoxActivarAlarmaActionPerformed

    private void jSpinnerHoresStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jSpinnerHoresStateChanged
        mainFrame.getTimer().setAlarmaHores((int) jSpinnerHores.getValue());
        mainFrame.updateAlarm();
    }//GEN-LAST:event_jSpinnerHoresStateChanged

    private void jSpinnerMinutsStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jSpinnerMinutsStateChanged
        mainFrame.getTimer().setAlarmaMinuts((int) jSpinnerMinuts.getValue());
        mainFrame.updateAlarm();
    }//GEN-LAST:event_jSpinnerMinutsStateChanged

    private void jTextFieldMissatgeAlarmaCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_jTextFieldMissatgeAlarmaCaretUpdate
        mainFrame.getTimer().setAlarmaMissatge(jTextFieldMissatgeAlarma.getText());
    }//GEN-LAST:event_jTextFieldMissatgeAlarmaCaretUpdate
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox jCheckBox12HourFormat;
    private javax.swing.JCheckBox jCheckBoxActivarAlarma;
    private javax.swing.JLabel jLabelActivarAlarmaWarning;
    private javax.swing.JLabel jLabelHores;
    private javax.swing.JLabel jLabelMinuts;
    private javax.swing.JLabel jLabelMissatgeAlarma;
    private javax.swing.JSpinner jSpinnerHores;
    private javax.swing.JSpinner jSpinnerMinuts;
    private javax.swing.JTextField jTextFieldMissatgeAlarma;
    // End of variables declaration//GEN-END:variables
}
