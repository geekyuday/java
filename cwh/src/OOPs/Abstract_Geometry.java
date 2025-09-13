package OOPs;

abstract class polygon{
    //  abstract class must contain one abstract method
    // as well as it may contain normal method
    // but in interface all method are abstract method no normal method
    public void ab(){
        System.out.println("Hello");
    }
    abstract public void area();
    abstract public void perimeter();
    abstract public void Shapes();
}
class rec extends polygon{
    int l,b;

    public rec(int l, int b) {
        this.l = l;
        this.b = b;
    }

    @Override
    public void area() {
        System.out.println("area of rec : "+(l*b));
    }

    @Override
    public void perimeter() {
        System.out.println("Perimeter of rec : "+(2*(l+b)));
    }

    @Override
    public void Shapes() {
        System.out.println("Rectangle  is pair of two same side = 4 side");
    }
}
public class Abstract_Geometry{
    public static void main(String[] args) {
        rec r = new rec(10,20);
        r.Shapes();
        r.perimeter();
        r.area();

    }
}
