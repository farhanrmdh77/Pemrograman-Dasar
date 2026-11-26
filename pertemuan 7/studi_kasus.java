import javax.swing.JOptionPane;

public class studi_kasus {
    public static void main(String[] args) {
        int vbeli = Integer.parseInt(JOptionPane.showInputDialog("Masukkan nilai pembelian"));
        int vpotongan = 20000;
        int vbayar = vbeli-vpotongan;
        if(vbeli<60000){
            System.out.println("Tidak mendapatkan potongan harga");
        }else{
            System.out.println("Mendapat potongan sebesar Rp.20.000, maka harus dibayar Rp. " + vbayar);
        }
        
    }
}
