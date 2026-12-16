public class variables_opertors_input {
    public static void main(String[] args) {


        // Celsius to Farenheit Convertor
        /*
         
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Celsius: ");
        float celsius = sc.nextFloat();

        float farenheit = celsius * (9/5) + 32;

        System.out.println(farenheit);
        */

        // swapping two numbers 
        /* 
        
        int num1 = 56;
        int num2 = 67;

        int swap = num1;
        num1 = num2;
        num2 = swap;

        System.out.println(num1);
        System.out.println(num2);
        */

        // time calculator
        /*
         
        int time = 3725;
        System.out.println(time/3600);
        System.out.println(time%60);
        */

        /* 
        Scanner sc = new Scanner(System.in);
        int time = 3725;
        int hours = time/3600;
        int remaining = time % 3600;

        int seconds = remaining % 60;

        System.out.println(hours);
        System.out.println(remaining / 60);
        System.out.println(seconds);
        System.out.println(hours + "h " + (remaining/60) + "m " + seconds + "s.");
        */
       
        // Restaurant Bill Splitter
        int totalBill = 130;
        int customer = 5;

        
        double tips = totalBill * 0.15;
        double total = tips + totalBill;
        double splitter = total / customer;
        System.out.println("Total Bill: " + total);
        System.out.println("Every person pays: " + splitter + " Euros.");



        
    }
}
