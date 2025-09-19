import java.util.function.Consumer;

public class ConsumerInterface {
    public static void main(String[] args) {
        Consumer<String> printMessage = (msg) -> System.out.println(msg);
        printMessage.accept("Hello, Lamda!");
    }
}
