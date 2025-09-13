package OOPs;

class base {
    private int x;
    private int y;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}


class derived extends base {        //          Derived class
        private int z;

        public int getZ() {
            return z;
        }

        public void setZ(int z) {
            this.z = z;
        }
    }


    public class Inheritance {
        public static void main(String[] args) {
            base b = new base();
            b.setX(4);
            b.setY(5);
            System.out.println(b.getX() + " -> " + b.getY());

            derived d = new derived();
            d.setZ(14);
            d.setY(15);
            d.setX(8);
            System.out.println(d.getZ() +" -> "+d.getY());
            System.out.println(d.getX() + " -> " + d.getY());
        }
    }

