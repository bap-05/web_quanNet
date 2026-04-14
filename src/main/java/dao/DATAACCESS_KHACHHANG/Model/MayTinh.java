package dao.DATAACCESS_KHACHHANG.Model;

public class MayTinh {
    String maMay;
    KhuVuc khuVuc;
    String cpu;
    String gpu;
    String ram;
    String ssd;
    String trangThai;
    Double giaGio;
    LoaiMay loaiMay;


    public MayTinh(String maMay)
    {
        this.maMay=maMay;
    }

    public MayTinh(String maMay, KhuVuc khuVuc, String cpu, String gpu, String ram, String ssd, String trangThai,
            Double giaGio, LoaiMay loaiMay) {
        this.maMay = maMay;
        this.khuVuc = khuVuc;
        this.cpu = cpu;
        this.gpu = gpu;
        this.ram = ram;
        this.ssd = ssd;
        this.trangThai = trangThai;
        this.giaGio = giaGio;
        this.loaiMay = loaiMay;
    }

    public MayTinh() {
    }
    
    public String getMaMay() {
        return maMay;
    }
    public void setMaMay(String maMay) {
        this.maMay = maMay;
    }
    public KhuVuc getKhuVuc() {
        return khuVuc;
    }
    public void setKhuVuc(KhuVuc khuVuc) {
        this.khuVuc = khuVuc;
    }
    public String getCpu() {
        return cpu;
    }
    public void setCpu(String cpu) {
        this.cpu = cpu;
    }
    public String getGpu() {
        return gpu;
    }
    public void setGpu(String gpu) {
        this.gpu = gpu;
    }
    public String getRam() {
        return ram;
    }
    public void setRam(String ram) {
        this.ram = ram;
    }
    public String getSsd() {
        return ssd;
    }
    public void setSsd(String ssd) {
        this.ssd = ssd;
    }
    public String getTrangThai() {
        return trangThai;
    }
    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
    public Double getGiaGio() {
        return giaGio;
    }
    public void setGiaGio(Double giaGio) {
        this.giaGio = giaGio;
    }
    public LoaiMay getLoaiMay() {
        return loaiMay;
    }
    public void setLoaiMay(LoaiMay loaiMay) {
        this.loaiMay = loaiMay;
    }

    
}
