
package nhom.gui.KHACHHANG_VIEW.swingkh.main;

import nhom.BUSINESSLOGIC.KHACHHANG.Form_DoAn_Controller;
import nhom.BUSINESSLOGIC.KHACHHANG.Form_Game_Controller;
import nhom.CONNECTIONDATA.JDBCUtil;
import nhom.DATAACCESS.Model.KhachHang;
import nhom.DATAACCESS.Model.LoaiKhachHang;
import nhom.gui.KHACHHANG_VIEW.swingkh.Form.Form1;
import nhom.gui.KHACHHANG_VIEW.swingkh.Form.Form_DoAn;
import nhom.gui.KHACHHANG_VIEW.swingkh.Form.Form_Game;
import nhom.gui.KHACHHANG_VIEW.swingkh.Form.Form_ThongTinCaNhan;
import nhom.gui.KHACHHANG_VIEW.swingkh.event.EventMenu;
import nhom.gui.KHACHHANG_VIEW.swingkh.srollbar.ScrollBarCustom;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.SwingUtilities;



public class mainKH extends javax.swing.JFrame {

    private KhachHang khachHang;
    public mainKH(String tenKhach) {
        initComponents();
        khachHang = loadKhachHangFromDatabase(tenKhach);
        if (khachHang != null) {
            menu.setUserName(khachHang.getTenKhachHang());
        } else {
            menu.setUserName(tenKhach); 
        }
        setBackground(new Color(0,0,0,0));
        EventMenu eventMenu = new EventMenu() {
            @Override
            public void selected(int index) {
            switch (index) {
                        case 0:
                            showForm(new Form1(khachHang));
                            setSize(new Dimension(1520, 700)); // Đặt lại kích thước mặc định hoặc kích thước khác nếu cần
                            break;
                        case 1:
                            showForm(new Form_ThongTinCaNhan(khachHang.getMaKhachHang()));
                            setSize(new Dimension(1050, 700)); // Đặt lại kích thước mặc định hoặc kích thước khác nếu cần
                            break;
                        case 2:   
                            Form_Game form_Game = new Form_Game();
                            String maKhachHang = khachHang.getMaKhachHang();
                            new Form_Game_Controller(form_Game, maKhachHang);
                            showForm(form_Game);
                            setSize(new Dimension(1550, 700)); // Đặt lại kích thước mặc định hoặc kích thước khác nếu cần
                            break;
                        case 3:
                            Form_DoAn formDoAn = new Form_DoAn();
                            new Form_DoAn_Controller(formDoAn, khachHang); // Khởi tạo controller để xử lý sự kiện
                            showForm(formDoAn);
                            setSize(new Dimension(1550, 700));
                            break;
                        default:
                            throw new AssertionError();
                    }
                    // Cập nhật lại giao diện sau khi thay đổi kích thước
                    revalidate();
                    repaint();
                    setLocationRelativeTo(null); // Căn giữa cửa sổ sau khi thay đổi kích thước
                }
            };
        menu.initWinButton(mainKH.this, backGround1);
        menu.initMenu(eventMenu);
        Scroll.setVerticalScrollBar(new ScrollBarCustom());
        Scroll.getViewport().setOpaque(false);
        Scroll.setViewportBorder(null);
        showForm(new Form1(khachHang));
        
    }

private KhachHang loadKhachHangFromDatabase(String tenKhach) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        KhachHang khachHang = null;

        try {
            conn = JDBCUtil.getConnection();
            String sql = "SELECT * FROM KhachHang WHERE tenKhachHang = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, tenKhach);
            rs = stmt.executeQuery();

            if (rs.next()) {
                khachHang = new KhachHang();
                khachHang.setMaKhachHang(rs.getString("maKhachHang"));
                khachHang.setTenKhachHang(rs.getString("tenKhachHang"));
                khachHang.setSdt(rs.getString("sdt"));
                khachHang.setEmail(rs.getString("email"));
                khachHang.setMatKhau(rs.getString("matKhau"));
                khachHang.setSoGioChoi(rs.getDouble("soGioChoi"));
                khachHang.setSoDu(rs.getDouble("soDu"));
                LoaiKhachHang kh= new LoaiKhachHang(rs.getString("maLoaiKhachHang"));
                khachHang.setLoaiKhachHang(kh);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(conn);
        }
        return khachHang;
    }
    

     private void showForm(Component com) {
        Body.removeAll();
        Body.add(com);
        Body.revalidate();
        Body.repaint();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        backGround1 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.BackGround();
        menu1 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.menu();
        menu = new nhom.gui.KHACHHANG_VIEW.swingkh.main.menu();
        Scroll = new javax.swing.JScrollPane();
        Body = new javax.swing.JPanel();
        form11 = new nhom.gui.KHACHHANG_VIEW.swingkh.Form.Form1(khachHang);
        Scroll.setMinimumSize(new Dimension(400, 586));
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        menu.setBackground(new java.awt.Color(232, 232, 232));
        menu1.setMinimumSize(new Dimension(200, 600));
        javax.swing.GroupLayout menu1Layout = new javax.swing.GroupLayout(menu1);
        menu1.setLayout(menu1Layout);
        menu1Layout.setHorizontalGroup(
            menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menu1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(menu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        menu1Layout.setVerticalGroup(
            menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menu, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 636, Short.MAX_VALUE)
        );

        Scroll.setBorder(null);
        Scroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        Body.setOpaque(false);
        Body.setLayout(new java.awt.BorderLayout());
        Body.add(form11, java.awt.BorderLayout.CENTER);

        Scroll.setViewportView(Body);

        javax.swing.GroupLayout backGround1Layout = new javax.swing.GroupLayout(backGround1);
        backGround1.setLayout(backGround1Layout);
        backGround1Layout.setHorizontalGroup(
            backGround1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(backGround1Layout.createSequentialGroup()
                    .addComponent(menu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(Scroll, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        backGround1Layout.setVerticalGroup(
            backGround1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menu1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backGround1Layout.createSequentialGroup()
                .addGap(0, 50, Short.MAX_VALUE)
                .addComponent(Scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 586, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(backGround1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(backGround1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
            java.util.logging.Logger.getLogger(mainKH.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(mainKH.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(mainKH.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(mainKH.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // new mainKH().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Body;
    private javax.swing.JScrollPane Scroll;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.BackGround backGround1;
    private nhom.gui.KHACHHANG_VIEW.swingkh.Form.Form1 form11;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.menu menu;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.menu menu1;
    // End of variables declaration//GEN-END:variables
}
