package DataStructure.NonLinear.Graph;
import java.util.Scanner;

public class AdjancyMatrix {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the no of edges and no of vertices: ");
        int m = in.nextInt(); // no of nodes
        int n = in.nextInt(); //no of edges

        int[][] adj =  new int[m+1][n+1];

        for(int i=1;i<=n;i++){
            int node1 = in.nextInt();
            int node2 = in.nextInt();
            adj[node1][node2]++;
            adj[node2][node1]++;
        }


        for(int i=0;i<=m;i++){
            for(int j=0;j<=n;j++){
                System.out.print(adj[i][j]+" ");
            }
            System.out.println();
        }
    }
}


/*
Input:

5 6
1 2
1 3
2 4
3 4
3 5
4 5




 */