import java.util.function.Function;

public class ObjMethodReference {    
    public static void main(String[] args) {
        
        // 문자열을 전달해서 대문자로 변환
        Function<String, String> func1 = (str) -> str.toUpperCase();
        System.out.println(func1.apply("func1 : mindundun get java"));

        
        Function<String, String> func2 = String::toUpperCase;
        System.out.println(func2.apply("func2 : mindundun get java"));
    }
}
