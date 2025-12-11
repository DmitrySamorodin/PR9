public class TestStaticMain {
    public static void main(String[] args) {
        TestStatic obj = new TestStatic();

        System.out.println(obj.instanceVar);
        System.out.println(TestStatic.staticVar);
        obj.instanceMethod();
        TestStatic.staticMethod();

    }
}