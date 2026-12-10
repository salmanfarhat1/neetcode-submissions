class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        int n = accounts.size();
        boolean[] combined = new boolean[n];

        // One email set per account, used for fast lookups
        List<Set<String>> emailSets = new ArrayList<>();
        for (List<String> acc : accounts) {
            emailSets.add(new HashSet<>(acc.subList(1, acc.size())));
        }

        for (int i = 0; i < n; i++) {

            if (combined[i])
                continue;

            for (int j = i + 1; j < n; j++) {

                if (combined[j])
                    continue;

                if (accounts.get(i).get(0).equals(accounts.get(j).get(0))
                    && haveCommon(emailSets.get(i), emailSets.get(j))) {

                    emailSets.get(i).addAll(emailSets.get(j));
                    combined[j] = true;
                    j = i;   // restart: account i has new emails, rescan everything after it
                }
            }
        }

        List<List<String>> result = new ArrayList<>();


        for (int i = 0; i < n; i++) {
            if (!combined[i]) {
                List<String> emails = new ArrayList<>(emailSets.get(i));
                Collections.sort(emails);

                List<String> merged = new ArrayList<>();
                merged.add(accounts.get(i).get(0));
                merged.addAll(emails);
                result.add(merged);
            }
        }

        return result;
    }

    private boolean haveCommon(Set<String> s1, Set<String> s2) {
        // loop over the smaller set, look up in the larger
        Set<String> small = s1.size() <= s2.size() ? s1 : s2;
        Set<String> large = small == s1 ? s2 : s1; 
        for (String email : small) {
            if (large.contains(email))
                return true;
        }
        return false;
    }
}