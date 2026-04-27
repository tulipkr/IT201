interface Exam{
    void percent_cal();
}

class Student{
    String name;
    int rollno, marks1, marks2;
    void input(String nm, int rn, int m1, int m2){
        name=nm;
        rollno=rn;
        marks1=m1;
        marks2=m2;
    }
    void show(){
        System.out.println("Student Name: "+name);
        System.out.println("Marks 1 out of 100: "+marks1);
        System.out.println("Marks 2 out of 100: "+marks2);
    }
}

class Result extends Student implements Exam{
    double pct;
    public void percent_cal(){
        pct=((marks1+marks2)/200.0)*100;
        System.out.println("Pecentage obtained: "+pct);
    }
}

public class ExamInterface {
    public static void main(String[] args) {
        Result rs=new Result();
        rs.input("Tulip K",31,95,98);
        rs.show();
        rs.percent_cal();
    }
}
