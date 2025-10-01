package org.example;

import java.util.*;

/**
 * Клас Airplane представляє літак з основними характеристиками
 * Варіант завдання: C11 = 2 - Клас літак
 *
 * @author Butkevych Yevhenii 
 * @version 1.0
 */
class Airplane implements Comparable<Airplane> {
    private String model;           // Модель літака
    private int passengerCapacity;  // Пасажиромісткість
    private double maxSpeed;        // Максимальна швидкість (км/год)
    private int yearOfManufacture;  // Рік виробництва
    private String airline;         // Авіакомпанія

    /**
     * Конструктор за замовчуванням
     */
    public Airplane() {
        this.model = "Unknown";
        this.passengerCapacity = 0;
        this.maxSpeed = 0.0;
        this.yearOfManufacture = 2000;
        this.airline = "Unknown";
    }

    /**
     * Конструктор з параметрами
     * @param model модель літака
     * @param passengerCapacity пасажиромісткість
     * @param maxSpeed максимальна швидкість
     * @param yearOfManufacture рік виробництва
     * @param airline авіакомпанія
     */
    public Airplane(String model, int passengerCapacity, double maxSpeed,
                    int yearOfManufacture, String airline) {
        this.model = model != null ? model : "Unknown";
        this.passengerCapacity = Math.max(0, passengerCapacity);
        this.maxSpeed = Math.max(0.0, maxSpeed);
        this.yearOfManufacture = yearOfManufacture;
        this.airline = airline != null ? airline : "Unknown";
    }


    public String getModel() { return model; }
    public int getPassengerCapacity() { return passengerCapacity; }
    public double getMaxSpeed() { return maxSpeed; }
    public int getYearOfManufacture() { return yearOfManufacture; }
    public String getAirline() { return airline; }


    public void setModel(String model) {
        this.model = model != null ? model : "Unknown";
    }
    public void setPassengerCapacity(int passengerCapacity) {
        this.passengerCapacity = Math.max(0, passengerCapacity);
    }
    public void setMaxSpeed(double maxSpeed) {
        this.maxSpeed = Math.max(0.0, maxSpeed);
    }
    public void setYearOfManufacture(int yearOfManufacture) {
        this.yearOfManufacture = yearOfManufacture;
    }
    public void setAirline(String airline) {
        this.airline = airline != null ? airline : "Unknown";
    }

    /**
     * Реалізація методу compareTo для сортування
     * Сортування за пасажиромісткістю (зростання), потім за швидкістю (спадання)
     * @param other інший об'єкт Airplane для порівняння
     * @return результат порівняння
     */
    @Override
    public int compareTo(Airplane other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare with null object");
        }

        // Спершу порівнюємо за пасажиромісткістю (за зростанням)
        int capacityComparison = Integer.compare(this.passengerCapacity, other.passengerCapacity);

        if (capacityComparison != 0) {
            return capacityComparison;
        }

        // Якщо пасажиромісткість однакова, порівнюємо за швидкістю (за спаданням)
        return Double.compare(other.maxSpeed, this.maxSpeed);
    }

    /**
     * Перевизначення методу equals для порівняння об'єктів на ідентичність
     * @param obj об'єкт для порівняння
     * @return true якщо об'єкти ідентичні
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Airplane Airplane = (Airplane) obj;
        return passengerCapacity == Airplane.passengerCapacity &&
                Double.compare(Airplane.maxSpeed, maxSpeed) == 0 &&
                yearOfManufacture == Airplane.yearOfManufacture &&
                Objects.equals(model, Airplane.model) &&
                Objects.equals(airline, Airplane.airline);
    }

    /**
     * Перевизначення методу hashCode
     * @return хеш-код об'єкта
     */
    @Override
    public int hashCode() {
        return Objects.hash(model, passengerCapacity, maxSpeed, yearOfManufacture, airline);
    }

    /**
     * Рядкове представлення об'єкта
     * @return рядок з інформацією про літак
     */
    @Override
    public String toString() {
        return String.format("Airplane{model='%s', capacity=%d, speed=%.1f km/h, year=%d, airline='%s'}",
                model, passengerCapacity, maxSpeed, yearOfManufacture, airline);
    }
}

