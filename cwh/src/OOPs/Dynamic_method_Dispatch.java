package OOPs;

class phone{
    public void name(){

    }
    public void greeting(){
        System.out.println("Good morning");
    }
}

class smartphone extends phone{
        public void Swagat(){
            System.out.println("Aapka Swagat hai");
        }
}

public class Dynamic_method_Dispatch {
    public static void main(String[] args) {
        phone obj = new phone();
        smartphone smobj = new smartphone();
        smobj.greeting();
        obj.greeting();
        smobj.Swagat();


        //
        phone obj1 = new smartphone(); // allowed
        //smartphone smobj1 = phone();   // not allowed
    }
}
