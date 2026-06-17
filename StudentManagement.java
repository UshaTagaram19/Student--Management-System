import java.util.*;
public class StudentManagement {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Student>students=new ArrayList<>();
        while(true){
            System.out.println("1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Search Students");
            System.out.println("4.Delete Students");
            System.out.println("5.Update Student");
            System.out.println("6.Exit");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter Student Id:");
                    int id=sc.nextInt();
                    boolean exist=false;
                    for(Student s: students){
                        if(s.id==id){
                            exist=true;
                            break;
                        }
                    }
                    if(exist){
                        System.out.println("Student ID already exists!");
                        break;
                    }
                    sc.nextLine();
                    System.out.println("Enter Student Name:");
                    String name=sc.nextLine();
                    System.out.println("Enter Student Age:");
                    int age=sc.nextInt();
                    System.out.println("Enter Student Marks:");
                    int marks=sc.nextInt();
                    students.add(new Student(id,name,age,marks));

                    System.out.println("Student Added!");
                    break;
                case 2:
                    for(Student s:students)
                        s.display();
                    break;
                case 3:
                    System.out.println("Enter Student id:");
                    int searchid=sc.nextInt();
                    boolean found=false;
                    for(Student s:students){
                        if(s.id==searchid){
                            s.display();
                            found=true;
                        }

                    }
                    if(!found)
                        System.out.println("Student not found!");
                    break;
                case 4:
                    System.out.println("Enter ID to delete");
                    int deleteID=sc.nextInt();
                    students.removeIf(s->s.id==deleteID);
                    System.out.println("Student Deleted!");
                    break;
                case 5:
                    System.out.println("Enter Student ID to update:");
                    int updateID=sc.nextInt();
                    boolean update=false;
                    for(Student s:students){
                        if(s.id==updateID){
                            System.out.println("Enter new name:");
                            sc.nextLine();
                            s.name=sc.nextLine();
                            System.out.println("Enter new age:");
                            s.id=sc.nextInt();
                            System.out.println("Enter new marks:");
                            s.marks=sc.nextDouble();
                            System.out.println("Student Updated Successfully!");
                            update=true;
                            break;
                        }
                    }
                    if(!update)
                    System.out.println("Student not found!");
                    break;
                case 6:
                    System.out.println("Exited");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }

    }
}
