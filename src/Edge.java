public class Edge {
    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    int src;
    int dest;
    int weight;
    public int getDest() {
        return dest;
    }

    public void setDest(int dest) {
        this.dest = dest;
    }

    public int getSrc() {
        return src;
    }

    public void setSrc(int src) {
        this.src = src;
    }
    public int getWeight() {
        return dest;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }


}
