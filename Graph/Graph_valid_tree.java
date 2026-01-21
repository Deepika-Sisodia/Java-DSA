import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Graph_valid_tree {
    public static boolean validTree(int n, int[][] edges){
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(i, new ArrayList<>());
        }

        for(int i=0; i<edges.length; i++){
            int v1 = edges[i][0];
            int v2 = edges[i][1];
            map.get(v1).add(v2);
            map.get(v2).add(v1);
        }

        Queue<Integer> q = new LinkedList<>();
        HashSet<Integer> visited = new HashSet<>();
        int c  = 0;

        for(int key : map.keySet()){
            if(visited.contains(key)){
                continue;
            }
            c++;
            q.add(key);

            while(!q.isEmpty()){
                // 1. remove
                int rv = q.poll();

                // 2. ignore if already visited
                if(visited.contains(rv)){
                    return false;
                }

                // 3. add visited
                visited.add(rv);


                // 5. add unvisited neighbour
                for(int nbrs: map.get(rv)){
                    if(!visited.contains(nbrs)){
                        q.add(nbrs);
                    }
                }
            }
        }

        return c==1;
    }

    public static void main(String[] args) {
        int n = 5;
        int[][] edges = {{0,1},{1,2},{2,3},{1,3},{1,4}};

        System.out.println(validTree(n,edges));
    }
}
