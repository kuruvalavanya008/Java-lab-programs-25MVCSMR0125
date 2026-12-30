package week2;
class bgrm{
    String name;
    int age;

    bgrm(String name){
        this.name = name;
    }
    void cry(){
        System.out.println(" bgrm is crying");
    }
}
public class bgrmExapmle {
    public static void main(String[] args) {
        bgrm obj = new bgrm("chitti");
        System.out.println(obj.name);
    }
}
