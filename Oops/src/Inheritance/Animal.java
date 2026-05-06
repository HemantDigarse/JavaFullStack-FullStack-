package Inheritance;

public class Animal {
    void eat(){
        System.out.println("Eating Something For Survival");
    }

    void sound(){
        System.out.println("trrr trrrr");
    }





}

class Dog extends Animal{
    @Override
    void sound() {
        System.out.println("bark bark.....");
    }
}
