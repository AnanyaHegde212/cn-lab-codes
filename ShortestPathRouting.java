import java.util.*;

class Edge {
    int u, v, w;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }
}

public class ShortestPathRouting {
    static final int INF = 9999;

    static void bellmanFord(List<Edge> edges, int vertices, int source) {
        int[] dist = new int[vertices];
        int[] parent = new int[vertices];
        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);
        dist[source] = 0;

        for (int i = 0; i < vertices - 1; i++) {
            for (Edge edge : edges) {
                // Avoid relaxing an edge from an unreachable vertex.
                if (dist[edge.u] != INF && dist[edge.u] + edge.w < dist[edge.v]) {
                    dist[edge.v] = dist[edge.u] + edge.w;
                    parent[edge.v] = edge.u;
                }
            }
        }

        System.out.println("\nBellman-Ford shortest paths from " + source + ":");
        for (int i = 0; i < vertices; i++) {
            System.out.print("To " + i + " = " + dist[i] + " Path: ");
            printPath(i, parent);
            System.out.println();
        }
    }

    static void printPath(int vertex, int[] parent) {
        if (vertex == -1) {
            return;
        }
        printPath(parent[vertex], parent);
        System.out.print(vertex + " ");
    }

    static void pathVector(int[][] graph, int vertices) {
        int[][] dist = new int[vertices][vertices];
        int[][] next = new int[vertices][vertices];

        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                dist[i][j] = graph[i][j];
                next[i][j] = (graph[i][j] < INF && i != j) ? j : -1;
            }
        }

        // Relax like Distance Vector
        for (int k = 0; k < vertices - 1; k++) {
            for (int i = 0; i < vertices; i++) {
                for (int j = 0; j < vertices; j++) {
                    for (int m = 0; m < vertices; m++) {
                        if (dist[i][m] + dist[m][j] < dist[i][j]) {
                            dist[i][j] = dist[i][m] + dist[m][j];
                            next[i][j] = next[i][m];
                        }
                    }
                }
            }
        }

        System.out.println("\nPath Vector Routing Tables:");
        for (int i = 0; i < vertices; i++) {
            System.out.println("Router " + i + ":");
            for (int j = 0; j < vertices; j++) {
                if (i != j) {
                    System.out.println("To " + j + " via " + next[i][j] + " Cost=" + dist[i][j]);
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vertices and edges: ");
        int vertices = sc.nextInt();
        int edgeCount = sc.nextInt();

        List<Edge> edges = new ArrayList<>();
        int[][] graph = new int[vertices][vertices];
        for (int i = 0; i < vertices; i++) {
            Arrays.fill(graph[i], INF);
            graph[i][i] = 0;
        }

        System.out.println("Enter edges (u v w):");
        for (int i = 0; i < edgeCount; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            edges.add(new Edge(u, v, w));
            graph[u][v] = graph[v][u] = w;
        }

        System.out.print("Enter source for Bellman-Ford: ");
        int source = sc.nextInt();

        bellmanFord(edges, vertices, source);
        pathVector(graph, vertices);
        sc.close();
    }
}
