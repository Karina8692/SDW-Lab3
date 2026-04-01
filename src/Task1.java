import java.time.Year;
import java.util.InputMismatchException;
import java.util.Scanner;

class Car {
    private int id;
    private String make;
    private String model;
    private int year;
    private String color;
    private String regNumber;
    private double price;

    public Car(int id, String make, String model, int year, String color, String regNumber, double price) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
        this.regNumber = regNumber;
        this.price = price;
    }

    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getPrice() { return price; }

    public static void printTableHeader() {
        System.out.println("-------------------------------------------------------------------------------------------------");
        System.out.printf("| %-4s | %-12s | %-15s | %-6s | %-10s | %-12s | %-10s |\n",
                "ID", "Марка", "Модель", "Рік", "Колір", "Реєстр. №", "Ціна, $");
        System.out.println("-------------------------------------------------------------------------------------------------");
    }

    public void printRow() {
        System.out.printf("| %-4d | %-12s | %-15s | %-6d | %-10s | %-12s | %-10.2f |\n",
                id, make, model, year, color, regNumber, price);
    }
}

public class Task1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Car[] cars = {
                new Car(1, "Toyota", "Camry", 2015, "Чорний", "AA1234BB", 12500.00),
                new Car(2, "Honda", "Civic", 2018, "Білий", "BC5678AO", 14000.50),
                new Car(3, "Toyota", "Corolla", 2020, "Червоний", "KA9012CE", 18200.00),
                new Car(4, "Ford", "Focus", 2010, "Синій", "AX3456II", 6500.00),
                new Car(5, "Honda", "Civic", 2012, "Сірий", "BM7890AA", 8000.00),
                new Car(6, "BMW", "X5", 2022, "Чорний", "AI1111TT", 55000.00)
        };

        System.out.println("\n--- БАЗА ДАНИХ АВТОМОБІЛІВ ---");
        printCarArray(cars);

        System.out.println("\n[Пошук 1] Автомобілі заданої марки.");
        System.out.print("Введіть марку автомобіля (напр. Toyota): ");
        String searchMake = scanner.nextLine();
        filterByMake(cars, searchMake);

        System.out.println("\n[Пошук 2] Автомобілі заданої моделі, старші за N років.");
        System.out.print("Введіть модель автомобіля (напр. Civic): ");
        String searchModel = scanner.nextLine();
        int nYears = getValidInt(scanner, "Введіть кількість років N (більше за 0): ");
        filterByModelAndAge(cars, searchModel, nYears);

        System.out.println("\n[Пошук 3] Автомобілі заданого року випуску, дорожчі за задану ціну.");
        int searchYear = getValidInt(scanner, "Введіть рік випуску (напр. 2015): ");
        double minPrice = getValidDouble(scanner, "Введіть мінімальну ціну у $: ");
        filterByYearAndPrice(cars, searchYear, minPrice);

        scanner.close();
    }

    private static void filterByMake(Car[] cars, String make) {
        boolean found = false;
        Car.printTableHeader();
        for (Car car : cars) {
            if (car.getMake().equalsIgnoreCase(make)) {
                car.printRow();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Відсутні дані за заданим критерієм пошуку (Марка: " + make + ").");
        }
        System.out.println("-------------------------------------------------------------------------------------------------");
    }

    private static void filterByModelAndAge(Car[] cars, String model, int nYears) {
        boolean found = false;
        int currentYear = Year.now().getValue(); // Отримання поточного року

        Car.printTableHeader();
        for (Car car : cars) {
            int age = currentYear - car.getYear();
            if (car.getModel().equalsIgnoreCase(model) && age > nYears) {
                car.printRow();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Відсутні дані за заданим критерієм пошуку (Модель: " + model + ", Вік > " + nYears + " років).");
        }
        System.out.println("-------------------------------------------------------------------------------------------------");
    }

    private static void filterByYearAndPrice(Car[] cars, int year, double minPrice) {
        boolean found = false;
        Car.printTableHeader();
        for (Car car : cars) {
            if (car.getYear() == year && car.getPrice() > minPrice) {
                car.printRow();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Відсутні дані за заданим критерієм пошуку (Рік: " + year + ", Ціна > " + minPrice + ").");
        }
        System.out.println("-------------------------------------------------------------------------------------------------");
    }

    private static void printCarArray(Car[] cars) {
        Car.printTableHeader();
        for (Car car : cars) {
            car.printRow();
        }
        System.out.println("-------------------------------------------------------------------------------------------------");
    }

    private static int getValidInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                if (value < 0) {
                    System.out.println("Помилка: Значення не може бути від'ємним. Спробуйте ще раз.");
                    continue;
                }
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Помилка: Неправильний тип даних! Очікується ціле число. Спробуйте ще раз.");
                scanner.nextLine();
            }
        }
    }

    private static double getValidDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                if (value < 0) {
                    System.out.println("Помилка: Ціна не може бути від'ємною. Спробуйте ще раз.");
                    continue;
                }
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Помилка: Неправильний тип даних! Очікується число (використовуйте кому для дробової частини). Спробуйте ще раз.");
                scanner.nextLine(); 
            }
        }
    }
}