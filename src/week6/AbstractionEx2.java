package week6;

abstract class Shape {
    abstract void area();
}

class Rectangle extends Shape {
    @Override
    void area() {
        System.out.println(10*20);
    }
}
class Square extends Shape {
    @Override
    void area() {
        System.out.println(10 * 10);
    }
}
public class AbstractionEx2 {
    public static void main(String[] args) {


    }

}

