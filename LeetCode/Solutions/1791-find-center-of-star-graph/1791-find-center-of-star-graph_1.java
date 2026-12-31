class Solution {
    public int findCenter(int[][] edges) {
        /*
        if there is n node then there will be n-1 node and then in the question we have to find the center of the star means the node which is connected to each of the node so in this way it has n-1 edge to connect with the n-1 node except center node 
        So the center node will have n-1 degree

        So in this approach we will store the degree of each node using hashmap and then travese back and will check for the n-1 degree 
        Then it's TC and SC will be O(n)
        */
        // int n = edges.length;
        // HashMap<Integer, Integer> deg = new HashMap<>();
        // for(int[] edge : edges) {
        //     int u = edge[0];
        //     int v = edge[1];
        //     deg.put(u, deg.getOrDefault(u, 0) + 1);
        //     deg.put(v, deg.getOrDefault(v, 0) + 1);
        // }
        // for(int node : deg.keySet()) {
        //     if(deg.get(node) == n) return node;
        // }
        // return -1;

        /* 
        In the 2nd approach we will simply check the two edges and in which we will check the common node and that common node will be the centre of the star graph
        */
        int a = edges[0][0];
        int b = edges[0][1];

        if(a == edges[1][0] || a == edges[1][1]) return a;
        return b;
    }
}