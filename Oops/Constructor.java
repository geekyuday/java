package Oops;

public class Constructor {
    public static void main(String[] args) {
       Complex num1 = new Complex();
       num1.print();
       Complex num2 = new Complex(10,20);
       num2.print();
    }
}

class Complex{
    int real,img;

    Complex(){
        System.out.println("Default Constructor called");
    }
    Complex(int a,int b){
        System.out.println("parametrised Constructor called");
        real = a;
        img = b;
    }
    void print(){ // member function
        System.out.println(real +" + "+img+" i");
    }
}