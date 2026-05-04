package FactoryDesignPattern;

public class CallingFactory {
    public static void main(String[] args) {

        EngineFactory carFactory = new CarFactory();
        Engine engine = carFactory.startEngine();
        engine.start();
    }
}
