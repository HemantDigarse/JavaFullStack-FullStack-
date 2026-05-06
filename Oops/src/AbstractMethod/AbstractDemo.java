package AbstractMethod;
abstract class Abstract{
     abstract int add(int a,int b);
}

class AbstractCal extends Abstract{

    @Override
    int add(int a, int b) {
        return a+b;
    }
}
public class AbstractDemo {
    public static void main(String[] args) {
        AbstractCal obj=new AbstractCal();
        obj.add(45,59);


    }

}
