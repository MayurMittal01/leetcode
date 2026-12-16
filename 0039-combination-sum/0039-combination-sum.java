class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int n = candidates.length;
        List<List<Integer>> ans = new ArrayList<>();
        
        solve(candidates, target,0,n, ans, new ArrayList<>());
        return ans;

        
    
    }
    void solve(int[] candidates, int target, int idx, int n, List<List<Integer>> ans, List<Integer>temp){
        if(target < 0){
            return;
        }
        if(target == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=idx; i<n; i++){
            temp.add(candidates[i]);
            solve(candidates, target-candidates[i], i,n,ans,temp);
            temp.remove(temp.size()-1);
        }
    }
}