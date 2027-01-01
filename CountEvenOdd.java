import java.util.Scanner;
public class CountEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
        }
        countevenodd(n,arr);
    }
    int even = 0;
    int odd = 0;
    for(int i=0;i<n;i++){
      if (numbers[i] % 2 == 0) {
        even++;
        } else {
            odd++;
      }
  }
  System.out.println("Even numbers count: " + even);
  System.out.println("Odd numbers count: " + odd);
  sc.close();
   }
}
