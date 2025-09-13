package string;

public class String_Basic {
    public static void main(String[] args) {
        String name = "geeky";
        String name1 = "geeky";    // name2 point name

        String new_name = new String("geeky");
        System.out.println(name);
        System.out.println(name1);
        System.out.println(new_name);

        // Comparing String
        if(name == name1)       // == compare reference of string
            System.out.println("Both name are same");

        if(name ==new_name){
            System.out.println("Both name and new_name are same");
        }
        else System.out.println("Both name new_name are not same");

        if(name .equals(new_name)){     //equal() compare value rather than reference
            System.out.println("Both name and new_name are same");
        }
        else System.out.println("Both name new_name are not same");
    }
}
