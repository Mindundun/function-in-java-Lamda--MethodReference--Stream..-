import java.util.function.BiFunction;
import java.util.function.Supplier;

class Member {
    private String name;
    private int age;

    public Member() {}

    public Member(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + "]";
    }    
}

public class ConstructorMethodReference {
    public static void main(String[] args) {
        // 메소드 참조
        Supplier<Member> supplier = Member::new;
        
        // Lamda 표현식
        // Supplier<Member> supplier = () -> new Member();
        System.out.println(supplier.get());

        // 매개변수 있는 생성자

        // 메소드 참조
        BiFunction<String, Integer, Member> func = Member::new;

        // Lamda
        // BiFunction<String, Integer, Member> func = (name, age) -> new Member(name, age);
        System.out.println(func.apply("박민둔둔", 20));
    }
}