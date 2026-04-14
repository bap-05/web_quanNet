package nhom.BUSINESSLOGIC.KHACHHANG;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;



import nhom.DATAACCESS.DAOModel.KhachHangDAO;
import nhom.DATAACCESS.Model.KhachHang;
import nhom.gui.KHACHHANG_VIEW.LoginFrame;
import nhom.gui.KHACHHANG_VIEW.swingkh.main.mainKH;



public class Login_Controller implements ActionListener {
    private JTextField maTaiKhoanField;
    private JPasswordField passwordField;
    private JCheckBox rememberMeCheckbox;
    private JButton loginButton;
    private JButton forgotPasswordButton;
    private JFrame loginFrame;

    public Login_Controller(JTextField maTaiKhoanField, JPasswordField passwordField, JCheckBox rememberMeCheckbox, 
                            JButton loginButton, JButton forgotPasswordButton, JFrame loginFrame) {
        this.maTaiKhoanField = maTaiKhoanField;
        this.passwordField = passwordField;
        this.rememberMeCheckbox = rememberMeCheckbox;
        this.loginButton = loginButton;
        this.forgotPasswordButton = forgotPasswordButton;
        this.loginFrame = loginFrame;

        this.loginButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String maKhachHang = maTaiKhoanField.getText().trim();
            String matKhau = new String(passwordField.getPassword()).trim();
            System.out.println("Đầu vào - maKhachHang: [" + maKhachHang + "], matKhau: [" + matKhau + "]");
            System.out.println("Trạng thái rememberMeCheckbox: " + rememberMeCheckbox.isSelected());

            KhachHangDAO khachHangDAO = new KhachHangDAO();
            KhachHang khachHang = khachHangDAO.login(maKhachHang, matKhau);
            System.out.println("Kết quả đăng nhập: " + khachHang);

            if (khachHang != null) {
                // Lưu thông tin đăng nhập nếu checkbox được tích
                if (loginFrame instanceof LoginFrame) {
                    ((LoginFrame) loginFrame).saveCredentials(maKhachHang, matKhau, rememberMeCheckbox.isSelected());
                } else {
                    System.out.println("loginFrame không phải instance của LoginFrame");
                }

                loginFrame.dispose();
                java.awt.EventQueue.invokeLater(() -> {
                    try {
                        for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                            if ("Nimbus".equals(info.getName())) {
                                UIManager.setLookAndFeel(info.getClassName());
                                break;
                            }
                        }
                    } catch (Exception ex) {
                        java.util.logging.Logger.getLogger(mainKH.class.getName())
                            .log(java.util.logging.Level.SEVERE, null, ex);
                    }
                    String tenKhach = khachHang.getTenKhachHang();
                    mainKH main = new mainKH(tenKhach);
                    main.pack();
                    main.setLocationRelativeTo(null);
                    main.setVisible(true);
                });
            } else {
                JOptionPane.showMessageDialog(null, "Sai mã khách hàng hoặc mật khẩu!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}