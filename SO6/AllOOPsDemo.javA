// 1. Encapsulation
class ChargerAccount {
    private String name;
    private double balance;

    public ChargerAccount(String name, double balance) {
        this.name = name;
        setBalance(balance);
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // avoiding negative balance
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative.");
        }
    }
}

// 2. Inheritance
class Charger {
    String id;
    double rate;

    Charger(String id, double rate) {
        this.id = id;
        this.rate = rate;
    }

    void showInfo() {
        System.out.println("Charger ID: " + id + ", Rate: Rs." + rate + "/kWh");
    }
}

class FastCharger extends Charger {
    double extraFee;

    FastCharger(String id, double rate, double extraFee) {
        super(id, rate);
        this.extraFee = extraFee;
    }

    void showFastInfo() {
        showInfo();
        System.out.println("Fast charge fee: Rs." + extraFee);
    }
}

// 3. Polymorphism (Overriding + Overloading)
class BaseCharger {
    double getBill(double units) {
        return units * 10.0;
    }

    // method overloading
    void checkStatus() {
        System.out.println("Status: Available");
    }

    void checkStatus(String place) {
        System.out.println("Status at " + place + ": Available");
    }
}

class HighwayCharger extends BaseCharger {
    // method overriding
    @Override
    double getBill(double units) {
        return (units * 16.0) + 50.0;
    }
}

// 4. Abstract Class
abstract class ElectricVehicle {
    String model;

    ElectricVehicle(String model) {
        this.model = model;
    }

    abstract void charge();

    void showModel() {
        System.out.println("Model: " + model);
    }
}

class EVCar extends ElectricVehicle {
    EVCar(String model) {
        super(model);
    }

    @Override
    void charge() {
        System.out.println(model + " is charging with CCS2 fast port.");
    }
}

// 5. Interface
interface Billable {
    void printBill(double amount);

    default void footer() {
        System.out.println("Thanks for using green energy!");
    }
}

class Receipt implements Billable {
    @Override
    public void printBill(double amount) {
        System.out.println("Total paid: Rs." + amount);
    }
}

// Main class to run all topics
public class AllOOPsDemo {
    public static void main(String[] args) {

        System.out.println("--- 1. Encapsulation ---");
        ChargerAccount acc = new ChargerAccount("Manohar", 500);
        System.out.println(acc.getName() + " balance: Rs." + acc.getBalance());
        acc.setBalance(-50);
        System.out.println("Balance after invalid try: Rs." + acc.getBalance());
        acc.setBalance(850);
        System.out.println("Updated balance: Rs." + acc.getBalance());

        System.out.println("\n--- 2. Inheritance ---");
        FastCharger fc = new FastCharger("DC-201", 16.0, 50.0);
        fc.showFastInfo();

        System.out.println("\n--- 3. Polymorphism ---");
        BaseCharger c1 = new BaseCharger();
        BaseCharger c2 = new HighwayCharger();
        System.out.println("Normal bill (10 units): Rs." + c1.getBill(10));
        System.out.println("Highway fast bill (10 units): Rs." + c2.getBill(10));
        c1.checkStatus();
        c1.checkStatus("Highway Hub");

        System.out.println("\n--- 4. Abstract Class ---");
        ElectricVehicle car = new EVCar("Tata Nexon EV");
        car.showModel();
        car.charge();

        System.out.println("\n--- 5. Interface ---");
        Billable r = new Receipt();
        r.printBill(210);
        r.footer();
    }
}
