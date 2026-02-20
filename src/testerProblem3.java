import java.util.Scanner;

public class testerProblem3 {
        public static void main(String[] args) {
            StepCounter userA = new StepCounter();
            StepCounter userB = new StepCounter();

            Scanner sc = new Scanner(System.in);
            System.out.print("UserA input your steps: ");
            int stepsUserA = sc.nextInt();
            System.out.print("UserB input your steps: ");
            int stepsUserB = sc.nextInt();

            userA.walk(stepsUserA);
            System.out.printf("User A walked %d steps.\n12", stepsUserA);

            userB.walk(stepsUserB);
            System.out.printf("User B walked %d steps.", stepsUserB);

            System.out.println("--- Results ---");

            System.out.println("User A Individual Total: " + userA.getIndividualSteps());

            System.out.println("Shared Global Total: " + StepCounter.totalStepsAllUsers);

            System.out.println("---------------");

            System.out.println("User B Individual Total: " + userB.getIndividualSteps());
            System.out.println("Shared Global Total: " + StepCounter.totalStepsAllUsers);
        }
    }
