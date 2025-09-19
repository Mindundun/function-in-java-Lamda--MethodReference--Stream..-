import java.util.ArrayList;
import java.util.List;

class Person1 {
    private String name;
    private int age;

    public Person1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person1 [name=" + name + ", age=" + age + "]";
    }    
}

public class IterableForEachExample {
    
    public static void main(String[] args) {
        List<Person1> persons = new ArrayList<>();

        persons.add(new Person1("일민둔", 40));
        persons.add(new Person1("이민둔", 20));
        persons.add(new Person1("삼민둔", 10));
        persons.add(new Person1("사민둔", 30));
        persons.add(new Person1("오민둔", 50));

        // 메소드 참조
        persons.forEach(System.out::println);

        // Lamda 
        persons.forEach((p) -> System.out.println(p));
    }
}
