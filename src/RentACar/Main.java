package RentACar;

public class Main{
    public static void main(String[] args) {
        CarRental rentalSystem = new CarRental();

        Car car1 = new Car("C001", "Toyota", "Camry", 60.0); // Different base price per day for each car
        Car car2 = new Car("C002", "Honda", "Accord", 70.0);
        Car car3 = new Car("C003", "Mahindra", "Thar", 150.0);
        Car car4 = new Car("C004","Hyundai","Creta",90.0);
        Car car5 = new Car("C005", "BMW","X7" , 195.0);
        
        rentalSystem.addCar(car1);
        rentalSystem.addCar(car2);
        rentalSystem.addCar(car3);
        rentalSystem.addCar(car4);
        rentalSystem.addCar(car5);
        

        rentalSystem.menu();
    }
}
