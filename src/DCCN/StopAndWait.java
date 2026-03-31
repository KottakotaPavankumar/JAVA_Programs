package DCCN;

import java.util.Scanner;

public class StopAndWait {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of frames to send: ");
        int totalFrames = sc.nextInt();

        int frame = 0; // Current frame number
        int seq; // Sequence number (0 or 1)

        while (frame < totalFrames) {
            seq = frame % 2; // Alternates between 0 and 1

            System.out.println("\nSender: Sending frame " + frame + " With sequence number " + seq);

            // Simulate receiver
            System.out.println("Receiver: Frame " + frame + " Received. Sending ACK " + seq);

            // Simulate error / ACK loss
            System.out.print("Simulate ACK loss? (0 = No, 1 = Yes): ");
            int simulateLoss = sc.nextInt();

            if (simulateLoss == 1) {
                System.out.println("** ACK " + seq + " Lost! Sender will timeout and resend frame " + frame);
                // Do NOT increment frame → same frame will be sent again
            } else {
                System.out.println("Sender: ACK " + seq + " Received. Moving to next frame.");
                frame++; // Send next frame
            }
        }

        System.out.println("\nAll " + totalFrames + " Frames sent successfully using Stop-and-Wait protocol.");
        sc.close();
    }
}