package KHACHANG;


import nhom.BUSINESSLOGIC.KHACHHANG.Login_Controller;
import nhom.gui.KHACHHANG_VIEW.LoginFrame;

public class Test_Login {
    public static void main(String[] args) {
        LoginFrame lg= new LoginFrame();
        Login_Controller controller = new Login_Controller(lg.MaTaiKhoanField, lg.passwordField, lg.rememberMeCheckbox, lg.loginButton, lg.forgotPasswordButton, lg);
    }
}