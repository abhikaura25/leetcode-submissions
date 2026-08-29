class Solution {
    
    record Pair(Integer node, Integer parent) {};
    
    public boolean isCycle(int V, int[][] edges) {
        
        // Edge case if Only 1 vertex in graph
        if (edges.length == 0) {
            return false;
        }
        
        // Build Adj List
        Map<Integer, List<Integer>> adjList = new HashMap<Integer,List<Integer>>();
        
        for (int[] edge : edges) {
            
            int src = edge[0];
            int dest = edge[1];
            
            adjList.computeIfAbsent(src, k -> new ArrayList<Integer>()).add(dest);
            adjList.computeIfAbsent(dest, k -> new ArrayList<Integer>()).add(src);
        }
        
        Set<Integer> visited = new HashSet<Integer>();
        
        for (int i = 0; i < V ; i++) {
            if (!visited.contains(i)) {
                
                if (dfs(new Pair(i, -1), visited, adjList)) {
                    return true;
                }
            }
        }
        
        return false;
        
    }
    
    public boolean dfs (Pair pair , Set<Integer> visited, Map<Integer, List<Integer>> adjList) {
        
        int node = pair.node();
        int parent = pair.parent();
        
        visited.add(node);
        
        List<Integer> neighbours = adjList.getOrDefault(node, Collections.emptyList());
        
        for (Integer neighbour : neighbours) {
            
            if (!visited.contains(neighbour)) {
                
                if (dfs(new Pair(neighbour, node), visited, adjList)) {
                    return true;
                }
            } else if (neighbour != parent) {
                return true;
            }
        }
        
        return false;
    }
}





