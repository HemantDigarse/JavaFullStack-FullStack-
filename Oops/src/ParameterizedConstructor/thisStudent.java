package ParameterizedConstructor;

public class thisStudent {
    String name;
    int age;
    String Course;
    thisStudent(){
        this("Unkown",0);

    }
    //when thisStudent->default constructor is called then it will called parameterized constructor
    thisStudent(String name,int age){
        this.name=name; //instance=local;
        this.age=age;


    }

    void showDetails(){
        System.out.println("Name: "+name+" Age: "+age);
    }
    public void  showDetails1(thisStudent std2){
        System.out.println("Name: "+name+" Age: "+age);
    }

    public static void main(String[] args) {
        thisStudent std1=new thisStudent();
        thisStudent std2=new thisStudent("Hemant",21);
        std1.showDetails();
        std2.showDetails();
        std2.showDetails1(std2);






    }
}
