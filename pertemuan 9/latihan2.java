import javax.swing.JOptionPane;

public class latihan2 {
    public static void main(String[] args) {
        //dinamis input keyboard
        int i = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Nilai Awal : "));
        int v = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Nilai Akhir"));


        do  {
            System.out.println(i);
            i+=2;
        }while (i <=v);

        

        //======================================
        //statis
       // int i=1;
        //do {
           // System.out.println(i);
            //i+=2;
        //} while (i <=19);
    }
}
