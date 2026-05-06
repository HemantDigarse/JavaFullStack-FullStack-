package Lambda;
//class ThreadLambda extends Thread{
//    @Override
//    public void run() {
//        for(int i=0;i<5;i++){
//            System.out.println("child Thread.......");
//        }
//    }
//}Inheritance Method
public class LamdaDemo {
    public static void main(String[] args) {
//        ThreadLambda obj=new ThreadLambda();

        Runnable obj1=()->{
            for (int i=0;i<5;i++){
                System.out.println("hello child thread is here using Lambda Expression.....");
            }
        };
       new Thread(obj1).start();

        for(int i=0;i<5;i++){
            System.out.println("main Thread.......");//Output is totally depends on TS
        }
    }
}
