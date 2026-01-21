package Inheritance;

public class Client {
    public static void main(String[] args) {
        // case - 1

        // P obj  = new P();
        // System.out.println(obj.d);
        // System.out.println(obj.d2);
        // obj.fun();
        // obj.fun2();

        // case - 2
        
        // P obj = new C();
        // System.out.println(obj.d); //2
        // System.out.println(obj.d2); //20
        // System.out.println(((C)(obj)).d1); //10
        // System.out.println(((C)(obj)).d); //1

        // obj.fun(); // c ka access hoga  // method overriding
        // obj.fun2();
        // ((C)(obj)).fun1();

        // case - 3 - wrong as it creates run time error

        // C obj = new P(); // runtime error
        // System.out.println(obj.d);
        // System.out.println(obj.d1);
        // System.out.println(obj.d2);

        C obj = new C();

        System.out.println(obj.d); // 1
        System.out.println(obj.d1); // 10
        System.out.println(obj.d2); //20
        System.out.println(((P)(obj)).d); 
        obj.fun();
        obj.fun1();
        obj.fun2();
        ((P) (obj)).fun();

    }
}
