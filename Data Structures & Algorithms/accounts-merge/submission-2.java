class Solution {
    private Map<String, String> parent = new HashMap<>();

    private String find(String x) {
        if (!parent.get(x).equals(x))
            parent.put(x, find(parent.get(x)));   // path compression
        return parent.get(x);
    }

    private void union(String a, String b) {
        String ra = find(a), rb = find(b);
        if (!ra.equals(rb)) parent.put(ra, rb);
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, String> emailToName = new HashMap<>();

        // 1. Init + union all emails within the same account
        for (List<String> acc : accounts) {
            String name = acc.get(0);
            String first = acc.get(1);
            for (int k = 1; k < acc.size(); k++) {
                String email = acc.get(k);
                parent.putIfAbsent(email, email);
                emailToName.put(email, name);
                union(first, email);
            }
        }

        // 2. Group emails by root (TreeSet keeps them sorted)
        Map<String, TreeSet<String>> groups = new HashMap<>();
        for (String email : parent.keySet()) {
            groups.computeIfAbsent(find(email), r -> new TreeSet<>()).add(email);
        }

        // 3. Build result
        List<List<String>> result = new ArrayList<>();
        for (Map.Entry<String, TreeSet<String>> e : groups.entrySet()) {
            List<String> merged = new ArrayList<>();
            merged.add(emailToName.get(e.getKey()));
            merged.addAll(e.getValue());
            result.add(merged);
        }
        return result;
    }
}