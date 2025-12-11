public class StopWatchTest {
    public static void main(String[] args) {
        StopWatch timer = new StopWatch();

        try {
            Thread.sleep(1500);
        } catch (Exception e) {
            e.printStackTrace();
        }

        timer.stop();

        System.out.println("Тест 1 - Замер времени:");
        System.out.println("Прошло: " + timer.getElapsedTime() + " мс");

        timer.start();

        try {
            Thread.sleep(500);
        } catch (Exception e) {
            e.printStackTrace();
        }

        timer.stop();

        System.out.println("\nТест 2 - Перезапуск:");
        System.out.println("Прошло: " + timer.getElapsedTime() + " мс");

        // 3. Информация
        System.out.println("\nИнформация о таймере:");
        System.out.println("Старт: " + timer.getStartTime());
        System.out.println("Стоп:  " + timer.getEndTime());
    }
}