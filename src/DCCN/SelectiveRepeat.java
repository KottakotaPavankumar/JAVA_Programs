package DCCN;

import java.util.*;

public class SelectiveRepeat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total frames: ");
        int total = sc.nextInt();

        System.out.print("Enter window size: ");
        int window = sc.nextInt();

        boolean[] ack = new boolean[total];

        while (true) {
            boolean allAcked = true;

            System.out.println("\nSending window:");
            for (int i = 0; i < total; i++) {
                if (!ack[i] && i < window) {
                    System.out.println("Sent Frame " + i);
                }
            }

            System.out.print("Enter lost frame (-1 if none): ");
            int lost = sc.nextInt();

            if (lost != -1) {
                System.out.println("Frame " + lost + " lost! Retransmitting only Frame " + lost);
                ack[lost] = true; // After retransmission assume success
            } else {
                for (int i = 0; i < window && i < total; i++) {
                    ack[i] = true;
                }
            }

            // Check completion
            for (boolean b : ack) {
                if (!b)
                    allAcked = false;
            }

            if (allAcked)
                break;
        }

        System.out.println("\nAll frames sent successfully (Selective Repeat).");
    }
}
