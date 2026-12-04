
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m + i;
            }
        }

        List<List<Integer>> beforeGroups = new ArrayList<>();

        for (int i = 0; i < m + n; i++) {
            beforeGroups.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j : beforeItems.get(i)) {
                if (group[j] != group[i]) {
                    beforeGroups.get(group[i]).add(group[j]);
                }
            }
        }

        List<Integer> items = topoSort(beforeItems);
        List<Integer> groups = topoSort(beforeGroups);

        if (items.isEmpty() || groups.isEmpty()) {
            return new int[0];
        }

        int[] rank = new int[m + n];

        for (int i = 0; i < groups.size(); i++) {
            rank[groups.get(i)] = i;
        }

        items.sort(Comparator.comparingInt(i -> rank[group[i]]));

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = items.get(i);
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> before) {

        int n = before.size();

        List<List<Integer>> after = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            after.add(new ArrayList<>());
        }

        int[] need = new int[n];

        List<Integer> ready = new ArrayList<>();

        for (int v = 0; v < n; v++) {

            need[v] = before.get(v).size();

            for (int u : before.get(v)) {
                after.get(u).add(v);
            }

            if (need[v] == 0) {
                ready.add(v);
            }
        }

        for (int k = 0; k < ready.size(); k++) {

            int u = ready.get(k);

            for (int v : after.get(u)) {

                need[v]--;

                if (need[v] == 0) {
                    ready.add(v);
                }
            }
        }

        if (ready.size() == n) {
            return ready;
        }

        return new ArrayList<>();
    }
}
