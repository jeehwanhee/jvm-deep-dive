// javac -g JHSDBTestCase.java
// jdb -Xmx10m -XX:+UseSerialGC -XX:-UseCompressedOops JHSDBTestCase
// stop at JHSDBTestCase$Test:11
public class JHSDBTestCase {
    static class Test {
        static ObjectHolder staticObj = new ObjectHolder();
        ObjectHolder instanceObj = new ObjectHolder();

        void foo() {
            ObjectHolder localObj = new ObjectHolder();
            System.out.println("done"); // 중단점 설정
        }
    }

    private static class ObjectHolder {}

    public static void main(String[] args) {
        Test test = new JHSDBTestCase.Test();
        test.foo();
    }
}