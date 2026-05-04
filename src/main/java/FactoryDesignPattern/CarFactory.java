package FactoryDesignPattern;

public class CarFactory extends EngineFactory{
    public Engine startEngine(){
        return new Car();
    }
}