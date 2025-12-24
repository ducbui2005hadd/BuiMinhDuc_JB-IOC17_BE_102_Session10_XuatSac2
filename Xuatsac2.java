import java.util.ArrayList;
import java.util.Scanner;

class Vehicle {
    protected String brand;
    protected int year;
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }
    public void showInfo() {
        System.out.print("Brand: " + brand + ", Year: " + year);
    }
    public void startEngine() {
        System.out.println("Vehicle engine starts...");
    }
    public void move() {
        System.out.println(brand + " is moving.");
    }
    public void move(int speed) {
        System.out.println(brand + " is moving at " + speed + " km/h.");
    }
}

class MotorVehicle extends Vehicle {
    protected String fuelType;
    public MotorVehicle(String brand, int year, String fuelType) {
        super(brand, year);
        this.fuelType = fuelType;
    }
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("\nFuel Type: " + fuelType);
    }
}

class Car extends MotorVehicle {
    public Car(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }
    @Override
    public void startEngine() {
        System.out.println(brand + " (Car) engine starts: Vroom Vroom!");
    }
    public void openTrunk() {
        System.out.println(brand + " trunk is opening...");
    }
}

class Motorcycle extends MotorVehicle {
    public Motorcycle(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }
    @Override
    public void startEngine() {
        System.out.println(brand + " (Motorcycle) engine starts: Brum Brum!");
    }
    public void doWheelie() {
        System.out.println(brand + " is doing a wheelie!");
    }
}

class Truck extends MotorVehicle {
    public Truck(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }
    @Override
    public void startEngine() {
        System.out.println(brand + " (Truck) engine starts: RRRRRR!");
    }
    public void loadCargo() {
        System.out.println(brand + " is loading cargo...");
    }
}

public class Xuatsac2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Vehicle> list = new ArrayList<>();
        list.add(new Car("Toyota", 2020, "Gasoline"));
        list.add(new Motorcycle("Honda", 2018, "Gasoline"));
        list.add(new Truck("Volvo", 2022, "Diesel"));
        int choice;
        do {
            System.out.println("\n========= VEHICLE MANAGEMENT MENU =========");
            System.out.println("1. Hiển thị thông tin tất cả phương tiện");
            System.out.println("2. Kiểm tra Overriding: startEngine()");
            System.out.println("3. Kiểm tra Overloading: move()");
            System.out.println("4. Kiểm tra đa hình runtime (Vehicle array/list)");
            System.out.println("5. Gọi hành vi đặc trưng của từng loại");
            System.out.println("6. Thêm phương tiện mới");
            System.out.println("0. Thoát");
            System.out.println("===========================================");
            System.out.print("Chọn chức năng: ");

            while (!sc.hasNextInt()) {
                System.out.print("Vui lòng nhập số: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- THÔNG TIN PHƯƠNG TIỆN ---");
                    for (Vehicle v : list) {
                        v.showInfo();
                        System.out.println("--------------------");
                    }
                    break;
                case 2:
                    System.out.println("\n--- OVERRIDING: startEngine() ---");
                    for (Vehicle v : list) {
                        v.startEngine();
                    }
                    break;
                case 3:
                    System.out.println("\n--- OVERLOADING: move() ---");
                    if (!list.isEmpty()) {
                        Vehicle v = list.get(0);
                        v.move();
                        v.move(80);
                    }
                    break;
                case 4:
                    System.out.println("\n--- POLYMORPHISM RUNTIME ---");
                    for (Vehicle v : list) {
                        v.startEngine();
                    }
                    break;
                case 5:
                    System.out.println("\n--- HÀNH VI ĐẶC TRƯNG CỦA TỪNG LOẠI ---");
                    for (Vehicle v : list) {
                        if (v instanceof Car) {
                            ((Car) v).openTrunk();
                        } else if (v instanceof Motorcycle) {
                            ((Motorcycle) v).doWheelie();
                        } else if (v instanceof Truck) {
                            ((Truck) v).loadCargo();
                        }
                    }
                    break;
                case 6:
                    System.out.println("\n--- THÊM PHƯƠNG TIỆN MỚI ---");
                    System.out.print("Loại (car/motorcycle/truck): ");
                    String type = sc.nextLine().toLowerCase();
                    System.out.print("Brand: ");
                    String brand = sc.nextLine();
                    System.out.print("Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Fuel Type: ");
                    String fuel = sc.nextLine();

                    if (type.equals("car")) {
                        list.add(new Car(brand, year, fuel));
                    } else if (type.equals("motorcycle")) {
                        list.add(new Motorcycle(brand, year, fuel));
                    } else if (type.equals("truck")) {
                        list.add(new Truck(brand, year, fuel));
                    } else {
                        System.out.println("Loại không hợp lệ!");
                    }
                    break;
                case 0:
                    System.out.println("Thoát chương trình...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
        sc.close();
    }
}