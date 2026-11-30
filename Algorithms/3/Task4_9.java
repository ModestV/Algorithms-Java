import java.util.*;

public class Task4_9 {
    static List<List<Integer>> adj;
    static int[] color; // 0=white, 1=gray, 2=black
    static int[] parent;
    static List<Integer> cycle;
    static List<Integer> topoOrder;

    static void dfs(int u) {
        color[u] = 1;
        for (int v : adj.get(u)) {
            if (color[v] == 1) {
                // нашли цикл — восстанавливаем цепочку
                cycle = new ArrayList<>();
                cycle.add(v);
                int cur = u;
                while (cur != v) {
                    cycle.add(cur);
                    cur = parent[cur];
                }
                cycle.add(v);
                Collections.reverse(cycle);
                return;
            } else if (color[v] == 0) {
                parent[v] = u;
                dfs(v);
                if (cycle != null) return;
            }
        }
        color[u] = 2;
        topoOrder.add(u);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();

        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            adj.get(u).add(v);
        }

        color = new int[n];
        parent = new int[n];
        Arrays.fill(parent, -1);
        topoOrder = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (color[i] == 0) {
                dfs(i);
                if (cycle != null) break;
            }
        }

        if (cycle != null) {
            System.out.print("CYCLE ");
            for (int v : cycle) System.out.print(v + " ");
            System.out.println();
        } else {
            Collections.reverse(topoOrder);
            for (int v : topoOrder) System.out.print(v + " ");
            System.out.println();
        }
    }
}