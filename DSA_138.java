import java.util.*;
public class DSA_138 {
    public static boolean DetectCycleBFS(int V, ArrayList<ArrayList<Integer>> adj){
        Queue<Integer> queue = new LinkedList<>();
        int[] inDegree = new int[V];
        int count = 0;
        for(int i = 0; i < V; i++){
            for(int neighbour : adj.get(i)){
                inDegree[neighbour]++;
            }
            
        }
        for(int u = 0; u < V; u++){
            if(inDegree[u] == 0){
                queue.add(u);
                count++;
            }
        }
        while(!queue.isEmpty()){
            int node = queue.poll();
            for(int neighbour : adj.get(node)){
                inDegree[neighbour]--;
                if(inDegree[neighbour] == 0){
                    count++;
                    
                    queue.add(neighbour);
                }
            }
        }
        if(count == V){
            return false;
        }
        return true;
            
        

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
        System.out.println(DetectCycleBFS(V, adj));
    }
}
