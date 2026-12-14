import java.util.Scanner;

public class new_file {
    public static void main(String[] args) {
        
        System.out.println("Data");
        double price = 19.99;
        int newPrice = (int) price;
        System.out.println(newPrice);

        char c = 'A';
        int newChar = (int) c;
        System.out.println(newChar);

        Scanner scanner = new Scanner(System.in);
        System.out.print("What's your name: ");
        String name = scanner.next();
        System.out.print("Whats your age: ");
        int age = scanner.nextInt();
        System.out.println("Hey! " + name + " you are " + age + " years old.");

        
        
    }
}
