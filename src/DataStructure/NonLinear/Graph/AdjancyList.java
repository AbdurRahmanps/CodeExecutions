package DataStructure.NonLinear.Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class AdjancyList {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the no of Nodes and Edges: ");
        int m = in.nextInt(); // no of nodes
        int n = in.nextInt(); // no of edges
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        for (int i = 0; i <= m; i++) {
            list.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++) {
            int node1 = in.nextInt();
            int node2 = in.nextInt();
            list.get(node1).add(node2);
            //for directed graph remove the below line
            list.get(node2).add(node1);
        }


        System.out.println("The edges of the graph is : ");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(i + " -> { ");
            for (int j = 0; j < list.get(i).size(); j++) {
                System.out.print(list.get(i).get(j) + ",");
            }
            System.out.print("},");
            System.out.println();
        }

        //BFS Traversal
        ArrayList < Integer > ans = AdjancyList.bfsOfGraph(6, list, 5);
        int size = ans.size();
        for(int i = 0;i<size;i++) {
            System.out.print(ans.get(i)+" ");
        }

        //DFS Traversal
        ArrayList<Integer> dfsArray = new ArrayList<>();
        boolean[] visited = new boolean[m+1];
        int startNodeDFS = 5;  // custom DFS start node
        dfs(startNodeDFS, list, visited, dfsArray);
        System.out.println(dfsArray);


    }

    public static ArrayList<Integer> bfsOfGraph(int V,
                                                ArrayList<ArrayList<Integer>> adj , int K) {

        ArrayList<Integer> bfs = new ArrayList <>();
        boolean vis[] = new boolean[V];
        Queue< Integer > q = new LinkedList< >();

        q.add(K);
        vis[K] = true;

        while (!q.isEmpty()) {
            int node = q.poll();
            bfs.add(node);

            // Get all adjacent vertices of the dequeued vertex s
            // If a adjacent has not been visited, then mark it
            // visited and enqueue it
            for (int it: adj.get(node)) {
                if (vis[it] == false) {
                    vis[it] = true;
                    q.add(it);
                }
            }
        }

        return bfs;
    }


    public static void dfs(int v, ArrayList<ArrayList<Integer>>adj,
                    boolean[] visited,
                    ArrayList<Integer> result) {

        // Mark current node as visited
        visited[v] = true;

        // Store node in result
        result.add(v);

        // Traverse all neighbours
        for (int u : adj.get(v)) {
            if (!visited[u]) {
                dfs(u, adj, visited, result);
            }
        }
    }

}

/*
The edges of the graph is :
0 -> { },
1 -> { 2,3,},
2 -> { 1,4,},
3 -> { 1,4,5,},
4 -> { 2,3,5,},
5 -> { 3,4,},

 */