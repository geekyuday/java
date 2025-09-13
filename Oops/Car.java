package Oops;

public class Car extends Vehicle{

    String color;
    void Start(){ // method overriding
        super.Start();
        System.out.println(this);
        System.out.println(this.model+" car is Starting");
    }

    public static void main(String[] args) {
        Car obj = new Car();
        obj.WheelCount = 4;
        obj.color = "red";
        obj.model = "I10";
        obj.Start();
    }
}
