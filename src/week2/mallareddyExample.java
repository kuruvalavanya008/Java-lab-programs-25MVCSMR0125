package week2;

class vishwa{
    int students;
    int teachers;

    void teaching(){
        System.out.println(teachers);
    }
}
public class mallareddyExample {
    public static void main(String[] args) {
        vishwa college = new vishwa();
        college.teachers = 55;

        college.teaching();

    }

}
