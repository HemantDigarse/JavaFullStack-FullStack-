package Java8;
@FunctionalInterface
 interface Calculator{
     int add(int a,int b);
 }
// Before java 8

//class Implemantion implements Calculator{
//    @Override
//    public int add(int a, int b) {
//        return a+b;
//    }
//}
//public class FunctionalInterfaceDemo {
//
//    public static void main(String[] args) {
//        Implemantion obj=new Implemantion();
//        System.out.println(obj.add(45,15));
//    }
//}

//After java 8

public class FunctionalInterfaceDemo{
    public static void main(String[] args) {
        Calculator calc=(a,b)->a+b;//lembda expression
        System.out.println(calc.add(45,49));
    }
}