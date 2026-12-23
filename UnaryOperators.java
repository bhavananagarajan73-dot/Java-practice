import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println("Original number: " + num);
        System.out.println("Pre-increment: " + (++num));
        System.out.println("Post-increment: " + (num++));
        System.out.println("After increment: " + num);
        System.out.println("Pre-decrement: " + (--num));
        System.out.println("Post-decrement: " + (num--));
        System.out.println("After decrement: " + num);
        sc.close();
    }
}
