package week4;

class Student {

    private int sid;
    private String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0)
            this.sid = sid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}

public class EncapsulationEx {

    public static void main(String[] args) {

        Student obj = new Student();

        obj.setSid(101);
        obj.setSname("abhi");

        System.out.println("Student ID: " + obj.getSid());
        System.out.println("Student Name: " + obj.getSname());
    }
}