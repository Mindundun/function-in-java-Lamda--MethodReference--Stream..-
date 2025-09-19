@FunctionalInterface
public interface MyCall<T>  {
    public abstract T myCall();// 추상메소드

    // default method
    default void printDefault(){
        System.out.println("Hello Default!!");
    }

    //static method
    static void printStatic(){
        System.out.println("Hello Static");
    }
}