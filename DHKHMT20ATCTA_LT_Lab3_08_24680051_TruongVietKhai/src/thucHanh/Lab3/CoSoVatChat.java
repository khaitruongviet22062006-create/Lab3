package thucHanh.Lab3;
import java.lang.IllegalArgumentException;

public abstract class CoSoVatChat {
    protected String ma;
    protected String chatLieu;
    protected String kichCo;
    protected int soChan;

    public CoSoVatChat(String ma, String chatLieu, String kichCo, int soChan) {
        setMa(ma);
        setChatLieu(chatLieu);
        setKichCo(kichCo);
        setSoChan(soChan);
    }

    // Getters and Setters with validation
    public String getMa() { return ma; }
    public void setMa(String ma) {
        if (ma == null || ma.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma khong duoc rong.");
        }
        this.ma = ma;
    }

    public String getChatLieu() { return chatLieu; }
    public void setChatLieu(String chatLieu) {
        if (chatLieu == null || (!"GO".equals(chatLieu) && !"NHUA".equals(chatLieu) && !"KIMLOAI".equals(chatLieu))) {
            throw new IllegalArgumentException("Chat lieu phai la GO, NHUA, hoac KIMLOAI.");
        }
        this.chatLieu = chatLieu;
    }

    public String getKichCo() { return kichCo; }
    public void setKichCo(String kichCo) {
        if (kichCo == null || (!"NHO".equals(kichCo) && !"VUA".equals(kichCo) && !"LON".equals(kichCo))) {
            throw new IllegalArgumentException("Kich co phai la NHO, VUA, hoac LON.");
        }
        this.kichCo = kichCo;
    }

    public int getSoChan() { return soChan; }
    public void setSoChan(int soChan) {
        if (soChan <= 0) {
            throw new IllegalArgumentException("So chan phai la so nguyen duong.");
        }
        this.soChan = soChan;
    }

    // Abstract method
    public abstract double tinhCanNang();
}