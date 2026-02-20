public class testerProgram4 {
    public static void main(String[] args) {
        MathTool tool = new MathTool();
        int n = 20;
        int iterations = 1_000_000;

        long startRecursive = System.currentTimeMillis();
        for (int i = 0; i < iterations; i++) {
            tool.factorialRecursive(n);
        }
        long endRecursive = System.currentTimeMillis();
        System.out.println("Recursive time: " + (endRecursive - startRecursive) + " ms");

        long startIterative = System.currentTimeMillis();
        for (int i = 0; i < iterations; i++) {
            tool.factorialIterative(n);
        }
        long endIterative = System.currentTimeMillis();
        System.out.println("Iterative time: " + (endIterative - startIterative) + " ms");
    }
}