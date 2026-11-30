import java.io.BufferedInputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.StringJoiner;

public class Task2_2 {
    private record Flight(int to, BigInteger duration) {}
    private record State(int city, BigInteger time) {}

    public static void main(String[] args) {
        Scanner input = new Scanner(new BufferedInputStream(System.in));
        int n = input.nextInt();
        int m = input.nextInt();
        int start = input.nextInt();

        List<List<Flight>> graph = new ArrayList<>(n);
        for (int city = 0; city < n; city++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int from = input.nextInt();
            int to = input.nextInt();
            graph.get(from).add(new Flight(to, input.nextBigInteger()));
        }

        BigInteger[] distance = new BigInteger[n];
        distance[start] = BigInteger.ZERO;
        PriorityQueue<State> queue = new PriorityQueue<>(Comparator.comparing(State::time));
        queue.add(new State(start, BigInteger.ZERO));

        while (!queue.isEmpty()) {
            State current = queue.remove();
            if (!current.time().equals(distance[current.city()])) {
                continue;
            }

            for (Flight flight : graph.get(current.city())) {
                BigInteger newTime = current.time().add(flight.duration());
                if (distance[flight.to()] == null || newTime.compareTo(distance[flight.to()]) < 0) {
                    distance[flight.to()] = newTime;
                    queue.add(new State(flight.to(), newTime));
                }
            }
        }

        StringJoiner answer = new StringJoiner(" ");
        for (int city = 0; city < n; city++) {
            answer.add(distance[city] == null ? "INF" : distance[city].toString());
        }
        System.out.println(answer);
    }
}
