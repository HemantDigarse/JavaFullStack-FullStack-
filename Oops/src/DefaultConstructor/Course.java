package DefaultConstructor;



public class Course {
    String course;
    int duration;
    Course(){ //default Constructor
        System.out.println("Constructor is Called");
    }

    public void skill(){
        System.out.println(course);
    }
    public void skill1(Course c2){
        System.out.println(course);
    }
    public static void main(String[] args) {
        Course c1=new Course();
        c1.course="Java Full Stack";
        c1.skill();
        Course c2=new Course();
        c2.course="Devops";
        c2.skill();

    }
}
