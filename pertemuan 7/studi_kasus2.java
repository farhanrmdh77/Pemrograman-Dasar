import javax.swing.JOptionPane;

public class studi_kasus2 {
    public static void main(String[] args) {
        float nilai = Integer.parseInt(JOptionPane.showInputDialog("Masukkan nilai anda"));

        System.out.println("===================================");
        System.out.println("|   IPK   |   Predikat Yudisium   |");
        System.out.println("===================================");

        if (nilai > 499) {
            System.out.println(nilai + "    |  Lulus dengan pujian ");
        } else if (nilai > 399) {
            System.out.println(nilai + " Sangat memuaskan ");
        } else if (nilai > 349) {
            System.out.println(nilai + " memuaskan ");
        } else if (nilai > 299) {
            System.out.println(nilai + " cukup ");
        } else {
            System.out.println(nilai + " tidak lulus ");
        }
    }
}
    
                