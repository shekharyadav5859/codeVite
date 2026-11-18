import java.util.*;

public class CodeVite {
    static class Node implements Comparable<Node> {
        int r, c, cost;
        Node(int r, int c, int cost) {
            this.r = r;
            this.c = c;
            this.cost = cost;
        }
        public int compareTo(Node other) {
            return Integer.compare(this.cost, other.cost);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] grid = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int startR = sc.nextInt() - 1;
        int startC = sc.nextInt() - 1;
        int destR = sc.nextInt() - 1;
        int destC = sc.nextInt() - 1;

        int k = sc.nextInt();
        boolean[][] blocked = new boolean[n][m];
        for (int i = 0; i < k; i++) {
            int br = sc.nextInt() - 1;
            int bc = sc.nextInt() - 1;
            blocked[br][bc] = true;
        }

        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

        int[][] dist = new int[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(startR, startC, 0));
        dist[startR][startC] = 0;

        while (!pq.isEmpty()) {
            Node curr = pq.poll();

            if (curr.r == destR && curr.c == destC) {
                System.out.println(curr.cost);
                return;
            }

            if (curr.cost > dist[curr.r][curr.c]) continue;

            int maxVal = Integer.MIN_VALUE;
            List<int[]> neighbors = new ArrayList<>();

            for (int i = 0; i < 8; i++) {
                int nr = curr.r + dr[i];
                int nc = curr.c + dc[i];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m && !blocked[nr][nc]) {
                    neighbors.add(new int[]{nr, nc});
                    if (grid[nr][nc] > maxVal) {
                        maxVal = grid[nr][nc];
                    }
                }
            }

            for (int[] nb : neighbors) {
                int nr = nb[0];
                int nc = nb[1];

                int addCost = 0;
                if (grid[nr][nc] < maxVal) {
                    addCost = maxVal - grid[nr][nc];
                }

                int newCost = curr.cost + addCost;
                if (newCost < dist[nr][nc]) {
                    dist[nr][nc] = newCost;
                    pq.add(new Node(nr, nc, newCost));
                }
            }
        }

        System.out.println(-1);
    }
}