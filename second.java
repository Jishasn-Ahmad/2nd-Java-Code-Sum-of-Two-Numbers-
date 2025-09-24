import java.util.Scanner;

// Write a program in Java to Add two numbers.
public class Second {
  public static void main(String[] args) {
    int a, b, c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter First Number: ");
    a = sc.nextInt();
    System.out.println("Enter Second Number: ");
    b = sc.nextInt();
    sc.close();
    c = a + b;
    System.out.println("Sum of Two numbers : " + c);
  }
}
