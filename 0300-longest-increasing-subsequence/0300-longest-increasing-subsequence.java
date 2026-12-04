class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        List<Integer> list=new ArrayList<>();
        int prev=-10001;
        for(int i=0;i<n;i++){
            if(nums[i]>prev){
                //prev=nums[i];
                list.add(nums[i]);
            }
            else{
                int low=0, high=list.size()-1;
                while(low<high){
                    int mid=low+((high-low)/2);
                    if(list.get(mid)<nums[i]){
                        low=mid+1;
                    }
                    else if(list.get(mid)>=nums[i]){
                        high=mid;
                    }

                }
                list.set(high, nums[i]);
            }
            prev=list.get(list.size()-1);
        }
        return list.size();
        
    }
}