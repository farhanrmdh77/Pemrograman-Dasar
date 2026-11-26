public class perbandingan_logika1 {

    public static void main ( String []args) {
        boolean B1, B2;

        B1= 5<10; //TRUE
        B2= 4>8; //FALSE

        boolean VOR= (B1||B2);
        System.out.println(VOR); //TRUE

        boolean VAND= (B1&&B2);
        System.out.println(VAND); //FALSE

        boolean VXOR= (B1^B2);
        System.out.println(VXOR); //TRUE

    }
    
}
