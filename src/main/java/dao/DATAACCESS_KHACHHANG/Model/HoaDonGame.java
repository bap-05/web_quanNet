package dao.DATAACCESS_KHACHHANG.Model;

public class HoaDonGame {
    String maHDGame;
    Gameee game;
    Integer soLuong;
    Double donGia;
    
    public HoaDonGame() {
    }

    public HoaDonGame(String maHDGame, Gameee game, int soLuong, Double donGia) {
        this.maHDGame = maHDGame;
        this.game = game;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getMaHDGame() {
        return maHDGame;
    }

    public void setMaHDGame(String maHDGame) {
        this.maHDGame = maHDGame;
    }

    public Gameee getGame() {
        return game;
    }

    public void setGame(Gameee game) {
        this.game = game;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public Double getDonGia() {
        return donGia;
    }

    public void setDonGia(Double donGia) {
        this.donGia = donGia;
    }

    
}
