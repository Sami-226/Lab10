public class test {

    public static void main(String[] args) {

        if (Calculator.add(3, 2) != 5) {
            throw new RuntimeException("Test Failed");
        }

        System.out.println("All tests passed!");
        System.out.println("great job!");
    }
}
