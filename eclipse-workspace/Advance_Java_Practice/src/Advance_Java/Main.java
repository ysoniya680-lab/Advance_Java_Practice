
package Advance_Java;

//interface MathOperation {
// int operation(int a);
//}
//
//public class Main {
// public static void main(String[] args) {
//    
//    MathOperation square = (a) -> a * a;
//   
//   int num = 5;
//   
//   int result = square.operation(num);
//    System.out.println("Square of " + num + " is: " + result);
// }
//}
//
//2

//interface MaxOperation {
//    int max(int a, int b);
//}
//
//public class Main {
//    public static void main(String[] args) {
//        MaxOperation maxVal = (a, b) -> (a > b) ? a : b;
//
//        System.out.println(maxVal.max(10, 20)); // 20
//    }
//}
//3 question 

//interface JoinString {
//    String join(String a, String b);
//}
//
//public class Main {
//    public static void main(String[] args) {
//        JoinString js = (a, b) -> a + b;
//
//        System.out.println(js.join("Hello ", "World"));
//    }
//}
// 4 question
//interface CheckDivisible {
//    boolean check(int n);
//}
//
//public class Main {
//    public static void main(String[] args) {
//        CheckDivisible cd = (n) -> n % 3 == 0;
//
//        System.out.println(cd.check(9)); // true
//    }
//}

// 5 question
//interface CheckNumber {
//    boolean isGreaterThanTen(int n);
//}
//
//public class Main {
//    public static void main(String[] args) {
//        CheckNumber cn = (n) -> n > 10;
//
//        System.out.println(cn.isGreaterThanTen(15)); // true
//    }
//}
// 6 question
//interface Message {
//    String say();
//}
//
//public class Main {
//    public static void main(String[] args) {
//        Message msg = () -> "Hello Lambda!";
//
//        System.out.println(msg.say());
//    }
//}
// 7 question
//interface IsPositive {
//    boolean check(int n);
//}
//
//public class Main {
//    public static void main(String[] args) {
//        IsPositive ip = (n) -> n > 0;
//
//        System.out.println(ip.check(5)); // true
//    }
//}
// Method Reference 1 :
//class Greeter {
//    public void sayHello(String name) {
//        System.out.println("Hello " + name);
//    }
//}
//
//interface Greeting {
//    void greet(String name);
//}
//
//public class Main {
//    public static void main(String[] args) {
//        Greeter g = new Greeter();
//
//        Greeting gr = g::sayHello;  // method reference
//        gr.greet("Soniya");
//    }
//}
// Method Reference 2:
//interface StringLength {
//    int getLength(String s);
//}
//
//public class Main {
//    public static void main(String[] args) {
//        StringLength sl = String::length;
//
//        System.out.println(sl.getLength("Java")); // 4
//    }
//}
// 
// program 1 Calculator Interface
//interface Calculator {
//    static int square(int n) {
//        return n * n;
//    }
//
//    static int cube(int n) {
//        return n * n * n;
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        System.out.println(Calculator.square(3)); // 9
//        System.out.println(Calculator.cube(3));   // 27
//    }
//}
// Program 2 MathUtility Interface
interface MathUtility {

    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}

public class Main {
    public static void main(String[] args) {
        int num = 7;

        System.out.println("Even: " + MathUtility.isEven(num));
        System.out.println("Prime: " + MathUtility.isPrime(num));
    }
}