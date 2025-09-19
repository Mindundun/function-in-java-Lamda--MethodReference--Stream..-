import java.util.function.Predicate;

public class PredicateInterface {
    public static void main(String[] args) {
        Predicate<Integer> isEven = (num) -> num % 2 == 0;
        System.out.println(isEven.test(10));    // true 출력
        System.out.println(isEven.test(11));    // false 출력        
    }
}
