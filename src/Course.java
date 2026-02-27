public class Course {
    String CourseCode;
    String CourseName;
    int Credits;

    public Course(String CourseName,String CourseCode,int Credits){
        this.CourseCode = CourseCode;
        this.CourseName = CourseName;
        this.Credits = Credits;

    }
    @Override
    public String toString(){
        return "[" + CourseCode + "] " + CourseName + " (" + Credits + " hrs)" ;
    }

}
