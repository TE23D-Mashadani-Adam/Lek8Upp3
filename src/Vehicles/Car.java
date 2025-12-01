package Vehicles;


public class Car extends Vehicle implements Drivable{
    private int horsePower;

    public Car(String model, int year, int horsePower) {
        super(model, year);
        this.horsePower = horsePower;
    }

    @Override
    void draw() {
        
    }

    @Override
    void type() {
        
    }

    @Override
    public void drive() {
        
    }

    void revEngine(){
        System.out.println("Engine is revving");
    }
    
}
