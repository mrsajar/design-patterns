package FactoryDesignPattern;

public class BikeFactory extends EngineFactory{
    public Engine startEngine(){
        return new Bike();
    }
}
