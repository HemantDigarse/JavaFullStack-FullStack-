package ParameterizedConstructor;

public class Student {
    String name;
    int age;
    String Course;
    Student(String name,int age){
        this.name=name; //instance=local;
        this.age=age;


    }


    Student(String name,int age,String Course){
        this.name=name; //instance=local;
        this.age=age;
        this.Course=Course;
    }
    public void Biodata(){

        System.out.println(name  +age);
    }


    public void Biodata1(){

        System.out.println(name  +  age + Course);
    }


    public static void main(String[] args) {
        Student std1=new Student("Hemant",21);
        Student std2=new Student("Shyam",22,"Computer Science(AIML)");
        std1.Biodata();
        std2.Biodata1();
    }
}
