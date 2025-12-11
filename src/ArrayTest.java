import java.util.Date;

public class ArrayTest {
    public static void main(String[] args) {
        System.out.println("Массивы объектов\n");

        System.out.println("1. Код с ошибкой:");
        showError();

        System.out.println("\n2. Исправленный код:");
        showFixed();

        System.out.println("\n3. Практический пример:");
        practicalExample();
    }

    static void showError() {
        Date[] dates = new Date[3];
        System.out.println("dates[0] = " + dates[0]);

        try {
            System.out.println(dates[0].toString());
        } catch (NullPointerException e) {
            System.out.println("Ошибка: " + e.getClass().getSimpleName());
        }
    }

    static void showFixed() {
        Date[] dates = new Date[3];

        dates[0] = new Date();
        dates[1] = new Date(123, 0, 1);
        dates[2] = new Date(100, 0, 1);

        System.out.println("Правильно инициализированный массив:");
        for (Date date : dates) {
            System.out.println("  " + date);
        }
    }

    static void practicalExample() {
        Date[] dates = new Date[5];

        for (int i = 0; i < dates.length; i++) {
            dates[i] = new Date();
        }

        for (int i = 0; i < dates.length; i++) {
            System.out.println("dates[" + i + "] = " + dates[i]);
        }
    }
}
