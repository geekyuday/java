package Oops;
public class StudentClasses {
    
    // Creation of new user defined data type ie Class


    // public static class Student {   // student class
    //     String name;
    //     int rno;
    //     double percentage;
        
    // }


    public static class Car {
        String name;
        String type;
        private int price;
    }

    // Function to print class properties
    public static void fun(Student x){
        System.out.println("Print Student Properties");
        System.out.println(x.name);
        System.out.println(x.percentage);
        System.out.println(x.rno);
    }

    // change function => object in java pass by reference hota hai
    public static void change(Student x){
        x.name = "Platinum";
    }

    public static void main(String[] args) {
        Student s1 = new Student();  // Object creation
        s1.name = "geekyUday";
        s1.rno = 06;
        s1.percentage = 95.6;
        // System.out.println(s1.name);
        // System.out.println(s1.rno);
        // System.out.println(s1.percentage);
        
        System.out.println(Student.getNumberOfStudent());
        fun(s1);
        change(s1);
        System.out.println("After changing the name : "+s1.name);

        System.out.println("Roll no by Getter " + s1.getRno());
        s1.setRno(27);
        System.out.println("Roll no  : " + s1.getRno());

        // Constructor
        Student s2 = new Student("Platinum",01,90);
        fun(s2);

        System.out.println(s1.schoolName);
        // s1.schoolName = "Pce";  //updation not possible because it is final keyword
        System.out.println(Student.getNumberOfStudent());


        // Car object

        Car c1 = new Car();
        c1.name = "Range Rover";
        c1.price = 1;
        c1.type = "SUV";
        System.out.println(c1.name);
        System.out.println(c1.type);
        System.out.println(c1.price+" cr");


    }
}