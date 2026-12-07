import java.util.Scanner;
public class Compliment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int a = sc.nextInt();
        int result = ~a;
        System.out.println("Result: " +result);
    }
}
