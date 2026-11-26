import javax.swing.JOptionPane;
public class latihanArray1 {
    public static void main(String[] args) {
        String [] hewan = {"Singa","Harimau","Macan","Beruang","Panda","Kucing","Kuda","Kelinci","Rusa","Tupai","Gajah"};
        int nomor = Integer.parseInt(JOptionPane.showInputDialog("Masukkan kode hewan"));

        System.out.println(hewan[1]);
    }
    
}
