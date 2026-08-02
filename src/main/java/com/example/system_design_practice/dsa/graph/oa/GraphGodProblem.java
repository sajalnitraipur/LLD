package com.example.system_design_practice.dsa.graph.oa;

import java.util.*;

public class GraphGodProblem {

    static int rows , cols, moveCost;
    static int[][] grid;
    static int portalNode;
    static int[] dist;
    static PriorityQueue<Node> pq = new PriorityQueue<>((node1, node2) -> {
        return node1.distance - node2.distance;
    });

    static class Node  {
        int n, distance;
        public Node(int n, int distance){
            this.n = n;
            this.distance = distance;
        }

    }

    static class Edge {
        int node, weight;
        public Edge(int node, int weight){
            this.node = node;
            this.weight = weight;
        }
    }

    static List<List<Edge>> graph;

    static int getNode(int i, int j){
        return i*cols + j; // 0 based indexing
    }

    static void djikstra(){


        dist[0] = 0;
        pq.add(new Node(0, 0));

        while(!pq.isEmpty()){

            Node front = pq.poll();
            if(front.distance > dist[front.n]) {
                continue;
            }

            for(Edge neighbour : graph.get(front.n)){

                if(dist[front.n] != Integer.MAX_VALUE &&
                        dist[neighbour.node] > dist[front.n] + neighbour.weight) {

                    dist[neighbour.node] = dist[front.n] + neighbour.weight;
                    pq.add(new Node(neighbour.node, dist[neighbour.node]));

                }

            }
        }

    }

    static void buildNewGraph() {

        portalNode = rows * cols ; // 0 based
        dist = new int[portalNode+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        graph = new ArrayList<>();
        int dx[] = {0, 0, 1, -1};
        int dy[] = {1, -1, 0, 0};

        for(int i =0; i<portalNode+1; i++){
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i< rows; i++){
            for(int j =0; j<cols; j++){

                int newR, newCol;
                if (grid[i][j] == -1)
                    continue;
                int current = getNode(i, j);

                for(int k=0; k<4; k++) {
                    newR = i + dx[k];
                    newCol = j + dy[k];

                    if (newR < 0 || newR >= rows || newCol < 0 || newCol >= cols
                            || grid[newR][newCol] == -1) {

                        continue;
                    }


                    int childNode = getNode(newR, newCol);

                    graph.get(current).add(new Edge(childNode, moveCost));
                }

                if (grid[i][j] > 0) {

                    int activationCost = grid[i][j];

                    graph.get(current).add(new Edge(portalNode, activationCost));
                    graph.get(portalNode).add(new Edge(current, activationCost));
                }

            }
        }


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        rows = sc.nextInt();
        cols = sc.nextInt();
        moveCost = sc.nextInt();

        grid = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        if(grid[0][0] == -1 || grid[rows-1][cols-1] == -1){
            System.out.println(-1);

        }

        buildNewGraph();

        djikstra();


        if (dist[rows * cols -1] == Integer.MAX_VALUE) {
            System.out.println(-1);

        } else {
            System.out.println(dist[rows * cols -1]);
        }


    }
}
