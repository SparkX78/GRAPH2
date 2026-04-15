import java.util.*;

public class CloneGraph {

    public static class Node {
        int val;
        List<Node> neighbours;

        public Node() {
            val = 0;
            neighbours = new ArrayList<>();
        }

        public Node(int val) {
            this.val = val;
            neighbours = new ArrayList<>();
        }
    }

    public static Node Clone(Node node) {
        if (node == null) return null;

        Map<Node, Node> map = new HashMap<>();
        Queue<Node> queue = new LinkedList<>();

        queue.add(node);
        map.put(node, new Node(node.val));

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            for (Node neighbour : curr.neighbours) {
                if (!map.containsKey(neighbour)) {
                    map.put(neighbour, new Node(neighbour.val));
                    queue.add(neighbour);
                }
                map.get(curr).neighbours.add(map.get(neighbour));
            }
        }
        return map.get(node);
    }

    public static void printGraph(Node node) {
        Set<Node> visited = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();

        queue.add(node);
        visited.add(node);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            System.out.print("Node " + curr.val + " -> ");

            for (Node neighbour : curr.neighbours) {
                System.out.print(neighbour.val + " ");
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    queue.add(neighbour);
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        // Step 1: Create nodes
        Node[] nodes = new Node[n + 1];
        for (int i = 1; i <= n; i++) {
            nodes[i] = new Node(i);
        }

        // Step 2: Input graph
        for (int i = 1; i <= n; i++) {
            int k = sc.nextInt(); // number of neighbours
            for (int j = 0; j < k; j++) {
                int x = sc.nextInt();
                nodes[i].neighbours.add(nodes[x]);
            }
        }

        // Step 3: Clone graph
        Node cloned = Clone(nodes[1]);

        // Step 4: Print original
        System.out.println("Original Graph:");
        printGraph(nodes[1]);

        // Step 5: Print cloned
        System.out.println("Cloned Graph:");
        printGraph(cloned);
    }
}