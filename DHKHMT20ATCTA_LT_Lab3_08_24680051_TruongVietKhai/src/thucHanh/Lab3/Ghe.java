package thucHanh.Lab3;
public class Ghe extends CoSoVatChat {
    private boolean coTuaGhe;

    public Ghe(String ma, String chatLieu, String kichCo, int soChan, boolean coTuaGhe) {
        super(ma, chatLieu, kichCo, soChan);
        this.coTuaGhe = coTuaGhe;
    }

    // Getters and Setters
    public boolean isCoTuaGhe() { return coTuaGhe; }
    public void setCoTuaGhe(boolean coTuaGhe) { this.coTuaGhe = coTuaGhe; }

    @Override
    public double tinhCanNang() {
        double canNangTuaGhe = coTuaGhe ? 20.0 : 0.0;
        return soChan * 10 + canNangTuaGhe;
    }
}
