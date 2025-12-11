public class TestStatic {
    int instanceVar = 42;
    static int staticVar = 100;

    void instanceMethod() {
        System.out.println("Метод экземпляра");
    }

    static void staticMethod() {
        System.out.println("Статический метод");
    }
}