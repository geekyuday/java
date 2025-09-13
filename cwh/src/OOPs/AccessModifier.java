package OOPs;
class Myemployee{
    private int id;
    private String name;
    public void setName(String n){ // setter
        name = n;
    }
    public String getName(){  // getter
        return name;
    }
    public  void setId(int n){
        id = n;
    }
    public int getId(){
        return id;
    }

}


public class AccessModifier {
    public static void main(String[] args) {
        Myemployee e = new Myemployee();
        e.setId(6);
        e.setName("geeky");
        System.out.println(e.getName());
        System.out.println(e.getId());

        Myemployee e2 = new Myemployee();
        e2.setName("Platinum");
        e2.setId(222);
        System.out.println(e2.getId());
        System.out.println(e2.getName());
    }
}
