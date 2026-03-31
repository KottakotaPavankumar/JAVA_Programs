package DCCN;

import java.util.*;

public class GoBackN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total frames: ");
        int total = sc.nextInt();

        System.out.print("Enter window size: ");
        int window = sc.nextInt();

        int next = 0;   

        while (next < total) {
            System.out.println("\nSending window:");
            
           
            for (int i = next; i < next + window && i < total; i++) {
                System.out.println("Sent Frame " + i);
            }

            
            System.out.print("Enter lost frame number (-1 if none): ");
            int lost = sc.nextInt();

            if (lost != -1) {
                System.out.println("Frame " + lost + " lost! Retransmitting from Frame " + lost);
                next = lost;    
            } else {
                next += window; 
                System.out.println("All frames in window acknowledged.");
            }
        }

        System.out.println("\nAll frames sent successfully (Go-Back-N).");
    }
}
