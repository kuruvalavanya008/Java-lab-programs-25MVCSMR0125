package week3;

public class eventExample {
    static class Student {
        int sid;
        String sname;

        public int getSid() {
            return sid;
        }

        public void setSid(int sid) {
            this.sid = sid;
        }

        public String getSname() {
            return sname;
        }

        public void setSname(String sname) {
            this.sname = sname;
        }
    }

    public static class EncapsulationEx {
        public static void main(String[] args) {

            Student obj = new Student();
            obj.sid = 125;
            obj.sname = "chitti";

            System.out.println(obj.sid);
            System.out.println(obj.sname);


        }
    }
}
