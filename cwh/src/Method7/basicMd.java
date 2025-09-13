package Method7;

public class basicMd {
//    static  boolean logic(int x,int y){
//        return x>y;
//    }

    boolean logic(int x,int y){      // can only be called using object
        return x>y;
    }

    public static void main(String[] args) {
        //boolean c = logic(100,20);

        basicMd obj = new basicMd(); // object creation
        boolean c = obj.logic(2,3);

        System.out.println(c);
    }
}
