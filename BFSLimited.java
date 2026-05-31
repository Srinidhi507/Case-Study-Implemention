import java.util.*;

public class BFSLimited {

    static Set<String> bfsLimited(
            Map<String, List<String>> adj,
            String source,
            int maxDepth) {

        Set<String> visited =
                new HashSet<>();

        visited.add(source);

        Deque<Object[]> queue =
                new ArrayDeque<>();

        queue.offer(
                new Object[]{
                        source, 0
                });

        Set<String> reached =
                new HashSet<>();

        while (!queue.isEmpty()) {

            Object[] cur =
                    queue.poll();

            String u =
                    (String) cur[0];

            int depth =
                    (int) cur[1];

            // Add non-source users
            if (!u.equals(source))
                reached.add(u);

            // Stop expansion at depth limit
            if (depth == maxDepth)
                continue;

            // Explore neighbours
            for (String v :
                    adj.getOrDefault(
                            u,
                            Collections.emptyList())) {

                if (!visited.contains(v)) {

                    visited.add(v);

                    queue.offer(
                            new Object[]{
                                    v,
                                    depth + 1
                            });
                }
            }
        }

        return reached;
    }

    public static void main(String[] args) {

        Map<String,
                List<String>> graph =
                new HashMap<>();

        graph.put("A",
                Arrays.asList("B", "C"));

        graph.put("B",
                Arrays.asList("D", "E"));

        graph.put("C",
                Arrays.asList("E", "F"));

        graph.put("D",
                Arrays.asList("G"));

        graph.put("E",
                Arrays.asList("G", "H"));

        graph.put("F",
                Arrays.asList("H"));

        Set<String> result =
                bfsLimited(
                        graph,
                        "A",
                        2
                );

        System.out.println(result);
    }
}
