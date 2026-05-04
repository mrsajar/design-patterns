package PrototypePattern;

public class Employee implements Cloneable {

    private String name;

    private int salary;

    public void setName(String name){this.name = name;}
    public void setSalary(int salary){this.salary = salary;}

    public String getName(){return this.name;}
    public int getSalary(){return this.salary;}

    public Employee(String name, int salary){
        this.name = name;
        this.salary = salary;
    }

    public String showName(){
        return name;
    }

    public Object clone() throws CloneNotSupportedException{
      return super.clone();
    }
}
