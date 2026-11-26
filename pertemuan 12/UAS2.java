import java.util.Scanner;

public class UAS2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan jam kerja");
        int jamkerja = input.nextInt();

        int gajipokok;
        if(jamkerja>=8&&jamkerja<=10) {
            gajipokok = 300000;
        } else if (jamkerja<8) {
            gajipokok = 150000;
        } else {
            int lembur = (jamkerja-10);
            gajipokok = 300000+(lembur*30000);
        }
            System.out.println("Total gaji: Rp. "+gajipokok);
        
            input.close();
        }

    }
    

