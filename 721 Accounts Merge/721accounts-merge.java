import java.util.*;

class Solution {
    static class DSU {
        int[] parent;

        public DSU(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            return parent[i] = find(parent[i]);
        }

        public void union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                parent[rootI] = rootJ;
            }
        }
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        Map<String, Integer> emailToID = new HashMap<>();
        Map<String, String> emailToName = new HashMap<>();
        
        int id = 0;
        
        for (List<String> account : accounts) {
            String name = account.get(0);
            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);
                emailToName.put(email, name);
                if (!emailToID.containsKey(email)) {
                    emailToID.put(email, id++);
                }
            }
        }
        
        DSU dsu = new DSU(id);
        for (List<String> account : accounts) {
            String firstEmail = account.get(1);
            int firstID = emailToID.get(firstEmail);
            for (int i = 2; i < account.size(); i++) {
                String nextEmail = account.get(i);
                dsu.union(firstID, emailToID.get(nextEmail));
            }
        }
        
        Map<Integer, List<String>> components = new HashMap<>();
        for (String email : emailToID.keySet()) {
            int rootID = dsu.find(emailToID.get(email));
            components.putIfAbsent(rootID, new ArrayList<>());
            components.get(rootID).add(email);
        }
        
        List<List<String>> result = new ArrayList<>();
        for (int rootID : components.keySet()) {
            List<String> emails = components.get(rootID);
            Collections.sort(emails);
            
            List<String> mergedAccount = new ArrayList<>();
            mergedAccount.add(emailToName.get(emails.get(0))); 
            mergedAccount.addAll(emails);                   
            
            result.add(mergedAccount);
        }
        
        return result;
    }
}