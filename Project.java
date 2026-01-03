import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Car {

    // DECLARE CAR VARIABLES
    private String carId;
    private String brand;
    private String model;
    private double basePricePerDay;
    private boolean isAvailable;

    // DECLARING CONSTRUCTOR

    public Car(String carId, String brand, String model, double basePricePerDay) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = true;
    }

    // GETTER METHODS

    public String getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getmodel() {
        return model;
    }

    public double calculatePrice(int rentalDays) {
        return basePricePerDay * rentalDays;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rent() {
        isAvailable = false;
    }

    public void returnCar() {
        isAvailable = true;
    }

}

class Customer {

    // DECLARE CUSTOMER VARIABLES
    private String customerAadharId;
    private String customerName;

    // DECLARING CONSTRUCTOR

    public Customer(String customerAadharId, String customerName) {
        this.customerAadharId = customerAadharId;
        this.customerName = customerName;
    }

    // GETTER METHODS

    public String getcustomerAadharId() {
        return customerAadharId;
    }

    public String getcustomerName() {
        return customerName;
    }

}

class Rental {

    // DECLARE OBJETCT-TYPE VARIABLES

    private Car car;
    private Customer customer;

    // DECLARE RENTAL VARIABLES
    private int days;

    // DECLARING CONSTRUCTOR

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }

    // GETTER METHODS
    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }

}

class CarRentalSytem {

    // DEACLARING LISTS

    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    // DECLARING CONSTRUCTOR

    public CarRentalSytem() {
        cars = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
    }

    // ADDING INFORMATION METHODS

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void rentCar(Car car, Customer customer, int days) {
        if (car.isAvailable()) {
            car.rent();
            rentals.add(new Rental(car, customer, days));
        } else {
            System.out.println("Car is not available for rent.");
        }
    }

    public void returnCar(Car car) {
        Rental rentalToRemove = null;
        for (Rental rental : rentals) {
            if (rental.getCar() == car) {
                rentalToRemove = rental;
                break;
            }
        }
        if (rentalToRemove != null) {
            rentals.remove(rentalToRemove);
            car.returnCar();
        } else {
            System.out.println("Car was not rented.");
        }
    }

    public void menu(){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("====  CAR RENTAL SYSTEM ====");
            System.out.println("1. Rent a Car");
            System.out.println("2. Return a Car");
            System.out.println("3. EXIT");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1){
                System.out.println("\n ====Rent a CAR====\n");
                System.out.println("Enter your name: ");
                String customerName = sc.nextLine();
                System.out.println("\nAvaliable Cars: ");
                for(Car car: cars){
                    if(car.isAvailable()){
                        System.out.println(car.getCarId()+ "- "+car.getBrand()+" -->"+car.getmodel());
                    }
                }
                System.out.println("Enter the carId you want to rent: ");
                String carId = sc.nextLine();
                System.out.println("Enter the no. of days for rent: ");
                int days = sc.nextInt();
                sc.nextLine();

                Customer newCustomer = new  Customer("CUS"+(customers.size()+1), customerName);
                addCustomer(newCustomer);

                Car selectedCar = null;
                for(Car car: cars){
                    if(car.getCarId().equals(carId)   &&   car.isAvailable()){
                        selectedCar = car;
                        break;
                    }
                }

                if(selectedCar != null){
                    double totalPrice = selectedCar.calculatePrice(days);
                    System.out.println("==== Rental Information");
                    System.out.println("CustomerID = "+ newCustomer.getcustomerAadharId());
                    System.out.println("Customer Name = "+newCustomer.getcustomerName());
                    System.out.println("Car: "+selectedCar.getBrand()+ "--> "+ selectedCar.getmodel());
                    System.out.println("Rental Days = "+days);
                    System.out.printf("Total Cost = %.2f%n", totalPrice);

                    System.out.println("Confirme Rental: (Y/N): ");
                    String confirm = sc.nextLine();

                    if(confirm.equalsIgnoreCase("Y")){
                        rentCar(selectedCar,newCustomer,days);
                        System.out.println("Car Rented Successfully. \n\n");
                    }
                    else{
                        System.out.println("Rented Canceled.");
                    }
                }
                else{
                    System.out.println("Invalid Car Selection OR Car is not available for the rent.");
                }
            }

            else if (choice == 2) {
                System.out.println("==== Return a Car ====");
                System.out.println("Enter the carId you want to return: ");
                String carId = sc.nextLine();

                Car carToReturn = null;
                for(Car car: cars){
                    if(car.getCarId().equals(carId)  &&  !car.isAvailable()){
                        carToReturn = car;
                        break;
                    }
                }

                if(carToReturn != null){
                    Customer customer = null;
                    for(Rental rental: rentals){
                        if(rental.getCar() == carToReturn){
                            customer = rental.getCustomer();
                            break;
                        }
                    }

                    if(customer != null){
                        returnCar(carToReturn);
                        System.out.println("Car Returned Successfully by"+customer.getcustomerName()+"\n\n");
                    }
                    else{
                        System.out.println("Car was not rented OR rental information missing.\n\n");
                    }
                }
                else{
                    System.out.println("Invalid CarId or Car is now rented.\n\n");
                }
            }

            else if (choice == 3) {
                break;
            }
            else{
                System.out.println("Invalid choice. Please Enter a valid option.");
            }

            System.out.println("Thanks for Using the CAR RENTAL SYSTEM.");
        }
    }
}

public class Project {
    public static void main(String[] ar) {

        CarRentalSytem rentalSytem = new CarRentalSytem();

        Car car1 = new Car("C001", "TOYOTA", "FORTUNER", 1750.0);
        Car car2 = new Car("C002", "MAHINDRA", "SCORPIO", 550.0);
        Car car3 = new Car("C003", "HONDA", "SWIFT", 350.0);
        Car car4 = new Car("C004", "KIA", "SELTOS", 1250.0);
        Car car5 = new Car("C005", "TATA", "WAGONR", 430.0);

        rentalSytem.addCar(car1);
        rentalSytem.addCar(car2);
        rentalSytem.addCar(car3);
        rentalSytem.addCar(car4);
        rentalSytem.addCar(car5);

        rentalSytem.menu();
    }
}