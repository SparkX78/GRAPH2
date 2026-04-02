import java.util.*;
public class DSA_135 {
    static class Pair{
        int node;
        int parent;
        Pair(int node, int parent){
            this.node = node;
            this.parent = parent;
        }
    }
    public static boolean isCycle(ArrayList<ArrayList<Integer>> adj, int V){
        boolean[] visited = new boolean[V];
        for(int i = 0; i < V; i++){
            if(!visited[i]){
                if (isCycleDFS(adj, i,  visited)){
                    return true;
                }
            }
        }
        return false;
    }
    private static boolean isCycleDFS(ArrayList<ArrayList<Integer>> adj, int start, boolean[] visited){
        visited[start] = true;
        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(start, -1));
        while(!queue.isEmpty()){
            Pair current = queue.poll();
            int node = current.node;
            int parent = current.parent;
            for(int neighbour : adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    queue.add(new Pair(neighbour, node));
                    
                }
                else if(neighbour != parent){
                    return true;
                }
                
            }
        }
        return false;

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the vertices");
        int V = sc.nextInt();

        System.out.println("Enter the no of edges");
        int E = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        boolean[] visited = new boolean[10];
        for(int i = 0; i < V ; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < E; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        System.out.println(isCycle(adj, V));
    }

}
