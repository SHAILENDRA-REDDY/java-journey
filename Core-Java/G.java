import java.math.BigInteger;
import java.util.*;
public class G {
    static void main(String[] args) {
        BigInteger a = new BigInteger("2000");
        BigInteger b = new BigInteger("400");
        BigInteger c = BigInteger.TEN;

        System.out.println(a.add(b));
        System.out.println(a.subtract(b));
        System.out.println(a.multiply(b));
        System.out.println(a.divide(b));
        System.out.println(a.remainder(b));
        System.out.println(a.pow(5));
        System.out.println(a.compareTo(b));
        System.out.println(c);

    }
}
