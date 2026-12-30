package week2;

class football{
    football(){
        System.out.println("constructor is called");
    }
    int playesr;

    void kick(){
        System.out.println("playing");
    }

}
public class footballExample {
    public static void main(String[] args) {
        football obj = new football();
        obj.kick();
    }
}