/**
 * Головний клас програми для демонстрації роботи з масивом літаків
 *
 */
public class Lab3 {

    /**
     * Головний виконавчий метод програми
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        try {



            Airplane[] Airplanes = createArray();

            System.out.println("1. Starting array:");
            printArray(Airplanes);


            System.out.println("\n2. Sorted array by speed and Passanger capacity:");
            Arrays.sort(Airplanes);
            printArray(Airplanes);


            Airplane searchAirplane = new Airplane("Boeing 737", 189, 850.0, 2015, "Ukraine International");

            System.out.println("\n3. Search for identical model:");
            System.out.println("Object to find: " + searchAirplane);

            int foundIndex = findIdenticalAirplane(Airplanes, searchAirplane);

            if (foundIndex != -1) {
                System.out.println("Identical object found at position: " + foundIndex);
                System.out.println("Found object: " + Airplanes[foundIndex]);
            } else {
                System.out.println("Identical object was not found");
            }

          
            Airplane notFoundAirplane = new Airplane("Airbus A380", 850, 945.0, 2020, "Emirates");
            System.out.println("\nSearch for defunct object: " + notFoundAirplane);
            int notFoundIndex = findIdenticalAirplane(Airplanes, notFoundAirplane);

            if (notFoundIndex == -1) {
                System.out.println("Object was not found (Expected result)");
            }

        } catch (Exception e) {
            System.err.println("Error during program execution: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Створює та ініціалізує масив літаків тестовими даними
     * @return масив об'єктів Airplane
     */
    private static Airplane[] createArray() {
        Airplane[] Airplanes = new Airplane[7];

        Airplanes[0] = new Airplane("Boeing 737", 189, 850.0, 2015, "Ukraine International");
        Airplanes[1] = new Airplane("Airbus 231", 180, 840.0, 2018, "Wizz Air");
        Airplanes[2] = new Airplane("Boeing 674", 396, 905.0, 2020, "Turkish Airlines");
        Airplanes[3] = new Airplane("Embraer 753", 100, 830.0, 2017, "LOT Polish Airlines");
        Airplanes[4] = new Airplane("Airbus h775", 335, 880.0, 2019, "Lufthansa");
        Airplanes[5] = new Airplane("Boeing 737", 189, 860.0, 2016, "Ryanair"); // Така ж пасажиромісткість, але інша швидкість
        Airplanes[6] = new Airplane("ATR x122", 78, 510.0, 2021, "SkyUp Airlines");

        return Airplanes;
    }

    /**
     * Виводить масив літаків у консоль
     * @param Airplanes масив літаків для виведення
     */
    private static void printArray(Airplane[] Airplanes) {
        if (Airplanes == null || Airplanes.length == 0) {
            System.out.println("Array is empty or null");
            return;
        }

        for (int i = 0; i < Airplanes.length; i++) {
            System.out.printf("[%d] %s%n", i, Airplanes[i]);
        }
    }

    /**
     * Знаходить ідентичний об'єкт у масиві літаків
     * @param Airplanes масив літаків для пошуку
     * @param target об'єкт, який потрібно знайти
     * @return індекс знайденого об'єкта або -1, якщо не знайдено
     */
    private static int findIdenticalAirplane(Airplane[] Airplanes, Airplane target) {
        if (Airplanes == null || target == null) {
            throw new IllegalArgumentException("Array nor object can not be null");
        }

        for (int i = 0; i < Airplanes.length; i++) {
            if (Airplanes[i] != null && Airplanes[i].equals(target)) {
                return i;
            }
        }

        return -1; // Об'єкт не знайдено
    }
}
