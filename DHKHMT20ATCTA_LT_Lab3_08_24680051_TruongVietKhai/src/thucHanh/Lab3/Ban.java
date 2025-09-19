package thucHanh.Lab3;

public class Ban extends CoSoVatChat {
    private double doDai;
    private double doRong;

    public Ban(String ma, String chatLieu, String kichCo, int soChan, double doDai, double doRong) {
        super(ma, chatLieu, kichCo, soChan);
        setDoDai(doDai);
        setDoRong(doRong);
    }

    // Getters and Setters with validation
    public double getDoDai() { return doDai; }
    public void setDoDai(double doDai) {
        if (doDai <= 0) {
            throw new IllegalArgumentException("Do dai phai lon hon 0.");
        }
        this.doDai = doDai;
    }

    public double getDoRong() { return doRong; }
    public void setDoRong(double doRong) {
        if (doRong <= 0) {
            throw new IllegalArgumentException("Do rong phai lon hon 0.");
        }
        this.doRong = doRong;
    }

    @Override
    public double tinhCanNang() {
        return doDai * doRong * 10 + soChan * 10;
    }
}