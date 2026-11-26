import javax.swing.JOptionPane;

public class studi_kasus3 {
    public static void main(String[] args) {
        int vbeli = Integer.parseInt(JOptionPane.showInputDialog("Masukkan nilai pembelian anda"));
        int vpotongan = 30000;
        int vbayar = vbeli-vpotongan;
        
        System.out.println("==============================");
        System.out.println("|   |   Tiket konser   |   |");
        System.out.println("==============================");

        if(vbeli > 120000) {
            System.out.println("Tidak mendapatkan potongan harga");
        }else{
            System.out.println("Mendapatkan potongan sebesar Rp.30.000, maka harus dibayar Rp. " + vbayar);
        }
    }

}
    

