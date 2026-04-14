
package nhom.gui.KHACHHANG_VIEW.swingkh.main;



import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;

import net.miginfocom.swing.MigLayout;
import nhom.gui.KHACHHANG_VIEW.swingkh.event.EventMenu;
public class menu extends javax.swing.JPanel {

    private EventMenu event;
    public menu() {
         initComponents();
        setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setViewportBorder(null);
        panelMenu.setLayout(new MigLayout("wrap 2, fillx", "[center]0[center]", "[fill, 100]0[fill, 100]"));
    }

   
    public void initWinButton(JFrame fram, BackGround panel) {
        winButton.initEvent(fram, panel);
    }

    public void initMenu(EventMenu event) {
        this.event = event;
        addMenu("1", "Trang chủ", 0);
        addMenu("3", "Account", 1);
        addMenu("4", "Game", 2);
        addMenu("5", "Đồ ăn, đồ uống", 3);
    }

    private void addMenu(String icon, String text, int index) {
        ButtonMenu menu = new ButtonMenu();
        menu.setIconName(icon);
        menu.setText(text);
        if (index == 0) {
            menu.setSelected(true);
        }
        menu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                event.selected(index);
                setSelected(menu);
            }
        });
        panelMenu.add(menu, " w 95");
    }

    private void setSelected(ButtonMenu menu) {
        for (Component com : panelMenu.getComponents()) {
            if (com instanceof ButtonMenu) {
                ButtonMenu b = (ButtonMenu) com;
                b.setSelected(false);
            }
        }
        menu.setSelected(true);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        winButton = new nhom.gui.KHACHHANG_VIEW.swingkh.Button.winButton();
        imageAvatar1 = new nhom.gui.KHACHHANG_VIEW.swingkh.img.ImageAvatar();
        jLabel_UserName = new javax.swing.JLabel();
        jLabel_PhanQuyen = new javax.swing.JLabel();
        scroll = new javax.swing.JScrollPane();
        panelMenu = new javax.swing.JPanel();

        imageAvatar1.setForeground(new java.awt.Color(229, 228, 228));
        imageAvatar1.setBorderSize(3);
        imageAvatar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/LOGO.png"))); // NOI18N

        jLabel_UserName.setBackground(new java.awt.Color(215, 215, 215));
        jLabel_UserName.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_UserName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel_UserName.setText("Khách hàng");
        jLabel_UserName.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                jLabel_UserNamePropertyChange(evt);
            }
        });

        jLabel_PhanQuyen.setBackground(new java.awt.Color(225, 225, 225));
        jLabel_PhanQuyen.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel_PhanQuyen.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel_PhanQuyen.setText("User Name");

        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panelMenu.setOpaque(false);

        javax.swing.GroupLayout panelMenuLayout = new javax.swing.GroupLayout(panelMenu);
        panelMenu.setLayout(panelMenuLayout);
        panelMenuLayout.setHorizontalGroup(
            panelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 218, Short.MAX_VALUE)
        );
        panelMenuLayout.setVerticalGroup(
            panelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 343, Short.MAX_VALUE)
        );

        scroll.setViewportView(panelMenu);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(imageAvatar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scroll)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(winButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jLabel_UserName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabel_PhanQuyen, javax.swing.GroupLayout.DEFAULT_SIZE, 218, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(winButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(imageAvatar1, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(jLabel_UserName)
                .addGap(30, 30, 30)
                .addComponent(scroll)
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(140, 140, 140)
                    .addComponent(jLabel_PhanQuyen)
                    .addContainerGap(410, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel_UserNamePropertyChange(java.beans.PropertyChangeEvent evt) {                                               
        // TODO add your handling code here:
    }

    public void setUserName(String tenKhachHang) {
    jLabel_UserName.setText(tenKhachHang);
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private nhom.gui.KHACHHANG_VIEW.swingkh.img.ImageAvatar imageAvatar1;
    private javax.swing.JLabel jLabel_PhanQuyen;
    private javax.swing.JLabel jLabel_UserName;
    private javax.swing.JPanel panelMenu;
    private javax.swing.JScrollPane scroll;
    private nhom.gui.KHACHHANG_VIEW.swingkh.Button.winButton winButton;
    // End of variables declaration//GEN-END:variables
}
