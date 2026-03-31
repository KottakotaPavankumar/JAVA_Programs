package DCCN;

import java.util.*;

public class LinkState {
    static final int INF = 99999;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        int[][] cost = new int[n][n];
        System.out.println("Enter cost matrix row by row (use " + INF + " for no direct link):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) cost[i][j] = sc.nextInt();
        }

        System.out.println("\nRunning Link-State (Dijkstra) for every node...\n");
        for (int src = 0; src < n; src++) {
            Result r = dijkstra(cost, src);
            printRoutingTable(src, r.dist, r.prev);
        }
        sc.close();
    }

    // Dijkstra: returns distances and predecessor array
    static Result dijkstra(int[][] cost, int src) {
        int n = cost.length;
        int[] dist = new int[n];
        boolean[] vis = new boolean[n];
        int[] prev = new int[n];

        Arrays.fill(dist, INF);
        Arrays.fill(prev, -1);
        dist[src] = 0;

        for (int k = 0; k < n; k++) {
            int u = -1;
            int best = INF;
            for (int i = 0; i < n; i++) if (!vis[i] && dist[i] < best) { best = dist[i]; u = i; }
            if (u == -1) break;
            vis[u] = true;

            for (int v = 0; v < n; v++) {
                if (cost[u][v] >= INF) continue;
                if (dist[u] + cost[u][v] < dist[v]) {
                    dist[v] = dist[u] + cost[u][v];
                    prev[v] = u;
                }
            }
        }
        return new Result(dist, prev);
    }

    // Compute next-hop from src to dest using prev[] (returns - if unreachable)
    static int nextHop(int src, int dest, int[] prev) {
        if (src == dest) return src;
        if (prev[dest] == -1) return -1;
        int cur = dest;
        int before = prev[cur];
        while (before != -1 && before != src) {
            cur = before;
            before = prev[cur];
        }
        return (before == -1) ? -1 : cur; // cur is the node directly reachable from src on path
    }

    static void printRoutingTable(int src, int[] dist, int[] prev) {
        System.out.println("Routing table for Node " + src + ":");
        System.out.println("Dest\tNextHop\tCost");
        for (int d = 0; d < dist.length; d++) {
            String costStr = (dist[d] >= INF) ? "INF" : String.valueOf(dist[d]);
            int nh = nextHop(src, d, prev);
            String nhStr = (nh == -1) ? "-" : String.valueOf(nh);
            System.out.println(d + "\t" + nhStr + "\t" + costStr);
        }
        System.out.println();
    }

    // Simple container
    static class Result {
        int[] dist, prev;
        Result(int[] d, int[] p) { dist = d; prev = p; }
    }
}
