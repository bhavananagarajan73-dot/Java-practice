import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        int difference;
        if (a > b) {
            difference = a - b;
        } else {
            difference = b - a;
        }
        System.out.println("Absolute Difference: " + difference);
        sc.close();
    }
}
