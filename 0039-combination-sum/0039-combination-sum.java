class Solution {
    static List<List<Integer>> list;
    static void solve(int[] arr, int i,int t,List<Integer> nums){
        if(t==0){
            list.add(new ArrayList<>(nums));
            return;
        }
        if(i==arr.length){
            return;
        }
        if(arr[i]>t){
            return;
        }
        nums.add(arr[i]);
        solve(arr,i,t-arr[i],nums);
        nums.remove(nums.size()-1);
        solve(arr,i+1,t,nums);

    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int n=candidates.length;
        list=new ArrayList<>();
        Arrays.sort(candidates);
        List<Integer> nums=new ArrayList<>();
        solve(candidates,0,target,nums);
        return list;
    }
}