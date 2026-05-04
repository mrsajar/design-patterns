package PrototypePattern;

public class CallingPrototype {
    public static void main(String[] args) throws CloneNotSupportedException {
        Employee employee = new Employee("sajar", 10000);
        System.out.println(employee.showName());

        Employee employee1 = (Employee) employee.clone();

        employee1.setName("akash");

        System.out.println(employee1.showName());
    }
}
