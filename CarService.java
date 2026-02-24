package org.carmanagement;
import java.util.ArrayList;

public class CarService {

    private ArrayList<Car> carList = new ArrayList<>();

    // Add car
    public void addCar(Car car) {
        carList.add(car);
        System.out.println("Car added successfully!");
    }

    // View all cars
    public void viewCars() {
        if (carList.isEmpty()) {
            System.out.println("No cars available.");
        } else {
            for (Car car : carList) {
                car.displayCar();
            }
        }
    }
}