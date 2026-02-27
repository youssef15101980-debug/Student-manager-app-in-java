import java.util.ArrayList;

public class Student{
    String name;
    int id;
    double gpa;
    ArrayList<Course> enrolledCourses = new ArrayList<>();

   public Student(String name,int id, double gpa){
        this.name = name;
        this.id = id;
        this.gpa = gpa;
    }


    public void enroll(Course c){
       enrolledCourses.add(c);
       System.out.println(this.name  +  "Has successfully enrolled in " + c.CourseName);
    }



    @Override
   public String toString(){
       return "ID: " + id + " | Name: " + name + " | gpa: " + gpa + " | Courses: " + enrolledCourses ;
    }

}