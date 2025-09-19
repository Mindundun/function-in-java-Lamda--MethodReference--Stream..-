import java.util.function.Function;

public class FunctionInterface {
    public static void main(String[] args) {
        Function<String, Integer> stringToInteger = (str) -> Integer.parseInt(str);
        System.out.println(stringToInteger.apply("321"));       // 321 출력
        System.out.println(stringToInteger.apply("321") + 20);  // 341 출력
    }
}
