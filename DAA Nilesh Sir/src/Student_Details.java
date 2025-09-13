public class Student_Details {
    static  class student{
        String name;
        int serial ;
        String branch;
        int ph;


        student(String name,int serial,String branch,int ph){      // constructor
            this.branch = branch;
            this.name = name;
            this.serial = serial;
            this.ph = ph;
        }

        void display(){
            
            System.out.println("Name : " + name);
            System.out.println("Serial : " + serial);
            System.out.println("Branch : "+branch);
            System.out.println("Phone number : "+ph);
        }


    }
    public static void main(String[] args) {
        student s = new student("geeky",100,"CSE(AI)",930476921);
        s.display();
    }
}
