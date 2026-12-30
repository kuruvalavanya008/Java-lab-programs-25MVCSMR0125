package week6;

abstract class Chitti {
    abstract void carEngine();
}

class Nani extends Chitti {
    @Override
    void carEngine() {
        System.out.println("bwm car engine");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        Chitti obj = new Nani();
        obj.carEngine();

    }
}


/*
 abstraction 2 types

 abstract class
 interface

 hiding implementation sharing only essential parts

note:
if there is 1 abstract class or 1 interface
there should be at least 1 class which implements it


abstract class

can have interface variables
contains constructors
supports only single inheritance
uses extends keyword
can have abstract or concrete method
instance and static variables
cannot create object

interface:

only public static float variables
no constructor
supports multiple inheritance
uses implements keyword
can have abstract & private,default,static methods
constants only
cannot create object
 */