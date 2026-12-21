import java.util.*;

public class ShipmentPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fragile = sc.next();
        String perishable = sc.next();
        String express = sc.next();
        int distance = sc.nextInt();

        int score = 0;
        if (fragile.equalsIgnoreCase("Yes")) score += 40;
        if (perishable.equalsIgnoreCase("Yes")) score += 50;
        if (express.equalsIgnoreCase("Yes")) score += 30;
        if (distance > 200) score += 20;

        String tier = (score >= 80) ? "Tier-1 Urgent" : (score >= 40) ? "Tier-2 Fast" : "Tier-3 Standard";
        System.out.println("Score: " + score + " | " + tier);
    }
}