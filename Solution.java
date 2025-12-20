import java.io.File;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(new File("data.txt"));

        String healthy = "";
        String highRisk = "";
        String infected = "";

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.equals("")) {
            String[] parts = line.split("-");

            int bp = Integer.parseInt(parts[0]);
            int hr = Integer.parseInt(parts[1]);
            int sl = Integer.parseInt(parts[2]);

            //check if the elf is healthy
            if (bp >= 80 && bp <= 120 && hr >= 60 && hr <= 100 &&  sl >= 70 && sl <= 99) {
                healthy += line + "\n";
            } 
            //check if the elf is high risk
            else if (bp >= 121 && bp <= 130 && hr >= 101 && hr <= 120 &&sl >= 100 && sl <= 110) {
                highRisk += line + "\n";
            } 
            //check if the elf is infected
            else if (bp >= 131 && bp <= 150 && hr >= 121 && hr <= 140 && sl >= 111 && sl <= 120) {
                infected += line + "\n";
            }
        }
    }
        sc.close();

        //print results
        System.out.println("------------------Healthy Elves------------------");
        System.out.println(healthy);
        System.out.println("------------------High-Risk Elves------------------");
        System.out.println(highRisk);
        System.out.println("------------------Infected Elves------------------");
        System.out.println(infected);
}
}