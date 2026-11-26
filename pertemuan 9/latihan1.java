import javax.swing.JOptionPane;
public class latihan1 {
    public static void main(String[] args) {
        //dinamis input keyboard JOptionpane
        int i = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Nilai Awal"));
        int v = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Nilai Akhir"));
          
        while (i > v) {
            System.out.println(i);
            i--;   
        }

        //===================================
        //statis
       // int i=10;
        //while (i>0) {
            //System.out.println("Tampil perulangannya " + i);
            //i--;
        //}
    }
    
}
