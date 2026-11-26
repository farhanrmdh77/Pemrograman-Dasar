import javax.swing.JOptionPane;
public class UAS3 {
    public static void main(String[] args) {
        int nilai = Integer.parseInt(JOptionPane.showInputDialog("Masukkan jam kerja"));
        int v = 30*(nilai - 10) + 300;

        if (nilai < 8) {
            System.out.println("Rp.150.000/hari");
        } else if (nilai > 10) {
            System.out.println("Rp." + v + ".000/hari");
        } else {
            System.out.println("Rp.300.000/hari");
        }
    }
    
}
