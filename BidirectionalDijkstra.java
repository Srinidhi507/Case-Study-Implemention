import java.util.*;

class Edge {

    int to, weight;

    Edge(int t, int w) {
        to = t;
        weight = w;
    }
}

public class BidirectionalDijkstra {

    static void addEdge(
            List<List<Edge>> adj,
            List<List<Edge>> revAdj,
            int u,
            int v,
            int w) {

        adj.get(u).add(
                new Edge(v, w));

        revAdj.get(v).add(
                new Edge(u, w));
    }

    static int bidiDijkstra(
            int n,
            List<List<Edge>> adj,
            List<List<Edge>> revAdj,
            int source,
            int target) {

        int[] forwardDist =
                new int[n];

        int[] backwardDist =
                new int[n];

        Arrays.fill(
                forwardDist,
                Integer.MAX_VALUE);

        Arrays.fill(
                backwardDist,
                Integer.MAX_VALUE);

        forwardDist[source] = 0;
        backwardDist[target] = 0;

        PriorityQueue<int[]> fwdPQ =
                new PriorityQueue<>(
                        (a, b) ->
                                Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> bwdPQ =
                new PriorityQueue<>(
                        (a, b) ->
                                Integer.compare(a[0], b[0]));

        fwdPQ.offer(
                new int[]{0, source});

        bwdPQ.offer(
                new int[]{0, target});

        Set<Integer> settledFwd =
                new HashSet<>();

        Set<Integer> settledBwd =
                new HashSet<>();

        int mu =
                Integer.MAX_VALUE;

        while (!fwdPQ.isEmpty()
                && !bwdPQ.isEmpty()) {

            if (!fwdPQ.isEmpty()) {

                int[] cur =
                        fwdPQ.poll();

                int d = cur[0];
                int u = cur[1];

                if (settledFwd.contains(u))
                    continue;

                settledFwd.add(u);

                if (settledBwd.contains(u))
                    mu = Math.min(mu,
                            forwardDist[u]
                                    + backwardDist[u]);

                for (Edge e :
                        adj.get(u)) {

                    int nd =
                            d + e.weight;

                    if (nd
                            < forwardDist[e.to]) {

                        forwardDist[e.to] = nd;

                        fwdPQ.offer(
                                new int[]{
                                        nd,
                                        e.to
                                });
                    }
                }
            }

            if (!bwdPQ.isEmpty()) {

                int[] cur =
                        bwdPQ.poll();

                int d = cur[0];
                int u = cur[1];

                if (settledBwd.contains(u))
                    continue;

                settledBwd.add(u);

                if (settledFwd.contains(u))
                    mu = Math.min(mu,
                            forwardDist[u]
                                    + backwardDist[u]);

                for (Edge e :
                        revAdj.get(u)) {

                    int nd =
                            d + e.weight;

                    if (nd
                            < backwardDist[e.to]) {

                        backwardDist[e.to] = nd;

                        bwdPQ.offer(
                                new int[]{
                                        nd,
                                        e.to
                                });
                    }
                }
            }
        }

        return (mu
                == Integer.MAX_VALUE)
                ? -1
                : mu;
    }

    public static void main(
            String[] args) {

        int n = 8;

        List<List<Edge>> adj =
                new ArrayList<>();

        List<List<Edge>> revAdj =
                new ArrayList<>();

        for (int i = 0;
             i < n;
             i++) {

            adj.add(
                    new ArrayList<>());

            revAdj.add(
                    new ArrayList<>());
        }

        addEdge(adj, revAdj,
                0, 1, 8);

        addEdge(adj, revAdj,
                0, 2, 15);

        addEdge(adj, revAdj,
                0, 3, 12);

        addEdge(adj, revAdj,
                1, 4, 10);

        addEdge(adj, revAdj,
                1, 5, 13);

        addEdge(adj, revAdj,
                2, 4, 7);

        addEdge(adj, revAdj,
                4, 7, 14);

        addEdge(adj, revAdj,
                5, 7, 9);

        addEdge(adj, revAdj,
                3, 6, 16);

        addEdge(adj, revAdj,
                6, 7, 18);

        addEdge(adj, revAdj,
                5, 6, 5);

        System.out.println(
                "Shortest Distance = "
                        + bidiDijkstra(
                        n,
                        adj,
                        revAdj,
                        0,
                        7
                )
                        + " minutes");
    }
}