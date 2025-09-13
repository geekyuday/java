package OOPs;
// Custom class

class  employee{
    int id;
    String name;
    int salary;
    public int getSalary(){
        return salary;
    }
    public String getName(){
        return  name;
    }

    public void setName(String name) {
        this.name = name;
    }

    void  printDetails(){
        System.out.println( "Id -> "+id +"Name -> "+name);
    }
    employee(){}
    employee(int id,String name){
        this.id = id;
        this.name = name;
    }
}

public class basic {
    public static void main(String[] args) {
        employee e1 = new employee();
        e1.id = 12;
        e1.name = "geeky";
        System.out.println(e1.id +" -> "+e1.name);

        employee p = new employee(8,"Uday");
        p.printDetails();
        System.out.println(e1.getName());
        e1.setName("Platinum");
        System.out.println(e1.getName());
        e1.salary = 200000;
        System.out.println(e1.getSalary());
    }
}
