public class TestStaticKeyword {
    // Переменная экземпляра
    int count = 0;

    public static void main(String[] args) {
        System.out.println("Добавление ключевого слова static");

        TestStaticKeyword obj = new TestStaticKeyword();
        obj.count = 5;

        System.out.println("\n1. Анализ методов:");
        System.out.println("- main() - ОБЯЗАТЕЛЬНО static (точка входа в программу)");

        System.out.println("\n2. Метод getCount():");
        System.out.println("- НЕ может быть static, так как использует переменную экземпляра 'count'");
        System.out.println("- Результат: " + obj.getCount());

        System.out.println("\n3. Метод factorial():");
        System.out.println("- МОЖЕТ БЫТЬ static, так как НЕ использует переменные экземпляра");
        System.out.println("- Через класс: factorial(5) = " + factorial(5));
        System.out.println("- Через объект: obj.factorial(5) = " + obj.factorial(5));

        System.out.println("\n4. Правильный вариант класса:");
        System.out.println("public class TestStaticKeyword {");
        System.out.println("    int count;");
        System.out.println("    ");
        System.out.println("    public static void main(String[] args) { ... }");
        System.out.println("    ");
        System.out.println("    public int getCount() {");
        System.out.println("        return count;");
        System.out.println("    }");
        System.out.println("    ");
        System.out.println("    public static int factorial(int n) {");
        System.out.println("        int result = 1;");
        System.out.println("        for (int i = 1; i <= n; i++)");
        System.out.println("            result *= i;");
        System.out.println("        return result;");
        System.out.println("    }");
        System.out.println("}");
    }

    public int getCount() {
        return count;
    }

    public static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}