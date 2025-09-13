package Oops;

// Creation of new user defined data type ie Class
public class Student {   // student class
    public String name; // accessible in outside the package or differrent pakage
    // private int rno; // only accessible in class
    int rno;
    double percentage;

    final String schoolName = "PCE";

    private static int numberOfStudents;


    public Student(){
        ++numberOfStudents;
    }

    public Student(String naam,int roll, double per){   // Constructor
        name = naam;
        rno = roll;
        percentage = per;
        ++numberOfStudents;
    }

    
    public int getRno(){    // getter
        return rno;
    }

    public static int getNumberOfStudent(){
        return numberOfStudents;
    }

    public void setRno(int rno){   // setter
        this.rno = rno;
    }
}
