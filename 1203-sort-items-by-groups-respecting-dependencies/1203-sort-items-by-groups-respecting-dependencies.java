class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++)
            if (group[i] == -1) group[i] = m++;

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) itemGraph[i] = new ArrayList<>();
        for (int i = 0; i < m; i++) groupGraph[i] = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph[prev].add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> items = topo(itemGraph, itemIndegree);
        List<Integer> groups = topo(groupGraph, groupIndegree);

        if (items.size() != n || groups.size() != m)
            return new int[0];

        List<Integer>[] buckets = new ArrayList[m];

        for (int i = 0; i < m; i++) buckets[i] = new ArrayList<>();

        for (int x : items) buckets[group[x]].add(x);

        int[] ans = new int[n];
        int k = 0;

        for (int g : groups)
            for (int x : buckets[g])
                ans[k++] = x;

        return ans;
    }

    private List<Integer> topo(List<Integer>[] graph, int[] indegree) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++)
            if (indegree[i] == 0) q.offer(i);

        while (!q.isEmpty()) {
            int u = q.poll();
            ans.add(u);

            for (int v : graph[u])
                if (--indegree[v] == 0) q.offer(v);
        }

        return ans;
    }
}