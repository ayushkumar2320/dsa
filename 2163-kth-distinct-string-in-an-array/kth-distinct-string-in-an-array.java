class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            boolean duplicate = false;
            for (int j = 0; j < n; j++) {
                if (i == j || !arr[i].equals(arr[j]))
                     continue;
                duplicate = true;
                break;
            }
            if (duplicate) 
                continue;
            k--;
            if (k == 0) 
                return arr[i];
        }
        return "";
    }
}