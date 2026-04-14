

package nhom.gui.KHACHHANG_VIEW.swingkh.Button;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;

import nhom.gui.KHACHHANG_VIEW.swingkh.main.BackGround;


public class winButton extends javax.swing.JPanel {

    public winButton() {
        initComponents();
        setOpaque(false);
    }

    public void initEvent(JFrame fram, BackGround panel) {
            cmdClose.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent ae) {
                    System.exit(0);
                }
            });
            cmdMi.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent ae) {
                    fram.setState(JFrame.ICONIFIED);
                }
            });
            cmdRe.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent ae) {
                    if (fram.getExtendedState() == JFrame.MAXIMIZED_BOTH) {
                        panel.setRound(15);
                        fram.setExtendedState(JFrame.NORMAL);
                    } else {
                        panel.setRound(0);
                        fram.setExtendedState(JFrame.MAXIMIZED_BOTH);
                    }
                }
            });
        }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmdClose = new nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button();
        cmdMi = new nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button();
        cmdRe = new nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button();

        cmdClose.setBackground(new java.awt.Color(252, 0, 0));
        cmdClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdCloseActionPerformed(evt);
            }
        });

        cmdMi.setBackground(new java.awt.Color(186, 200, 26));

        cmdRe.setBackground(new java.awt.Color(0, 252, 0));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(cmdClose, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmdMi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmdRe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmdClose, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmdMi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmdRe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 3, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmdCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdCloseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmdCloseActionPerformed
//
//      private com.raven.swing.win_button.Button cmdClose;
//      private com.raven.swing.win_button.Button cmdMi;
//      private com.raven.swing.win_button.Button cmdRe;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button cmdClose;
    private nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button cmdMi;
    private nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button cmdRe;
    // End of variables declaration//GEN-END:variables
}
