public class App {
    public static void main(String[] args) throws Exception {
        
        MyCall<String> obj = () -> "Hello, Lamda!";
        System.out.println(obj.myCall());

    }
}
