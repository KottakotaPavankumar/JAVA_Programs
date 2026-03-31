// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package DCCN;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;

public class CongestionControl {
   public CongestionControl() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Total packets to send: ");
      int var2 = var1.nextInt();
      System.out.print("Simulate losses manually? (y/n): ");
      char var3 = var1.next().toLowerCase().charAt(0);
      HashSet var4 = new HashSet();
      double var5 = 0.0;
      int var9;
      int var10;
      int var18;
      if (var3 == 'y') {
         var1.nextLine();
         System.out.print("Enter lost packet numbers (0-based) separated by commas: ");
         String var7 = var1.nextLine().trim();
         if (!var7.isEmpty()) {
            String[] var8 = var7.split(",");
            var9 = var8.length;

            for(var10 = 0; var10 < var9; ++var10) {
               String var11 = var8[var10];
               var4.add(Integer.parseInt(var11.trim()));
            }
         }
      } else {
         System.out.print("Enter loss probability (0.0-1.0): ");
         var5 = var1.nextDouble();
         Random var16 = new Random();

         for(var18 = 0; var18 < var2; ++var18) {
            if (var16.nextDouble() < var5) {
               var4.add(var18);
            }
         }

         System.out.println("Simulated loss packets: " + String.valueOf(var4));
      }

      int var17 = 1;
      var18 = 8;
      var9 = 0;
      var10 = 0;
      HashMap var19 = new HashMap();
      boolean var12 = false;
      int var13 = -1;
      System.out.println("\n--- Simulation start ---");

      while(var13 < var2 - 1) {
         ++var10;
         int var14 = Math.min(var2, var9 + var17);
         System.out.println("\nRTT " + var10 + ": cwnd=" + var17 + " ssthresh=" + var18 + " sending packets " + var9 + " to " + (var14 - 1));

         int var15;
         for(var15 = var9; var15 < var14; ++var15) {
            System.out.println(" Sent pkt " + var15);
            var19.put(var15, var10);
         }

         for(var15 = var9; var15 < var14; ++var15) {
            if (var4.contains(var15)) {
               System.out.println("  ==> pkt " + var15 + " LOST (no ACK)");
               var18 = Math.max(1, var17 / 2);
               var17 = 1;
               System.out.println("  TIMEOUT: ssthresh=" + var18 + ", cwnd reset to 1");
               var9 = var15;
               var4.remove(var15);
               var12 = false;
               var13 = var15 - 1;
               break;
            }

            var13 = var15;
            System.out.println("  ACK " + var15 + " received");
         }

         if (var13 >= var2 - 1) {
            break;
         }

         if (var9 < var13 + 1) {
            var9 = var13 + 1;
         }

         if (var17 < var18) {
            var17 = Math.min(var2 - var9, var17 * 2);
            if (var17 < 1) {
               var17 = 1;
            }

            System.out.println(" After RTT: slow start -> new cwnd=" + var17);
         } else {
            ++var17;
            System.out.println(" After RTT: congestion-avoidance -> new cwnd=" + var17);
         }
      }

      System.out.println("\nAll packets acknowledged. Total RTTs: " + var10);
      var1.close();
   }
}
