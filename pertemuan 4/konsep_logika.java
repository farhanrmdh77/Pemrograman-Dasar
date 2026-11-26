public class konsep_logika {
    public static void main (String []args) {
        //Boolean = tipe data yang mempunyai dua nilai . Yaitu TRUE atau FALSE
        //Variabel
        boolean a,b,c;


            System.out.println("Konsep Operator Logika OR");
        //LOGIKA OR
        a=false;
        b=false;
        c= (a||b);
            System.out.println(a + " || " + b + " = "+c);
           
        a=false;
        b=true;
        c= (a||b);
            System.out.println(a + " || " + b + " = "+c);

        a=true;
        b=false;
        c= (a||b);
            System.out.println(a + " || " + b + " = "+c);
        a=true;
        b=true;
        c= (a||b);
            System.out.println(a + " || " + b + " = "+c);
                      
        // LOGIKA AND
        System.out.println("Konsep Operator Logika AND");

        a=false;
        b=false;
        c= (a&&b);
             System.out.println(a + " && " + b + " = "+c);

        a=false;
        b=true;
        c= (a&&b);
             System.out.println(a + " && " + b + " = "+c);   
             
        a=true;
        b=false;
        c= (a&&b);
             System.out.println(a + " && " + b + " = "+c); 

        a=true;
        b=true;
        c= (a&&b);
             System.out.println(a + " && " + b + " = "+c);
        
        //LOGIKA XOR
        System.out.println("Konsep Operator Logika XOR");

        a=false;
        b=false;
        c= (a^b);
            System.out.println(a + " XOR " + b + " = "+c);

        a=false;
        b=true;
        c= (a^b);
            System.out.println(a + " XOR " + b + " = "+c);    

        a=true;
        b=false;
        c= (a^b);
            System.out.println(a + " XOR " + b + " = "+c);

        a=true;
        b=true;
        c= (a^b);
            System.out.println(a + " XOR " + b + " = "+c);

        //LOGIKA NOT/!
        System.out.println("Konsep Operator Logika NOT/!");

        a=false;
        c=!a;
            System.out.println(a + " = " + c);

        a=true;
        c=!a;
            System.out.println(a + " = " + c);

    }
}
