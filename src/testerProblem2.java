import java.util.Scanner;

public class testerProblem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        temperatureAnalyze tempScan = new temperatureAnalyze("Tashkent", 20.0);
        double[] setOfTemps = new double[5];
        System.out.println("Enter 5 temperature readings:");
        for (int i = 0; i < setOfTemps.length; i++) {
            double input = sc.nextDouble();
            setOfTemps[i] = tempScan.setReading(input);
        }
        for (int i=0; i<=setOfTemps.length-1; i++) {
            System.out.println(tempScan.getLocation()+" "+setOfTemps[i]);
        }
    }
}