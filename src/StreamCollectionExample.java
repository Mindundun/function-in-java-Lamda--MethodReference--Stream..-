import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamCollectionExample {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5);
        Stream<Integer> stream = list.stream();

        // stream.forEach(System.out::println);
        stream.forEach(num -> System.out.println(num));

        // ===========filter===========
        List<String> fruits = Arrays.asList("Apple", "PineApple", "Mango", "Avocado", "Orange", "Grape", "Orange");

        System.out.println("------A로 시작되는 과일만 필터링--------");

        fruits.stream()
            .filter(fruit -> fruit.startsWith("A")) // 중개 오퍼레이션
            .forEach(System.out::println);          // 터미널 오퍼레이션
        
        // ===========map===========
        System.out.println("------모든 과일 이름을 대문자로 변환--------");

        fruits.stream()
            .map(String::toUpperCase)           // 중개 오퍼레이션
            .forEach(System.out::println);      // 터미널 오퍼레이션

        // ===========Collect()===========
        System.out.println(fruits);                     // [Apple, PineApple, Mango, Avocado, Orange, Grape, Orange]
        System.out.println(fruits.getClass());          // class java.util.Arrays$ArrayList

        Set<String> uniqueFruits = fruits.stream()  
            .map(String::toLowerCase)                   // 중개 오퍼레이션
            .collect(Collectors.toSet());               // 터미널 오퍼레이션

        System.out.println(uniqueFruits);               // [orange, apple, avocado, pineapple, grape, mango]
        System.out.println(uniqueFruits.getClass());    // class java.util.HashSet

        // ===========map===========
        int sum = list.stream()
                        .mapToInt(Integer::intValue)    // Integer -> int
                        .sum();
        
        System.out.println(sum);
    }   
}
