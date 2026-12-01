import java.util.Scanner;
public class E {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number :");
        long n = sc.nextLong();
        long reverse_number = 0;
        while(n>0){
            long remaining = n%10;
            reverse_number = reverse_number * 10 + remaining;
            n = n /10;
        }
        System.out.println("Reversed number : " +  reverse_number);
    }
}
