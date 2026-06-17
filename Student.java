import java.sql.SQLOutput;

public class Student {
    int id;
    String name;
    int age;
    double marks;
    Student(int id,String name,int age,double marks){
        this.id=id;
        this.name=name;
        this.age=age;
        this.marks=marks;
    }
    void display(){
        System.out.println("=====================");
        System.out.println("   STUDENT DETAILS");
        System.out.println("=====================");
        System.out.println("ID:"+id);
        System.out.println("NAME:"+name);
        System.out.println("AGE:"+age);
        System.out.println("MARKS:"+marks);
        System.out.println("======================");
        System.out.println();
    }
}
