
class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        boolean[] combined = new boolean[accounts.size()];

        for (int i = 0; i < accounts.size(); i++) {

            if (combined[i])
                continue;

            for (int j = i + 1; j < accounts.size(); j++) {

                if (combined[j])
                    continue;

                if (accounts.get(i).get(0).equals(accounts.get(j).get(0))
                    && haveCommon(accounts.get(i), accounts.get(j))) {

                    // Merge emails from j into i
                    for (int k = 1; k < accounts.get(j).size(); k++) {
                        String email = accounts.get(j).get(k);

                        if (!accounts.get(i).contains(email)) {
                            accounts.get(i).add(email);
                        }
                    }

                    combined[j] = true;
                }
            }
        }

        // Build final result, excluding merged accounts
        List<List<String>> result = new ArrayList<>();

        for (int i = 0; i < accounts.size(); i++) {
            if (!combined[i]) {
                result.add(accounts.get(i));
            }
        }

        return result;
    }

    public boolean haveCommon(List<String> list1, List<String> list2) {
        for (int i = 1; i < list1.size(); i++) {
            for (int j = 1; j < list2.size(); j++) {
                if (list1.get(i).equals(list2.get(j)))
                    return true;
            }
        }

        return false;
    }
}
