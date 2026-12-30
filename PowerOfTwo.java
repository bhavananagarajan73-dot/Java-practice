import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num > 0 && (num & (num - 1)) == 0) {
            System.out.println("Power of 2");
        } else {
            System.out.println("Not a Power of 2");
        }
        sc.close();
    }
}
