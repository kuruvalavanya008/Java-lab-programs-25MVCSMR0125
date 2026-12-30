package week5;

class ChittiDad {

    void nani() {
        System.out.println("ChittiDad Won");
    }

}

class Chitti extends ChittiDad {
    void nani() {
        System.out.println("Chitti won");
    }

    void jumka() {
        System.out.println("lakme jumka");
    }

}

public class RuntimePolymorphismEx {
    public static void main(String[] args) {

//        ChittiDad obj1 = new ChittiDad();
//       Chitti obj2 = new Chitti();

        ChittiDad obj = new Chitti();
        obj.nani();
        Chitti obj3 = new Chitti();
        obj3.jumka();
    }
}

/*
ChittiDad obj = new Chitti();
reference            actual object
 */
