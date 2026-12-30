public class Hello {
    int count = 7;

    int inc() {
        return count + 1;
    }

    public static void main(String[] args) {
        System.out.println(new Hello().inc());
    }
}
