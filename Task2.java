package Week3_Tutorial;

public class Task2 {

    // 1. Calculate Area of Rectangle
    public void calculateArea(double length, double width) {
        double area = length * width;

        System.out.println("Area of Rectangle: " + area);
    }

    // 2. Calculate Area of Square
    public void calculateArea(double side) {
        double area = side * side;

        System.out.println("Area of Square: " + area);
    }

    // 3. Calculate Area of Triangle
    public void calculateArea(double base, double height, boolean isTriangle) {
        double area = 0.5 * base * height;

        System.out.println("Area of Triangle: " + area);
    }

    // Main Method
    public static void main(String[] args) {

        // Creating an object of AreaCalculator
        Task2 calculator = new Task2();

        // Calling Rectangle Method
        calculator.calculateArea(10, 5);

        // Calling Square Method
        calculator.calculateArea(6);

        // Calling Triangle Method
        calculator.calculateArea(8, 4, true);
    }
}