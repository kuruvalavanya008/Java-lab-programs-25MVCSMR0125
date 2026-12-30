
package week3;

class student{
    int Id;
    String name;
    public student() {
    }
    public student(int Id,String name) {
        this.Id = Id;
        this.name=name;

    }
    void  display(){
        System.out.println(Id);
        System.out.println(name);
    }
}
public class StudentEx {
    public static void main(String[] args) {
        student obj=new student();
        student obj1=new student(1,"chitti");

        obj.display();
        obj1.display();

    }
}
