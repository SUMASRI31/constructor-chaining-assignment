package com.codegnan.constructorchainingassignment;
import java.util.Scanner;
public class Vehicle {

	
		    private String vehicleNo;
		    private String brand;
		    private double fuelConsumed;
		    private double distanceTravelled;

		    // Default constructor (constructor chaining)
		    public Vehicle() {
		        this("NA", "Unknown", 0.0, 0.0);
		    }

		    // Parameterized constructor
		    public Vehicle(String vehicleNo, String brand, double fuelConsumed, double distanceTravelled) {
		        this.vehicleNo = vehicleNo;
		        this.brand = brand;
		        this.fuelConsumed = fuelConsumed;
		        this.distanceTravelled = distanceTravelled;
		    }

		    // Method to calculate mileage
		    public double calculateMileage() {
		        return this.distanceTravelled / this.fuelConsumed;
		    }

		    // Display details
		    public void displayDetails() {
		        System.out.println("Vehicle Details:");
		        System.out.println("Vehicle No: " + this.vehicleNo);
		        System.out.println("Brand: " + this.brand);
		        System.out.println("Fuel Consumed: " + this.fuelConsumed);
		        System.out.println("Distance Travelled: " + this.distanceTravelled);
		        System.out.println("Mileage: " + this.calculateMileage() + " km/l");
		    }
		

		public class VehicleMileageTracker {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        String vehicleNo = sc.next();
		        String brand = sc.next();
		        double fuel = sc.nextDouble();
		        double distance = sc.nextDouble();

		        Vehicle v = new Vehicle(vehicleNo, brand, fuel, distance);
		        v.displayDetails();

		        sc.close();
		    }
		}


	}


