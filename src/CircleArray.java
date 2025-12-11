public class CircleArray {
    public static void main(String[] args) {
        System.out.println("Массив объектов Circle\n");

        Circle[] circles = new Circle[5];

        circles[0] = new Circle(2.5);
        circles[1] = new Circle(3.0);
        circles[2] = new Circle(1.5);
        circles[3] = new Circle(4.0);
        circles[4] = new Circle(2.0);

        System.out.println("Создано кругов: " + Circle.getNumberOfObjects());

        System.out.println("\nВсе круги:");
        for (int i = 0; i < circles.length; i++) {
            double area = circles[i].getArea();
            System.out.printf("Круг %d: радиус=%.1f, площадь=%.2f\n",
                    i+1, circles[i].getRadius(), area);
        }

        Circle largest = findLargestCircle(circles);

        System.out.printf("\nКруг с максимальной площадью:\n");
        System.out.printf("Радиус: %.1f\n", largest.getRadius());
        System.out.printf("Площадь: %.2f\n", largest.getArea());
    }

    static Circle findLargestCircle(Circle[] circles) {
        Circle largest = circles[0];

        for (int i = 1; i < circles.length; i++) {
            if (circles[i].getArea() > largest.getArea()) {
                largest = circles[i];
            }
        }

        return largest;
    }
}