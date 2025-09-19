package thucHanh.Lab3;
public class Test {
    public static void main(String[] args) {
        try {
            // Test Ban
            Ban banGo = new Ban("B01", "GO", "LON", 4, 1.5, 0.8);
            System.out.println("Can nang cua ban go: " + banGo.tinhCanNang());
            
            // Test Ghe
            Ghe gheNhua = new Ghe("G01", "NHUA", "NHO", 4, true);
            System.out.println("Can nang cua ghe nhua: " + gheNhua.tinhCanNang());
            
            // Test validation (this will throw an exception)
            Ban invalidBan = new Ban("B02", "KIMLOAI", "VUA", 0, 1.2, 0.6);
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
}
