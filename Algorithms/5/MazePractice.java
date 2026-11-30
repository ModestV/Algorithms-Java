import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Random;

public class MazePractice {
    private static final int SIDE = 8;
    private static final int GOAL = SIDE * SIDE - 1;
    private static final int ACTIONS = 4;
    private static final double GAMMA = 0.95;
    private static final int EPISODES = 5000;
    private static final int STEP_LIMIT = 256;
    private static final int EVALUATIONS = 100;

    private record Result(int length, long work, int successes) {}

    public static void main(String[] args) {
        System.out.println("| Seed | Алгоритм | Длина пути | Шаги подготовки | Успехи при проверке |");
        System.out.println("|---:|---|---:|---:|---:|");
        for (int seed : new int[]{17, 42, 91, 123, 2026}) {
            int[][] maze = generateMaze(seed);
            print(seed, "BFS", bfs(maze));
            print(seed, "Value Iteration", valueIteration(maze));
            print(seed, "Q-learning", qLearning(maze, seed));
        }
    }

    private static int[][] generateMaze(int seed) {
        Random random = new Random(seed);
        while (true) {
            int[][] maze = sampleMaze(random);
            if (bfs(maze).length() >= 0) {
                return maze;
            }
        }
    }

    private static int[][] sampleMaze(Random random) {
        boolean[] walls = new boolean[GOAL + 1];
        for (int i = 1; i < GOAL; i++) {
            walls[i] = random.nextDouble() < 0.34;
        }

        int[][] next = new int[GOAL + 1][];
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        for (int state = 0; state <= GOAL; state++) {
            if (walls[state]) {
                continue;
            }
            next[state] = new int[ACTIONS];
            for (int action = 0; action < ACTIONS; action++) {
                int r = state / SIDE + dr[action];
                int c = state % SIDE + dc[action];
                boolean open = r >= 0 && r < SIDE && c >= 0 && c < SIDE
                        && !walls[r * SIDE + c];
                next[state][action] = open ? r * SIDE + c : state;
            }
        }
        return next;
    }

    private static Result bfs(int[][] maze) {
        // BFS от цели строит политику движения к ней. Ходы обратимы.
        int[] policy = new int[maze.length];
        Arrays.fill(policy, -1);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        policy[GOAL] = GOAL;
        queue.add(GOAL);
        int expanded = 0;

        while (!queue.isEmpty()) {
            int state = queue.remove();
            expanded++;
            for (int neighbor : maze[state]) {
                if (policy[neighbor] == -1) {
                    policy[neighbor] = state;
                    queue.add(neighbor);
                }
            }
        }
        return evaluate(policy, expanded);
    }

    private static Result valueIteration(int[][] maze) {
        double[] value = new double[maze.length];
        long updates = 0;

        while (true) {
            double[] nextValue = new double[maze.length];
            double change = 0;
            for (int state = 0; state < GOAL; state++) {
                if (maze[state] == null) {
                    continue;
                }
                double best = Double.NEGATIVE_INFINITY;
                for (int next : maze[state]) {
                    best = Math.max(best, reward(next) + GAMMA * value[next]);
                }
                nextValue[state] = best;
                change = Math.max(change, Math.abs(best - value[state]));
                updates++;
            }
            value = nextValue;
            if (change < 1e-8) {
                break;
            }
        }

        int[] policy = new int[maze.length];
        for (int state = 0; state < GOAL; state++) {
            if (maze[state] == null) {
                continue;
            }
            double best = Double.NEGATIVE_INFINITY;
            for (int next : maze[state]) {
                double score = reward(next) + GAMMA * value[next];
                if (score > best) {
                    best = score;
                    policy[state] = next;
                }
            }
        }
        return evaluate(policy, updates);
    }

    private static Result qLearning(int[][] maze, int seed) {
        double[][] q = new double[maze.length][ACTIONS];
        Random random = new Random(10_000L + seed);
        long updates = 0;

        for (int episode = 0; episode < EPISODES; episode++) {
            double epsilon = Math.max(0.05, 1.0 - episode / (0.8 * EPISODES));
            int state = 0;
            for (int step = 0; step < STEP_LIMIT && state != GOAL; step++) {
                int action = random.nextDouble() < epsilon
                        ? random.nextInt(ACTIONS) : bestAction(q[state]);
                int next = maze[state][action];
                double future = next == GOAL ? 0 : q[next][bestAction(q[next])];
                double target = reward(next) + GAMMA * future;
                q[state][action] += 0.2 * (target - q[state][action]);
                state = next;
                updates++;
            }
        }

        int[] policy = new int[maze.length];
        for (int state = 0; state < GOAL; state++) {
            if (maze[state] != null) {
                policy[state] = maze[state][bestAction(q[state])];
            }
        }
        return evaluate(policy, updates);
    }

    private static int bestAction(double[] scores) {
        int best = 0;
        for (int action = 1; action < ACTIONS; action++) {
            if (scores[action] > scores[best]) {
                best = action;
            }
        }
        return best;
    }

    private static int reward(int next) {
        return next == GOAL ? 10 : -1;
    }

    private static Result evaluate(int[] policy, long work) {
        int length = -1;
        int successes = 0;
        for (int episode = 0; episode < EVALUATIONS; episode++) {
            int state = 0;
            for (int step = 1; step <= STEP_LIMIT && state >= 0; step++) {
                state = policy[state];
                if (state == GOAL) {
                    length = step;
                    successes++;
                    break;
                }
            }
        }
        return new Result(length, work, successes);
    }

    private static void print(int seed, String algorithm, Result result) {
        String length = result.length() < 0 ? "—" : Integer.toString(result.length());
        System.out.printf("| %d | %s | %s | %d | %d/%d |%n",
                seed, algorithm, length, result.work(), result.successes(), EVALUATIONS);
    }
}
