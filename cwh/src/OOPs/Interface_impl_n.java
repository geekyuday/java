package OOPs;
interface  shapes{
    // but in interface all method are abstract method no normal method
    // you can add properties in interface and print using obj of class that implement it
    // you can not update properties because it is final
    void area();
    void ShapeName();

    int properties = 10;     // final
}

class rectangle implements shapes{
    int l,b;
    rectangle(int x,int y){
        l = x;
        b = y;
    }
    @Override
    public void area() {
        System.out.println("Area of rec : "+(l*b));
    }

    @Override
    public void ShapeName() {
        System.out.println("Rectangle");
    }
}

public class Interface_impl_n {
    public static void main(String[] args) {
        rectangle r = new rectangle(10,8);
        r.ShapeName();
        r.area();
        System.out.println(r.properties);
    }
}
