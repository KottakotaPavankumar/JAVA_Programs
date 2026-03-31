package DCCN;

import java.util.*;

public class DistanceVectrorJava {
    static final int INF = 99999;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Input: number of nodes and cost matrix ---
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        int[][] cost = new int[n][n];
        System.out.println("Enter cost matrix row by row (use " + INF + " for no direct link):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cost[i][j] = sc.nextInt();
            }
        }

        // init distance vectors = direct costs; nextHop initialized
        int[][] dist = new int[n][n];
        int[][] next = new int[n][n]; // next[i][j] = next hop from i to reach j

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = cost[i][j];
                if (cost[i][j] < INF && i != j) next[i][j] = j;
                else next[i][j] = -1;
            }
            dist[i][i] = 0;
            next[i][i] = i;
        }

        // print initial vectors
        System.out.println("\nInitial distance vectors:");
        printVectors(dist);

        // Bellman-Ford style iterative update (distance-vector)
        boolean changed = true;
        int iter = 0;
        while (changed) {
            changed = false;
            iter++;
            System.out.println("\nIteration " + iter + ":");
            for (int u = 0; u < n; u++) {
                for (int v = 0; v < n; v++) {
                    if (u == v) continue;
                    int best = dist[u][v];
                    int bestNext = next[u][v];
                    // try every neighbor w (where there is a direct link)
                    for (int w = 0; w < n; w++) {
                        if (cost[u][w] >= INF || w == u) continue;
                        int cand = safeAdd(cost[u][w], dist[w][v]);
                        if (cand < best) {
                            best = cand;
                            // next hop from u to v is next hop from u to w (which is w itself if direct)
                            bestNext = (next[u][w] != -1) ? next[u][w] : w;
                        }
                    }
                    if (best != dist[u][v]) {
                        dist[u][v] = best;
                        next[u][v] = bestNext;
                        changed = true;
                    }
                }
            }
            printVectors(dist);
            // Safety break (should converge quickly)
            if (iter > 50) break;
        }

        System.out.println("\nConverged in " + iter + " Iterations.");
        printRoutingTables(dist, next);

        sc.close();
    }

    static int safeAdd(int a, int b) {
        if (a >= INF || b >= INF) return INF;
        int s = a + b;
        return (s >= INF) ? INF : s;
    }

    static void printVectors(int[][] dist) {
        int n = dist.length;
        for (int i = 0; i < n; i++) {
            System.out.print("Node " + i + " : ");
            for (int j = 0; j < n; j++) {
                if (dist[i][j] >= INF) System.out.print("INF ");
                else System.out.print(dist[i][j] + "   ");
            }
            System.out.println();
        }
    }

    static void printRoutingTables(int[][] dist, int[][] next) {
        int n = dist.length;
        System.out.println("\nFinal routing tables (Dest | NextHop | Cost):");
        for (int i = 0; i < n; i++) {
            System.out.println("\nNode " + i + ":");
            System.out.println("Dest\tNextHop\tCost");
            for (int j = 0; j < n; j++) {
                String nh = (next[i][j] == -1) ? "-" : String.valueOf(next[i][j]);
                String c = (dist[i][j] >= INF) ? "INF" : String.valueOf(dist[i][j]);
                System.out.println(j + "\t" + nh + "\t" + c);
            }
        }
    }
}
