public class TestErrors {
    SimpleCircle c = new SimpleCircle();

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 3: Поиск и исправление ошибок ===\n");

        System.out.println("1. ИСХОДНЫЙ КОД С ОШИБКАМИ:");
        System.out.println("   public class C {");
        System.out.println("       public static void main(String[] args) {");
        System.out.println("           method1();        // ← ОШИБКА 1");
        System.out.println("       }");
        System.out.println("       public void method1() {");
        System.out.println("           method2();");
        System.out.println("       }");
        System.out.println("       public static void method2() {");
        System.out.println("           System.out.println(\"What is area \" + c.getArea()); // ← ОШИБКА 2");
        System.out.println("       }");
        System.out.println("       Circle c = new Circle();");
        System.out.println("   }");

        System.out.println("\n2. ОШИБКИ в коде:");
        System.out.println("   ОШИБКА 1: В static методе main() пытаемся вызвать не-static метод method1()");
        System.out.println("   ОШИБКА 2: В static методе method2() пытаемся обратиться к не-static полю c");

        System.out.println("\n3. ИСПРАВЛЕННЫЙ КОД:");
        System.out.println("   Два способа исправления:");
        System.out.println("   Способ 1: Сделать все методы static");
        System.out.println("   Способ 2: Создать объект класса");

        System.out.println("\n4. ДЕМОНСТРАЦИЯ исправленного кода:");
        demonstrateFixedCode();
    }

    public static void demonstrateFixedCode() {
        System.out.println("\n   Вариант А: Используем static методы и поля");
        showStaticVersion();

        System.out.println("\n   Вариант Б: Используем объект класса");
        showObjectVersion();
    }

    public static void showStaticVersion() {
        System.out.println("   public class C {");
        System.out.println("       static Circle c = new Circle();  // ← static поле");
        System.out.println("       ");
        System.out.println("       public static void main(String[] args) {");
        System.out.println("           method1();  // ← Теперь можно, метод static");
        System.out.println("       }");
        System.out.println("       ");
        System.out.println("       public static void method1() {  // ← static метод");
        System.out.println("           method2();");
        System.out.println("       }");
        System.out.println("       ");
        System.out.println("       public static void method2() {  // ← static метод");
        System.out.println("           System.out.println(\"Area: \" + c.getArea());");
        System.out.println("       }");
        System.out.println("   }");
    }

    public static void showObjectVersion() {
        System.out.println("\n   Или так - создаем объект:");
        System.out.println("   public class C {");
        System.out.println("       Circle c = new Circle();");
        System.out.println("       ");
        System.out.println("       public static void main(String[] args) {");
        System.out.println("           C obj = new C();  // ← Создаем объект");
        System.out.println("           obj.method1();    // ← Вызываем через объект");
        System.out.println("       }");
        System.out.println("       ");
        System.out.println("       public void method1() {");
        System.out.println("           method2();");
        System.out.println("       }");
        System.out.println("       ");
        System.out.println("       public void method2() {");
        System.out.println("           System.out.println(\"Area: \" + c.getArea());");
        System.out.println("       }");
        System.out.println("   }");

        System.out.println("\n5. Практический пример (запускается сейчас):");
        runPracticalExample();
    }

    public static void runPracticalExample() {
        TestErrors example = new TestErrors();

        example.c.setRadius(2.5);

        System.out.println("\n   Результат работы исправленного кода:");
        System.out.println("   - Создан объект класса TestErrors");
        System.out.println("   - Установлен радиус круга: 2.5");

        System.out.print("   - method1() вызван: ");
        example.method1();

        System.out.print("   - method2() вызван: ");
        example.method2();
    }

    public void method1() {
        System.out.println("method1 вызван");
        method2();  // Можно вызвать из method1, так как он тоже не static
    }

    public void method2() {
        System.out.println("Площадь круга: " + c.getArea());
    }
}
