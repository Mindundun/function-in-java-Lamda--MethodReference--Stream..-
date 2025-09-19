import java.util.function.Predicate;

public class StaticMethodReference {
    
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }
    
    public static void main(String[] args) {
        Predicate<Integer> func = StaticMethodReference::isEven;
        // 위의 코드를 Lamda로 . .
        // Predicate<Integer> func = (num) -> num % 2 == 0;

        System.out.println(func.test(2));   // true 출력
        System.out.println(func.test(5));   // false 출력
    }
}
