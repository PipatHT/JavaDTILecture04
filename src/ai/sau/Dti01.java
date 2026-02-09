package ai.sau;

public class Dti01 {
    public static int dataA = 10;

    public int dataB = 20;
    public static void show1(){
        System.out.println(111);
    }

    public void show4(){
        System.out.println(444);
    }

    public void show2(){
        System.out.println(222);
    }

    public static void show3(){
        System.out.println(333);
        show1();
        System.out.println(dataA);
    }
}
