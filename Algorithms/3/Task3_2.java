import java.io.BufferedInputStream;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Task3_2 {
    private record Road(int from, int to, BigInteger cost) {}

    public static void main(String[] args) {
        Scanner input = new Scanner(new BufferedInputStream(System.in));
        int n = input.nextInt();
        int m = input.nextInt();

        Road[] roads = new Road[m];
        for (int i = 0; i < m; i++) {
            roads[i] = new Road(input.nextInt(), input.nextInt(), input.nextBigInteger());
        }
        Arrays.sort(roads, Comparator.comparing(Road::cost));

        int[] parent = new int[n];
        int[] size = new int[n];
        Arrays.fill(size, 1);
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int components = n;
        BigInteger totalCost = BigInteger.ZERO;
        for (Road road : roads) {
            int a = find(parent, road.from());
            int b = find(parent, road.to());
            if (a == b) {
                continue;
            }
            if (size[a] < size[b]) {
                int temp = a;
                a = b;
                b = temp;
            }
            parent[b] = a;
            size[a] += size[b];
            totalCost = totalCost.add(road.cost());
            if (--components == 1) {
                break;
            }
        }

        if (components > 1) {
            System.out.println("IMPOSSIBLE");
        } else {
            System.out.println(totalCost);
        }
    }

    private static int find(int[] parent, int vertex) {
        while (vertex != parent[vertex]) {
            parent[vertex] = parent[parent[vertex]];
            vertex = parent[vertex];
        }
        return vertex;
    }
}