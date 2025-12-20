import java.io.File;
import java.util.Scanner;

public class Checker {
    public static void main(String[] args) throws Exception {

        String healthy = "";
        String highRisk = "";
        String infected = "";

        //read healthy.txt
        Scanner sc = new Scanner(new File("healthy.txt"));
        while (sc.hasNextLine()) {
            healthy += sc.nextLine().trim() + "\n";
        }
        sc.close();

        //read highrisk.txt
        sc = new Scanner(new File("highrisk.txt"));
        while (sc.hasNextLine()) {
            highRisk += sc.nextLine().trim() + "\n";
        }
        sc.close();

        //read infected.txt
        sc = new Scanner(new File("infected.txt"));
        while (sc.hasNextLine()) {
            infected += sc.nextLine().trim() + "\n";
        }
        sc.close();

        //check files against the solution
        sc = new Scanner(new File("data.txt"));
        boolean correct = true;

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();

            if (!line.equals("")) {
                String[] p = line.split("-");

                int bp = Integer.parseInt(p[0]);
                int hr = Integer.parseInt(p[1]);
                int sl = Integer.parseInt(p[2]);

                if (bp >= 80 && bp <= 120 && hr >= 60 && hr <= 100 && sl >= 70 && sl <= 99) {
                    if (!healthy.contains(line)) {
                        correct = false;
                    }

                } else if (bp >= 121 && bp <= 130 && hr >= 101 && hr <= 120 && sl >= 100 && sl <= 110) {
                    if (!highRisk.contains(line)) {
                        correct = false;
                    }

                } else if (bp >= 131 && bp <= 150 && hr >= 121 && hr <= 140 && sl >= 111 && sl <= 120) {
                    if (!infected.contains(line)) {
                        correct = false;
                    }
                }
            }
        }

        sc.close();
        
        //print result
        if (correct) {
            System.out.println("ALL FILES ARE CORRECT");
        }
        else {
            System.out.println("ERROR: CHECK YOUR CODE AGAIN");
        }
    }
}
