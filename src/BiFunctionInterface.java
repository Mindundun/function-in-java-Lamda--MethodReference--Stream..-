import java.util.function.BiFunction;

public class BiFunctionInterface {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> func = (num1, num2) -> num1 + num2;
        System.out.println(func.apply(1, 7)); // 8 출력
    }
}
