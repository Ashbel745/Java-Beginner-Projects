public class conditions_loops {

    static  String isEvenOdd(int number){
        if(number < 0){
            if(number % 2 == 0){
                return "Even Negative number.";
            }else{
                return "Odd Negative Number.";
            }
        }else if(number > 0){
            if(number % 2 == 0){
                return "Even Positive Number";
            }else{
                return "Even Negative Nnumber";
            }
        }else{
            return "Wrong Number";
        }
    }

    static float isCalculator(float num1, float num2, String opr){
        if(opr == "+"){
            return num1 + num2;
        }else if(opr == "-"){
            return num1 - num2;
        }else if(opr == "*"){
            return num1 * num2;
        }else if(opr == "/"){
            return num1 / num2;
        }else{
            return -1;
        }
    }

    static boolean isPrime(int n) {
        if (n < 2) {
            return false;              // 0, 1 and negatives are not prime
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;          // found a divisor → not prime
            }
        }
        return true;                   // no divisor found → prime
    }


    public static void main(String[] args) {
        
        // Even/Odd Conditions and loops..
        /* 
        int number = 4;

        if(number < 0){
            if(number % 2 == 0){
                System.out.println("Even Negative Number!");
            }else{
                System.out.println("Odd Negative Number!");
            }
        }else if(number == 0){
            System.out.println("Zero");
        }
        else if(number > 0){
            if(number % 2 == 0){
                System.out.println("Even Positive Number!");
            }else{
                System.out.println("Odd Positive Number! ");
            }
        }
        else{
            System.out.println("Number is wrong.");
        }
         */

        // FizzBuzz
        /* 
        int number = 400;

        if(number % 3 == 0){
            System.out.println("Fizz");
        }else if(number % 5 == 0){
            System.out.println("Buzz");
        }else if((number % 3 == 0) && (number % 5 == 0)){
            System.out.println("FizzBuzz");
        }


        for(int i = 0; i < 15; i++){
            if(i % 15 == 0){
                System.out.println("FizzBuzz");
            }else if(i % 5 == 0){
                System.out.println("Buzz");
            }else if(i % 3 == 0){
                System.out.println("Fizz");
            }else{
                System.out.println(1);
            }
        }
        */

        /*
        int number = 1;
        while (number <= 10) {
            System.out.println(number);
            number++;
        }
        */
       //Leap Year
       /* 
       int year = 1905;
       boolean isLeap;

       if(year % 400 == 0){
        isLeap = true;
       }else if(year % 100 == 0){
        isLeap = false;
       }else if(year % 4 == 0){
        isLeap = true;
       }else{
        isLeap = false;
       }
       System.out.println(isLeap);
       */

    /*
     String data = isEvenOdd(-4);
      System.out.println(data);
    */
     
    // System.out.println(isCalculator(10, 10, "+"));
       /*
    System.out.println(isPrime(7));
       */

      

   


    }
}
