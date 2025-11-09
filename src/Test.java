public class Test {
    public static void main(String[] args) {
        Runnable r=()->{
            Runnable r2=()->{
                System.out.println("线程2");
            };
            new Thread(r2).start();
            System.out.println("线程1");
        };
        new Thread(r).start();
    }
}
