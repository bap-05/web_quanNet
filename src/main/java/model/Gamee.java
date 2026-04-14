package model;

public class Gamee {
    private String maGame;
    private String tenGame;
    private String maTheLoai;
    private double giaGame;
    private String tenTheLoai;
    private String maDichVu;

    public Gamee() {
    }

    public Gamee(String tenGame, String maTheLoai, double giaGame) {
        this.tenGame = tenGame;
        this.maTheLoai = maTheLoai;
        this.giaGame = giaGame;
    }

    public Gamee(String maGame, String tenGame, String maTheLoai, double giaGame, String tenTheLoai) {
        this.maGame = maGame;
        this.tenGame = tenGame;
        this.maTheLoai = maTheLoai;
        this.giaGame = giaGame;
        this.tenTheLoai = tenTheLoai;
    }

    public Gamee(String maGame, String tenGame, String maTheLoai, double giaGame, String tenTheLoai, String maDichVu) {
        this.maGame = maGame;
        this.tenGame = tenGame;
        this.maTheLoai = maTheLoai;
        this.giaGame = giaGame;
        this.tenTheLoai = tenTheLoai;
        this.maDichVu = maDichVu;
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

    public String getMaTheLoai() {
        return maTheLoai;
    }

    public void setMaTheLoai(String maTheLoai) {
        this.maTheLoai = maTheLoai;
    }

    public double getGiaGame() {
        return giaGame;
    }

    public void setGiaGame(double giaGame) {
        this.giaGame = giaGame;
    }

    public String getTenTheLoai() {
        return tenTheLoai;
    }

    public void setTenTheLoai(String tenTheLoai) {
        this.tenTheLoai = tenTheLoai;
    }

    public String getMaDichVu() {
        return maDichVu;
    }

    public void setMaDichVu(String maDichVu) {
        this.maDichVu = maDichVu;
    }
} 