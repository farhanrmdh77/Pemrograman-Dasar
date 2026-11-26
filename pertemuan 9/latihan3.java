import javax.swing.JOptionPane;

public class latihan3 {
    public static void main(String[] args) {
        //dinamis input keyboard JOptionpane
        int xi = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Nilai Awal"));
        int v = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Nilai Akhir"));

        for (int i=xi; i <=v; i+=2) {
            System.out.println(i);
        }


        //==============================
        //statis
       // for (int i=2; i <=20; i+=2) {
           // System.out.println("Menampilkan Bilangan Genap : "+i);
        //}
    }
}
