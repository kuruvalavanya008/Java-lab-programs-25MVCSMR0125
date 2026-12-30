package week5;


class Ammamma {

}

class Amma extends Ammamma {

}

class Son extends Amma{

}

public class InstanceOfEx {
    public static void main(String[] args) {

        Son obj = new Son();
        System.out.println(obj instanceof Son);
        System.out.println(obj instanceof Ammamma);
        System.out.println(obj instanceof Amma);

        Ammamma obj1 = new Amma();

        System.out.println();

        System.out.println(obj1 instanceof Son);
        System.out.println(obj instanceof Ammamma);
        System.out.println(obj1 instanceof Amma);

    }
}
