public class Trap {
    public static void main(String[] args) {
        Integer a = 128;
        Integer b = 128;

        // This will return false
        System.out.println(a == b);

        // This will return true;
        System.out.println(a.equals(b));
    }
}
