package Interface;
interface InterfaceDemo{
    int add(int a,int b);
    default int multi(int c,int d){
        return 0;
    }
    static int divide(int a,int b){
        return a/b;
    }

}

class Interface implements InterfaceDemo{
    @Override
    public int add(int a, int b) {
        return a+b;
    }

    //We can also Override default Method


    @Override
    public int multi(int c, int d) {
        return c*d;
    }
}
public class InterfaceTest {
    public static void main(String[] args) {
        Interface obj=new Interface();
        System.out.println(obj.add(10,30));
        System.out.println(obj.multi(45,10));

        System.out.println(InterfaceDemo.divide(45,5));




    }
}
