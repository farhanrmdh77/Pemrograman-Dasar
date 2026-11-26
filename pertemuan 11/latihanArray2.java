import javax.swing.JOptionPane;

public class latihanArray2 {
    public static void main(String[] args) {
        String [] hewan = {"Singa","Harimau","Macan","Beruang","Panda","Kucing","Kuda","Kelinci","Rusa","Tupai","Gajah"};
        int a = Integer.parseInt(JOptionPane.showInputDialog("Masukkan index awal"));
        int b = Integer.parseInt(JOptionPane.showInputDialog("Masukkan index akhir"));

        while (a <= b) {
            System.out.println(hewan [a]);
            a+=1;
        }

    }
    
}
