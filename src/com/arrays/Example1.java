package com.arrays;

import java.util.*;

public class Example1 {

    static Map<String, List<String>> graph = new HashMap<>();
    static Set<String> uniqueCycles = new HashSet<>();
    static String home;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {
            String a = sc.nextInt() + "," + sc.nextInt();
            String b = sc.nextInt() + "," + sc.nextInt();
            graph.putIfAbsent(a, new ArrayList<>());
            graph.putIfAbsent(b, new ArrayList<>());
            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        home = sc.nextInt() + "," + sc.nextInt();

        // ensure the house node exists
        graph.putIfAbsent(home, new ArrayList<>());

        // run DFS from the home
        dfs(home, new HashSet<>(), new ArrayList<>());

        System.out.println(uniqueCycles.size());
    }

    static void dfs(String curr, Set<String> visited, List<String> path) {
        visited.add(curr);
        path.add(curr);

        for (String next : graph.getOrDefault(curr, Collections.emptyList())) {
            if (next.equals(home) && path.size() > 2) {
                // found a cycle that starts and ends at home
                storeCycle(new ArrayList<>(path));
            } else if (!visited.contains(next)) {
                dfs(next, visited, path);
            }
        }

        visited.remove(curr);
        path.remove(path.size() - 1);
    }

    static void storeCycle(List<String> path) {
        // ensure it ends at home
        path.add(home);

        // build forward and reverse string
        String forward = String.join("->", path);
        List<String> reversed = new ArrayList<>(path);
        Collections.reverse(reversed);
        String backward = String.join("->", reversed);

        // canonical representation = lexicographically smaller of both
        String canonical = forward.compareTo(backward) < 0 ? forward : backward;

        uniqueCycles.add(canonical);
    }
}
