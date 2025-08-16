package com.nkwa.graph;

import java.util.*;

public class AccountGraph {
    private Map<String, Set<String>> adj = new HashMap<>();
    public void addEdge(String from, String to){
        adj.computeIfAbsent(from, k -> new HashSet<>()).add(to);
        adj.computeIfAbsent(to, k -> new HashSet<>()).add(from); // undirected relation
    }
    public Set<String> neighbors(String node){
        return adj.getOrDefault(node, Collections.emptySet());
    }
    public boolean related(String a, String b){
        // BFS to check connectivity
        if (a.equals(b)) return true;
        Set<String> visited = new HashSet<>();
        Deque<String> q = new ArrayDeque<>();
        q.add(a); visited.add(a);
        while(!q.isEmpty()){
            String cur = q.poll();
            for(String nb: neighbors(cur)){
                if (nb.equals(b)) return true;
                if (!visited.contains(nb)){ visited.add(nb); q.add(nb); }
            }
        }
        return false;
    }
    public Map<String, Set<String>> getAdj(){ return adj; }
}
