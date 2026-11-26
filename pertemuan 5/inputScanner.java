import java.util.Scanner;

public class inputScanner {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Your Name = ");

        String name =in.nextLine();

        System.out.println("Name Is " + name);
        in.close();
    }
    
}
