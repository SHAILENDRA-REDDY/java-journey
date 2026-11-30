import java.util.Scanner;
public class MUL_DIV {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a: ");
        float a = sc.nextInt();
        System.out.println("Enter the value of b: ");
        float b = sc.nextInt();

        float mul = a*b ;
        System.out.println("The Multiplication of a and b is: "+ mul);
        if(b==0){
            System.out.println("Invalid answer " +" Enter the value of b greater than 0 ");
        }else{
            float div = a/b;
            System.out.println("The Division of a and b is:"+ div);

        }
    }
}
