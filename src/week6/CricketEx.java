package week6;

abstract class Virat {
    abstract void helicopterShot();
    void flick() {
        System.out.printf("i know flick");
    }
}
class Dhoni extends Virat {
    @Override
    void helicopterShot() {
        System.out.println("i know helicapterShot");
    }
}
public class CricketEx {
    public static void main(String[] args) {

        Virat obj = new Dhoni();
        obj.helicopterShot();
        obj.flick();
    }
}
