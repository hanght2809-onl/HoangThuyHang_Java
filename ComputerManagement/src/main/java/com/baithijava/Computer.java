package com.baithijava;

public class Computer {

    private int id;
    private String manufacturer;
    private int year;
    private double price;

    public Computer() {
        this(0, "Unknown", 0, 0.0);
    }

    public Computer(int id, String manufacturer,
                    int year, double price) {
        if (id < 0) {
            throw new IllegalArgumentException(
                "ID cannot be negative!");
        }
        if (manufacturer == null || manufacturer.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Manufacturer cannot be empty!");
        }
        if (year < 0) {
            throw new IllegalArgumentException(
                "Year cannot be negative!");
        }
        if (price < 0 || !Double.isFinite(price)) {
            throw new IllegalArgumentException(
                "Invalid price!");
        }

        this.id = id;
        this.manufacturer = manufacturer.trim();
        this.year = year;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException(
                "ID cannot be negative!");
        }
        this.id = id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        if (manufacturer == null || manufacturer.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Manufacturer cannot be empty!");
        }
        this.manufacturer = manufacturer.trim();
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 0) {
            throw new IllegalArgumentException(
                "Year cannot be negative!");
        }
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0 || !Double.isFinite(price)) {
            throw new IllegalArgumentException(
                "Invalid price!");
        }
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("ID: " + getId());
        System.out.println("Manufacturer: " + getManufacturer());
        System.out.println("Year of manufacture: " + getYear());
        System.out.printf("Price: %.2f%n", getPrice());
    }
}