import java.util.*;

class person{
    void print(){
        System.out.println("Hello");
    }
}
class teacher extends person{
    void teacherdetails(){
        System.out.println("teacher of cse");
    }
}

class student extends person{
    void studentdetails(){
        System.out.println("student of engineering");
    }
}

class graduatestudent extends student{
    void graduatedetails(){
        System.out.println("graduate student of computer science");
    }
}
public class inheritance {
    public static void main(String[] args){
        teacher t = new teacher();
        t.print();
        t.teacherdetails();
        
        student s = new student();
        s.print();
        s.studentdetails();
        
        graduatestudent gs = new graduatestudent();
        gs.print();
        gs.studentdetails();
        gs.graduatedetails();
    }
}

