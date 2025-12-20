import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class InputGenerator {

    public static void main(String[] args) {
        Random rand = new Random();

        int healthyCount = rand.nextInt(201) + 200;
        int highRiskCount = rand.nextInt(100) + 100;
        int infectedCount = rand.nextInt(50) + 50;

        // List of vitals
        List<String> vitals = new ArrayList<>();

        // Healthy
        for (int i = 0; i < healthyCount; i++) {
            int bp = rand.nextInt(41) + 80;
            int hr = rand.nextInt(41) + 60;
            int sl = rand.nextInt(30) + 70;
            vitals.add(bp + "-" + hr + "-" + sl);
        }

        // High Risk
        for (int i = 0; i < highRiskCount; i++) {
            int bp = rand.nextInt(10) + 121;
            int hr = rand.nextInt(20) + 101;
            int sl = rand.nextInt(11) + 100;
            vitals.add(bp + "-" + hr + "-" + sl);
        }

        // Infected
        for (int i = 0; i < infectedCount; i++) {
            int bp = rand.nextInt(20) + 131;
            int hr = rand.nextInt(20) + 121;
            int sl = rand.nextInt(10) + 111;
            vitals.add(bp + "-" + hr + "-" + sl);
        }


        Collections.shuffle(vitals);

        for (String line : vitals) {
            System.out.println(line);
        }
    }
}