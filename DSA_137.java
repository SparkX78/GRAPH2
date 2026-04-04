import java.util.*;
public class DSA_137 {
    public static List<Integer> BFStopological(ArrayList<ArrayList<Integer>> adj, int V){
        Queue<Integer> queue = new LinkedList<>();

        int[] indegree = new int[V];
        for(int i = 0; i < V; i++){
            indegree[i] = 0;
        }
        for(int u = 0; u < V; u++){
            for(int neighbour : adj.get(u)){
                indegree[neighbour]++;
            }
        }
        for(int i = 0; i < V; i++){
            if(indegree[i] == 0){
                queue.add(i);
            }
        }
        List<Integer> result = new ArrayList<>();
        while(!queue.isEmpty()){
            int node = queue.poll();
            result.add(node);
            for(int neighbour : adj.get(node)){
                indegree[neighbour]--;
                if(indegree[neighbour] == 0){
                    queue.add(neighbour);
                }
            }
            

        }
        return result;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int V = sc.nextInt();
        int E = sc.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < V ; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < E; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
        }
        System.out.println(BFStopological(adj, V));
    }
}
