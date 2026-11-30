import java.util.*;

public class Task1_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), s = sc.nextInt();

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            adj.get(u).add(v);
        }

        boolean[] visited = new boolean[n];
        List<Integer> finishOrder = new ArrayList<>();

        // DFS с явным стеком
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{s, 0});
        visited[s] = true;

        while (!stack.isEmpty()) {
            int[] top = stack.peek();
            int u = top[0], idx = top[1];

            if (idx < adj.get(u).size()) {
                top[1]++;
                int v = adj.get(u).get(idx);
                if (!visited[v]) {
                    visited[v] = true;
                    stack.push(new int[]{v, 0});
                }
            } else {
                finishOrder.add(u);
                stack.pop();
            }
        }

        System.out.print("Достижимы: ");
        for (int i = 0; i < n; i++)
            if (visited[i]) System.out.print(i + " ");
        System.out.println();

        System.out.print("Порядок завершения: ");
        for (int v : finishOrder) System.out.print(v + " ");
        System.out.println();
    }
}