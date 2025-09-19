import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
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
        return "Person [name=" + name + ", age=" + age + "]";
    }    
}

public class ComparatorExample {
    public static void main(String[] args) {
        List<Person> persons = new ArrayList<>();

        persons.add(new Person("일민둔", 40));
        persons.add(new Person("이민둔", 20));
        persons.add(new Person("삼민둔", 10));
        persons.add(new Person("사민둔", 30));
        persons.add(new Person("오민둔", 50));

        // persons.forEach((person) ->
        //     System.out.println(person)
        // );
        
        // 나이를 오름차순으로 정렬
        Comparator<Person> comparator = (p1, p2) -> {
            return p1.getAge() - p2.getAge(); // 오름차순 정렬
            // return - (p1.getAge() - p2.getAge()); // 내림차순 정렬
        };

        Collections.sort(persons, comparator);
        System.out.println(persons);

        // 이름을 오름차순으로 정렬
        Comparator<Person> comparator2 = (p1, p2) -> {
            return p1.getName().compareTo(p2.getName()); // 오름차순 정렬
            // return - p1.getName().compareTo(p2.getName()); // 내림차순 정렬
        };

        Collections.sort(persons, comparator2);
        System.out.println(persons);
    }
}
