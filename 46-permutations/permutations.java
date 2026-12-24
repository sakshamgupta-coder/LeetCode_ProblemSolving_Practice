class Solution {
    private void recurpermute(int index,List<List<Integer>> ans,int[] nums){
        if(index==nums.length){
            List<Integer> ds=new ArrayList<>();
            for(int i=0;i<nums.length;i++){
                ds.add(nums[i]);
            }
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=index;i<nums.length;i++){
           swap(i,index,nums);
                   recurpermute(index+1,ans,nums);
                  swap(i,index,nums);         }
        }
    
    private void swap(int i,int j,int nums[]){
        int t=nums[i];
        nums[i]=nums[j];
        nums[j]=t;
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        recurpermute(0,ans,nums);
        return ans;
    }
}