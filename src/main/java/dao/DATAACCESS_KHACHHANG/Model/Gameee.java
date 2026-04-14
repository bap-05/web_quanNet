package dao.DATAACCESS_KHACHHANG.Model;

public class Gameee {
    String maGame;
    String tenGame;
    Double giaGame;
    TheLoaiGame theLoaiGame;
    DichVu dichVu;

    public Gameee() {
    }
    
    public Gameee(String maGame, String tenGame, Double giaGame, TheLoaiGame theLoaiGame, DichVu dichVu) {
        this.maGame = maGame;
        this.tenGame = tenGame;
        this.giaGame = giaGame;
        this.theLoaiGame = theLoaiGame;
        this.dichVu = dichVu;
    }

    public String getMaGame() {
        return maGame;
    }
    public void setMaGame(String maGame) {
        this.maGame = maGame;
    }
    public String getTenGame() {
        return tenGame;
    }
    public void setTenGame(String tenGame) {
        this.tenGame = tenGame;
    }
    public Double getGiaGame() {
        return giaGame;
    }
    public void setGiaGame(Double giaGame) {
        this.giaGame = giaGame;
    }
    public TheLoaiGame getTheLoaiGame() {
        return theLoaiGame;
    }
    public void setTheLoaiGame(TheLoaiGame theLoaiGame) {
        this.theLoaiGame = theLoaiGame;
    }
    public DichVu getDichVu() {
        return dichVu;
    }
    public void setDichVu(DichVu dichVu) {
        this.dichVu = dichVu;
    }

    
}
