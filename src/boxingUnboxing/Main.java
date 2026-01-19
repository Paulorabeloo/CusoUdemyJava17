package boxingUnboxing;

public class Main {
    public static void main(String[] args) {

        //boxxing
        int x = 20;

        Object obj = x;

        System.out.println(obj);
        //unboxxing
        int y = (int) obj * 2;

        System.out.println(y);

        //wrapper classes
        int j = 30;

        Integer objt = j;

        System.out.println(objt);

        int k = objt * 2;

        System.out.println(k);
    }
}