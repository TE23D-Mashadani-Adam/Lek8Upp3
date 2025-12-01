package Vehicles;

abstract public class Vehicle {
    protected String model;
    protected int year;

    public Vehicle(String model, int year) {
        if (year > 1885) {
            this.year = year;
        }else{
            throw new IllegalArgumentException("No car were created before 1885!");
        }
        this.model = model; 
    }

    public void info(){
        System.out.println("Model: " + this.model + " Year: " + this.year);
    }

    abstract void draw();
    abstract void type();
    
}
