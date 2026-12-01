public class test {

    public static void main(String[] args) {

        if (Calculator.add(3, 2) != 5) {
            throw new RuntimeException("Test Failed");
        }
        if (Calculator.subtract(3, 2) != 1) {
            throw new RuntimeException("Subtraction test failed");
        }

        System.out.println("All tests passed!");
        System.out.println("great job!");
    }
}
