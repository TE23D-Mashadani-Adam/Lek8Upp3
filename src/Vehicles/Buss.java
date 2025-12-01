package Vehicles;

public class Buss extends Vehicle implements Drivable, PassengerCarrier {
    protected int seats;

    public Buss(String model, int year, int seats) {
        super(model, year);
        this.seats = seats;
    }

    @Override
    void draw() {
        // TODO Auto-generated method stub
        
    }

    @Override
    void type() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void drive() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void pickUpPassengers(int amount) {
        // TODO Auto-generated method stub
        
    }

    

    
}
