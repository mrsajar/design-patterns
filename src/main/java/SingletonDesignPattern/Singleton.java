package SingletonDesignPattern;

public class Singleton {

    private static volatile Singleton instance;

    private Singleton(){
        // Prevent reflection instantiation
        if (instance != null){
            throw new RuntimeException("Need to create instance by using get instance method");
        }
    }

    public static Singleton getInstance(){

        if (instance == null){
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
    public void showMessage() {
        System.out.println("Singleton instance: " + this.hashCode());
    }


    public static void main(String[] args) {
        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 =  Singleton.getInstance();

        System.out.println(singleton1 == singleton2);
        singleton1.showMessage();
    }
}
