import factories.*;
import interfaces.IVehicle;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Добро пожаловать в систему создания транспорта!");
        System.out.println("Выберите тип транспорта:");
        System.out.println("1 - Автомобиль");
        System.out.println("2 - Мотоцикл");
        System.out.println("3 - Грузовик");
        System.out.println("4 - Автобус (новый тип)");

        int choice = scanner.nextInt();
        scanner.nextLine();

        VehicleFactory factory = null;

        switch (choice) {
            case 1:
                System.out.print("Введите марку автомобиля: ");
                String carBrand = scanner.nextLine();
                System.out.print("Введите модель автомобиля: ");
                String carModel = scanner.nextLine();
                System.out.print("Введите тип топлива: ");
                String fuelType = scanner.nextLine();
                factory = new CarFactory(carBrand, carModel, fuelType);
                break;

            case 2:
                System.out.print("Введите тип мотоцикла (спортивный/туристический): ");
                String bikeType = scanner.nextLine();
                System.out.print("Введите объем двигателя (в см³): ");
                int engineVolume = scanner.nextInt();
                scanner.nextLine();
                factory = new MotorcycleFactory(bikeType, engineVolume);
                break;

            case 3:
                System.out.print("Введите грузоподъемность (в тоннах): ");
                double loadCapacity = scanner.nextDouble();
                System.out.print("Введите количество осей: ");
                int axles = scanner.nextInt();
                scanner.nextLine();
                factory = new TruckFactory(loadCapacity, axles);
                break;

            case 4:
                System.out.print("Введите количество пассажиров: ");
                int passengers = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Введите название компании: ");
                String company = scanner.nextLine();
                factory = new BusFactory(passengers, company);
                break;

            default:
                System.out.println("Неверный выбор.");
                scanner.close();
                return;
        }

        IVehicle vehicle = factory.createVehicle();
        System.out.println("\n--- Создано транспортное средство ---");
        vehicle.drive();
        vehicle.refuel();

        scanner.close();
    }
}