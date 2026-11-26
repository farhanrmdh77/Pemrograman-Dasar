import javax.swing.JOptionPane;

public class percabangan1 {
    public static void main(String[] args) {
        float nilai = Integer.parseInt(JOptionPane.showInputDialog("Masukkan tinggi anda")) ;

        System.out.println("-------------------------------");
        System.out.println("||     Tinggi Badan AKMIL    ||");
        System.out.println("-------------------------------");

        if (nilai > 180) {
            System.out.println(nilai + "Lulus dengan pujian");
        } else if (nilai > 175){
            System.out.println(nilai + "Lulus tahap selanjutnya");
        } else if (nilai > 164){
            System.out.println(nilai + "Lulus tahap selanjutnya");
        } else if (nilai > 160){
            System.out.println(nilai + "Tidak Lulus ke tahap selanjutnya");
        } else if (nilai > 155){
            System.out.println(nilai + "Sangat Kurang untuk tahap selanjutnya");
        }



    }
}
