import java.util.*;

public class GraphOperat {
    Scanner sc = new Scanner(System.in);

    public static class Pair implements Comparable<Pair>{
        Pair(int destNode, int weight){
            this.destNode = destNode;
            this.weight = weight;
        }
        public int getDestNode() {
            return destNode;
        }

        public void setDestNode(int destNode) {
            this.destNode = destNode;
        }

        int destNode;
        int weight;

        @Override
        public int compareTo(Pair p) {
            return this.weight - p.weight;
        }
    }
    @SuppressWarnings("unchecked")
    public  ArrayList<Edge>[] graphCraetion(int nodesNumber){
        ArrayList<Edge>[] graph = new ArrayList[nodesNumber];
        for(int i=0; i<nodesNumber; i++){
            graph[i] = new ArrayList<Edge>();
        }
        System.out.println("Graph is initialized with " + nodesNumber +" vertises");
        return graph;
    }

    public void enterEdgesOfGraph(ArrayList<Edge>[] graph){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<Edge>();
            System.out.println("Enter source of " + i +" ith position edge");
            int src = sc.nextInt();
            System.out.println("Enter destination of " + i +" ith position edge");
            int dest = sc.nextInt();
            System.out.println("Enter weight of " + i);
            int weight = sc.nextInt();

            Edge g = new Edge(src, dest, weight);

            graph[i].add(g);
        }
    }

    public void enterSpecificEdgeOfGraph(ArrayList<Edge>[] graph, int vertice){

            graph[vertice] = new ArrayList<Edge>();
            System.out.println("Enter source of " + vertice +" ith position edge");
            int src = sc.nextInt();
            System.out.println("Enter destination of " + vertice+" ith position edge");
            int dest = sc.nextInt();
            System.out.println("Enter weight of " + vertice);
            int weight = sc.nextInt();

            Edge g = new Edge(src, dest, weight);

            graph[vertice].add(g);

    }

    public void displayGraph(ArrayList<Edge>[] graph){
        for(int i=0; i<graph.length; i++){
            System.out.println("Node " +i+ "  edges :");
            for(Edge e : graph[i]){
                System.out.println("               src "+ e.src + " dest " + e.dest + " weight "+ e.weight);
            }
        }
    }

    public void  BFS(ArrayList<Edge>[] graph){
        int sizeOfArray = graph.length;
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] arrList = new boolean[graph.length];
        queue.add(0);
        while(!queue.isEmpty()){

                Integer index = queue.remove().intValue();
                if(true!=arrList[index]){
                    System.out.println(index);
                    arrList[index] = true;
                    for(Edge e : graph[index]){
                        if(arrList[e.dest]!=true){
                            queue.add(e.dest);
                        }
                    }
                }
        }
    }

    public void DFS(ArrayList<Edge>[] graph, int index, boolean visited[]){
        ArrayList<Edge> edges = graph[index];
        if(visited[index] != true){
            System.out.print("  " +index+ "  " );
            visited[index] = true;
            for(Edge e : edges){
                DFS(graph, e.dest, visited);
            }
        }
    }

    public void detectCycleInGraph(ArrayList<Edge>[] graph, int index, boolean visited[], int parentNode){

        visited[index] = true;
        for(Edge e : graph[index]){
            if(visited[e.dest] == true && e.dest!=parentNode )
                {
                    System.out.println("Cycle present between " + parentNode+" and " + index +" index");
                    break;
            }
            else{
                detectCycleInGraph(graph, e.dest, visited, index);
            }
        }
    }

    public void printAllPathsIngraph(ArrayList<Edge>[] graph, int current, boolean visited[], int target, String path){
        if(current==target){
            System.out.println(path + current);
            return;
        }
        for(Edge e : graph[current]){
            if(!visited[e.dest]){
                visited[e.dest] = true;
                printAllPathsIngraph(graph, e.dest, visited, target, path + current);
                visited[e.dest] = false;
            }
        }
    }

    public void printMinimumWeightUsingDijkstra(int src, ArrayList<Edge>[] graph, int edgesNumber){
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int[] minimumWeights = new int[edgesNumber+1];
        boolean[] visited = new boolean[edgesNumber+1];
        for (int i=0; i<edgesNumber; i++){
            minimumWeights[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }

        pq.add(new Pair(src,0));
        minimumWeights[src] = 0;

        while(!pq.isEmpty()){
            Pair current = pq.remove();
            if(!visited[current.destNode]){
                visited[current.destNode] = true;
                for(Edge e : graph[current.destNode]){
                    int sr = e.src;
                    int dst = e.dest;
                    int wt = e.weight;
                    if(minimumWeights[dst] > minimumWeights[sr] + wt){
                        minimumWeights[dst] = minimumWeights[sr] + wt;
                        pq.add(new Pair(dst,wt));
                    }
                }
            }
        }
        for(int i=0;i<minimumWeights.length;i++){
            System.out.println(minimumWeights[i]);
        }

    }



    public static void main(String[] args){
       GraphOperat gp = new GraphOperat();

        Scanner sc = new Scanner(System.in);
        ArrayList<Edge>[] e = null;

        int choice = 0;
        while(choice!=10) {
            System.out.println("1.Create graph, 2.Enter specific edge, 3.Display graph, 4.Display in BFS formate, 5.Get prediclared graph, 6. Display in DFS formate , 7. Detect cycle , 8.all paths , 9.Dijkstra , 10.Exit");
            choice = sc.nextInt();
            switch (choice) {
                case 1: {
                    System.out.println("Enter the number of nodes you want");
                    int numberOfNodes = sc.nextInt();
                    e = gp.graphCraetion(numberOfNodes);
                    gp.enterEdgesOfGraph(e);
                    break;
                }
                case 2:{
                    gp.enterSpecificEdgeOfGraph(e, e.length);
                    break;
                }
                case 3:{

                    gp.displayGraph(e);
                    break;
                }
                case 4:{
                    gp.BFS(e);
                    break;
                }
                case 5:{
                    e = new ArrayList[7];
                    for(int i=0;i<e.length;i++){
                        e[i] = new ArrayList<Edge>();
                    }
                    e[0].add(new Edge(0,1,2));
                    e[0].add(new Edge(0,2,4));
                    e[1].add(new Edge(1,3,7));
                    e[1].add(new Edge(1,2,1));
                    e[2].add(new Edge(2,4,3));
                    e[3].add(new Edge(3,5,1));
                    e[4].add(new Edge(4,5,5));
                    e[4].add(new Edge(4,3,2));
                    gp.displayGraph(e);
                    break;
                }
                case 6:{
                    boolean visited[] = new boolean[e.length];
                    gp.DFS(e, 0, visited);
                    break;
                }
                case 7:{
                    boolean visited[] = new boolean[e.length];
                    gp.detectCycleInGraph(e,0,visited,0);
                    break;
                }

                case 8:{
                    boolean visited[] = new boolean[e.length];
                    gp.printAllPathsIngraph(e, 0, visited, 5, "");
                    break;
                }
                case 9:{
                    gp.printMinimumWeightUsingDijkstra(0, e, 6);
                    break;
                }
            }
        }



    }
}
