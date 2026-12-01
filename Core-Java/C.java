import java.util.Scanner;
public class C {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                count++;
            }
        }
        if(count ==0){
            System.out.println("Print "+ n + " is a Prime number ");
        }else{
            System.out.println(n + " is not a Prime number ");
        }

    }
}
