package practice;
public class Practice {

    public static void main(String[] args) {
        
    }
}

class Vehicle{
    String brand;
    String model;
    double rentPD;
    Vehicle(String brand, String model, double rentPD){
        this.brand = brand;
        this.model = model;
        this.rentPD = rentPD;
    }
    void display(String brand, String model, double rentPD){
        System.out.println("Brand :" + brand);
        System.out.println("Model :" + model);
        System.out.println("Rent Per Day:" + rentPD);
    }
}

class Car extends Vehicle{
    int numberOD;
    int rentD;
    Car(String brand, String model, double rentPD, int numberOD, int rentD){
        super(brand, model, rentPD);
        this.rentD= rentD;
        this.numberOD= numberOD;
    }
    void display(String brand, String model, double rentPD, int numberOD, int rentD){
        super.display(brand, model, rentPD);
        System.out.println("NUMBER OF Doors: "+ numberOD);
        System.out.println("Rental days: " + rentD);
    }
}