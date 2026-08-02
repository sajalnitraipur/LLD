package com.example.system_design_practice.dsa.graph.oa;

import java.util.*;

public class PhonePeOa {

    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static class Node implements Comparable<Node> {
        int id;
        long distance;

        Node(int id, long distance) {
            this.id = id;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Long.compare(this.distance, other.distance);
        }
    }

    static int rows, cols, moveCost;
    static int[][] grid;

    static List<Edge>[] graph;

    static int portalNode;
    static long[] distance;

    static final int[] dx = {-1, 1, 0, 0};
    static final int[] dy = {0, 0, -1, 1};

    static int getNodeId(int row, int col) {
        return row * cols + col + 1;
    }

    static void buildGraph() {

        portalNode = rows * cols + 1;

        graph = new ArrayList[portalNode + 1];

        for (int i = 0; i <= portalNode; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < cols; col++) {

                if (grid[row][col] == -1)
                    continue;

                int current = getNodeId(row, col);

                // Connect adjacent cells
                for (int k = 0; k < 4; k++) {

                    int newRow = row + dx[k];
                    int newCol = col + dy[k];

                    if (newRow < 0 || newRow >= rows ||
                            newCol < 0 || newCol >= cols)
                        continue;

                    if (grid[newRow][newCol] == -1)
                        continue;

                    int neighbour = getNodeId(newRow, newCol);

                    graph[current].add(new Edge(neighbour, moveCost));
                }

                // Connect cave to virtual portal node
                if (grid[row][col] > 0) {

                    int activationCost = grid[row][col];

                    graph[current].add(new Edge(portalNode, activationCost));
                    graph[portalNode].add(new Edge(current, activationCost));
                }
            }
        }
    }

    static void dijkstra(int source) {

        distance = new long[portalNode + 1];
        Arrays.fill(distance, Long.MAX_VALUE);

        PriorityQueue<Node> pq = new PriorityQueue<>();

        distance[source] = 0;
        pq.offer(new Node(source, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            if (current.distance > distance[current.id])
                continue;

            for (Edge edge : graph[current.id]) {

                if (distance[current.id] + edge.weight < distance[edge.to]) {

                    distance[edge.to] = distance[current.id] + edge.weight;

                    pq.offer(new Node(edge.to, distance[edge.to]));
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

        if (grid[0][0] == -1 || grid[rows - 1][cols - 1] == -1) {
            System.out.println(-1);
            return;
        }

        buildGraph();

        int source = getNodeId(0, 0);
        int destination = getNodeId(rows - 1, cols - 1);

        dijkstra(source);

        if (distance[destination] == Long.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(distance[destination]);
        }
    }
}